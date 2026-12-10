package com.tiendaladona.tienda.controllers;

import com.tiendaladona.tienda.models.User;
import com.tiendaladona.tienda.services.UserService;
import jakarta.servlet.http.HttpSession;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.util.Optional;

@Controller
@AllArgsConstructor
@RequestMapping("/TiendaLaDona/autenticacion")
public class AuthController {

    private final UserService userService;

    @GetMapping("/iniciar-sesion")
    public String loginPage() {
        return "pages/auth/login";
    }

    @GetMapping("/registrarse")
    public String registerPage(Model model) {
        model.addAttribute("user", new User());
        return "pages/auth/register";
    }

    @PostMapping("/registrarse")
    public String registerUser(@ModelAttribute User user,
                               @RequestParam("confirmPassword") String confirmPassword,
                               Model model) {
        if (userService.isEmailTaken(user.getEmail())) {
            model.addAttribute("errorMessage", "El correo electrónico ya está en uso.");
            return "pages/auth/register";
        }

        if (!user.getPassword().equals(confirmPassword)) {
            model.addAttribute("errorMessage", "Las contraseñas no coinciden.");
            return "pages/auth/register";
        }

        userService.registerUser(user);
        return "redirect:/TiendaLaDona/autenticacion/iniciar-sesion";
    }

    @GetMapping("/forgot-password")
    public String showForgotPasswordForm() {
        return "pages/auth/forgot-password";
    }

    @PostMapping("/forgot-password")
    public String processForgotPassword(@RequestParam("email") String email,
                                        Model model,
                                        RedirectAttributes redirectAttributes) {

        Optional<User> opt = userService.findByEmail(email);
        if (opt.isEmpty()) {
            model.addAttribute("error", "No existe una cuenta con ese correo.");
            return "pages/auth/forgot-password";
        }

        User user = opt.get();
        String code = userService.createAndSetVerificationCode(user);
        try {
            userService.sendVerificationCode(email, code);
        } catch (Exception ex) {
            ex.printStackTrace();
            model.addAttribute("error", "Error al enviar el correo: " + ex.getMessage());
            return "pages/auth/forgot-password";
        }

        redirectAttributes.addFlashAttribute("message", "Se ha enviado un código a tu correo.");
        redirectAttributes.addAttribute("email", email);
        return "redirect:/TiendaLaDona/autenticacion/verify-code";
    }

    @GetMapping("/verify-code")
    public String showVerifyCodeForm(@RequestParam(value = "email", required = false) String email, Model model) {
        model.addAttribute("email", email);
        return "pages/auth/verify-code";
    }

    @PostMapping("/verify-code")
    public String processVerifyCode(@RequestParam("email") String email,
                                    @RequestParam("code") String code,
                                    HttpSession session,
                                    Model model) {

        boolean ok = userService.verifyCode(email, code);
        if (!ok) {
            model.addAttribute("error", "Código inválido o expirado.");
            model.addAttribute("email", email);
            return "pages/auth/verify-code";
        }

        session.setAttribute("passwordResetEmail", email);
        return "redirect:/TiendaLaDona/autenticacion/reset-password";
    }

    @GetMapping("/reset-password")
    public String showResetPasswordForm(HttpSession session, Model model) {
        String email = (String) session.getAttribute("passwordResetEmail");
        if (email == null) {
            return "redirect:/TiendaLaDona/autenticacion/forgot-password";
        }
        model.addAttribute("email", email);
        return "pages/auth/reset-password";
    }

    @PostMapping("/reset-password")
    public String processResetPassword(@RequestParam("password") String password,
                                       @RequestParam("confirmPassword") String confirmPassword,
                                       HttpSession session,
                                       Model model,
                                       RedirectAttributes redirectAttributes) {

        String email = (String) session.getAttribute("passwordResetEmail");
        if (email == null) {
            return "redirect:/TiendaLaDona/autenticacion/forgot-password";
        }

        if (!password.equals(confirmPassword)) {
            model.addAttribute("error", "Las contraseñas no coinciden.");
            model.addAttribute("email", email);
            return "pages/auth/reset-password";
        }

        userService.updatePassword(email, password);
        session.removeAttribute("passwordResetEmail");
        redirectAttributes.addFlashAttribute("message", "Contraseña actualizada. Puedes iniciar sesión.");
        return "redirect:/TiendaLaDona/autenticacion/iniciar-sesion";
    }
}