package com.tiendaladona.tienda.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.ui.Model;
import java.util.List;
import com.tiendaladona.tienda.models.Category;
import com.tiendaladona.tienda.models.ProductVariant;
import com.tiendaladona.tienda.models.User;

import lombok.AllArgsConstructor;
import com.tiendaladona.tienda.models.Order.OrderStatus;
import com.tiendaladona.tienda.repositories.*;
import com.tiendaladona.tienda.models.Order;
import com.tiendaladona.tienda.models.Product;
import com.tiendaladona.tienda.services.UserService;
import com.tiendaladona.tienda.services.ProductService;
import com.tiendaladona.tienda.services.LayoutService;



@Controller
@RequestMapping("/AdministracionTiendaLaDona")
@AllArgsConstructor
public class AdminController {

    private final ProductVariantRepository productVariantRepository;
    private final CategoryRepository categoryRepository;
    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final UserService userService;
    private final ProductService productService;
    private final ProductRepository productRepository;
    private final LayoutService layoutService;


    @GetMapping("/inicio")
    public String adminHome(Model model) {
        model.addAttribute("user", userService.getSessionUser());
        layoutService.adminHomeData(model);
        return "pages/admin/home";
    }

    @GetMapping("/pedidos")
    public String manageOrders(Model model) {
        model.addAttribute("allOrders", orderRepository.findAll());
        model.addAttribute("doneOrders", orderRepository.findByStatus(Order.OrderStatus.DONE));
        model.addAttribute("pendingOrders", orderRepository.findByStatus(Order.OrderStatus.PENDING));
        model.addAttribute("user", userService.getSessionUser());
        return "pages/admin/orders";
    }

    @PostMapping("/pedidos/marcar-como-realizado")
    public String markOrderAsDone(@RequestParam("orderId") Long orderId) {
        orderRepository.findById(orderId).ifPresent(order -> {
            order.setStatus(OrderStatus.DONE);
            orderRepository.save(order);
        });
        return "redirect:/AdministracionTiendaLaDona/pedidos";
    }
    

    @GetMapping("/inventario")
    public String manageInventory(Model model) {
        List<ProductVariant> agotados = productVariantRepository.findByStock(0);
        List<ProductVariant> porAgotarse = productVariantRepository.findByStockLessThan(10);
        List<ProductVariant> todos = productVariantRepository.findAll();
        List<Category> categories = categoryRepository.findAll();
        List<Product> products = productRepository.findAll();

        model.addAttribute("agotados", agotados);
        model.addAttribute("porAgotarse", porAgotarse);
        model.addAttribute("todos", todos);
        model.addAttribute("categories", categories);
        model.addAttribute("productos", products);
        model.addAttribute("user", userService.getSessionUser());

        return "pages/admin/inventory";
    }

    @PostMapping("/inventario/crear-producto")
    public String createProduct(Model model, String name, String image, Double price, String size, Integer stock, Long categoryId) {
        productService.createProduct(name, image, price, size, stock, categoryId);
        return "redirect:/AdministracionTiendaLaDona/inventario";
    }

    @PostMapping("/inventario/crear-variante")
    public String createVariant(Model model, Long productId, String size, Double price, Integer stock) {
        productService.createVariant(productId, size, price, stock);
        return "redirect:/AdministracionTiendaLaDona/inventario";
    }

    @PostMapping("/inventario/ajustar-stock/{variantId}")
    public String adjustStock(@PathVariable Long variantId, String action, int amount) {
        ProductVariant variant = productVariantRepository.findById(variantId).orElse(null);
        if (variant != null) {
            if ("increase".equals(action)) {
                variant.setStock(variant.getStock() + amount);
            } else if ("decrease".equals(action)) {
                variant.setStock(Math.max(0, variant.getStock() - amount));
            }
            productVariantRepository.save(variant);
        }
        return "redirect:/AdministracionTiendaLaDona/inventario";
    }

    @PostMapping("/inventario/editar-producto/{variantId}")
    public String editProduct(@PathVariable Long variantId, String name, Double price, Integer stock, Long categoryId) {
        ProductVariant variant = productVariantRepository.findById(variantId).orElse(null);
        if (variant != null) {
            variant.getProduct().setName(name);
            variant.setPrice(price);
            variant.setStock(stock);
            variant.getProduct().setCategory(categoryRepository.findById(categoryId).orElse(null));
            productVariantRepository.save(variant);
        }
        return "redirect:/AdministracionTiendaLaDona/inventario";
    }

    @PostMapping("/inventario/eliminar-producto/{variantId}")
    public String deleteProduct(@PathVariable Long variantId) {
        productVariantRepository.deleteById(variantId);
        return "redirect:/AdministracionTiendaLaDona/inventario";
    }

    @GetMapping("/usuarios")
    public String manageUsers(Model model) {
        model.addAttribute("users", userRepository.findAll());
        model.addAttribute("userSession", userService.getSessionUser());
        return "pages/admin/users";
    }

    @PostMapping("/usuarios/editar-usuario/{userId}")
    public String editUser(@PathVariable Long userId, String name, String email, String role) {
        userRepository.findById(userId).ifPresent(user -> {
            user.setName(name);
            user.setEmail(email);
            user.setRole(User.Role.valueOf(role));
            userRepository.save(user);
        });
        return "redirect:/AdministracionTiendaLaDona/usuarios";
    }
    
}