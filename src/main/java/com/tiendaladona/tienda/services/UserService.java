package com.tiendaladona.tienda.services;

import com.tiendaladona.tienda.models.User;
import com.tiendaladona.tienda.repositories.UserRepository;

import lombok.AllArgsConstructor;

import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.util.Collections;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.Optional;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.security.core.Authentication;


@Service
@AllArgsConstructor
public class UserService implements UserDetailsService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JavaMailSender mailSender;

    public User getSessionUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !auth.isAuthenticated() || auth.getPrincipal().equals("anonymousUser")) {
            return null;
        }
        String email = auth.getName();
        return userRepository.findByEmail(email).orElse(null);
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        User user = userRepository.findByEmail(email)
            .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado con email: " + email));

        return new org.springframework.security.core.userdetails.User(
            user.getEmail(),
            user.getPassword(),
            Collections.singletonList(new SimpleGrantedAuthority(user.getRole().name()))
        );
    }

    public boolean isEmailTaken(String email) {
        return userRepository.findByEmail(email).isPresent();
    }

    public void registerUser(User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRole(User.Role.ROLE_CLIENT);
        userRepository.save(user);
    }

    public Optional<User> findByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    public String createAndSetVerificationCode(User user) {
        SecureRandom rnd = new SecureRandom();
        int n = rnd.nextInt(1_000_000); 
        String verificationCode = String.format("%06d", n);
        user.setVerificationCode(verificationCode);
        user.setVerificationCodeExpiry(LocalDateTime.now().plusMinutes(15));
        userRepository.save(user);
        return verificationCode;
    }

    public void sendVerificationCode(String email, String verificationCode) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(email);
        message.setSubject("Código de verificación - Tienda la doña");
        message.setText("Tu código de verificación es: " + verificationCode + "\n\n" +
                "Este código expira en 15 minutos.");
        mailSender.send(message);
    }

    public boolean verifyCode(String email, String code) {
        Optional<User> opt = userRepository.findByEmail(email);
        if (opt.isEmpty()) return false;
        User user = opt.get();
        if (user.getVerificationCode() == null) return false;
        if (!user.getVerificationCode().equals(code)) return false;
        if (user.getVerificationCodeExpiry() == null) return false;
        if (user.getVerificationCodeExpiry().isBefore(LocalDateTime.now())) return false;
        return true;
    }

    public void updatePassword(String email, String rawNewPassword) {
        Optional<User> opt = userRepository.findByEmail(email);
        if (opt.isEmpty()) return;
        User user = opt.get();
        user.setPassword(passwordEncoder.encode(rawNewPassword));
        user.setVerificationCode(null);
        user.setVerificationCodeExpiry(null);
        userRepository.save(user);
    }
}