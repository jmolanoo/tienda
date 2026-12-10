package com.tiendaladona.tienda.controllers;

import com.tiendaladona.tienda.models.Product;
import com.tiendaladona.tienda.models.ProductVariant;
import com.tiendaladona.tienda.models.User;
import com.tiendaladona.tienda.repositories.ProductRepository;
import com.tiendaladona.tienda.services.LayoutService;
import com.tiendaladona.tienda.services.ProductService;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.tiendaladona.tienda.services.CartService;
import com.tiendaladona.tienda.repositories.ProductVariantRepository;
import com.tiendaladona.tienda.repositories.UserRepository;
import com.tiendaladona.tienda.models.Cart;
import com.tiendaladona.tienda.models.CartItem;
import com.tiendaladona.tienda.repositories.CartRepository;
import com.tiendaladona.tienda.repositories.CartItemRepository;


@Controller
@RequiredArgsConstructor
@RequestMapping("/TiendaLaDona")
public class StoreController {

    private final ProductRepository productRepository;
    private final UserRepository userRepository;
    private final LayoutService layoutService;
    private final ProductService productService;
    private final CartService cartService;
    private final ProductVariantRepository productVariantRepository;
    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;


    @GetMapping("/inicio")
    public String home(Model model) {
        layoutService.addNavbarData(model);
        model.addAttribute("products", productService.getRecommendedProducts());
        model.addAttribute("offers", productService.getVariantsOnOffer());
        return "pages/store/home";
    }

    @GetMapping("/producto/{id}")
    public String product(@PathVariable Long id, Model model) {
        layoutService.addNavbarData(model);

        Optional<Product> productOpt = productRepository.findById(id);
        if (productOpt.isEmpty()) {
            return "redirect:/TiendaLaDona/inicio";
        }

        Product product = productOpt.get();
        model.addAttribute("product", product);

        Long categoryId = (product.getCategory() != null) ? product.getCategory().getId() : null;
        List<Product> recommended = (categoryId != null)
            ? productRepository.findByCategoryIdAndIdNot(categoryId, id)
            : Collections.emptyList();

        model.addAttribute("recommendedProducts", recommended);
        return "pages/store/product";
    }

    @PostMapping("/producto/{id}/agregar-carrito")
    public String addToCart(
        @RequestParam(value = "variantId") Long productVariantId,
        @RequestParam(value = "userId", required = false) Long userId,
        @RequestParam("quantity") int quantity,
        RedirectAttributes redirectAttributes,
        Model model
    ) {
        layoutService.addNavbarData(model);
        User user = userRepository.findById(userId).orElse(null);
        ProductVariant variant = productVariantRepository.findById(productVariantId).orElse(null);
        cartService.addToCart(user.getEmail(), variant, quantity);
        redirectAttributes.addFlashAttribute("addedToCart", true);
        redirectAttributes.addFlashAttribute("addedProductName", variant.getProduct().getName());
        return "redirect:/TiendaLaDona/producto/" + variant.getProduct().getId();
    }

    @PostMapping("/producto/{id}/comprar-ahora")
    public String buyNow(
        @RequestParam(value = "variantId") Long productVariantId,
        @RequestParam(value = "userId", required = false) Long userId,
        @RequestParam("quantity") int quantity,
        Model model
    ) {
        layoutService.addNavbarData(model);
        User user = userRepository.findById(userId).orElse(null);
        ProductVariant variant = productVariantRepository.findById(productVariantId).orElse(null);
        cartService.addToCart(user.getEmail(), variant, quantity);
        return "redirect:/TiendaLaDona/carrito/productos";
    }

    @GetMapping("/busqueda")
    public String buscarProductos(
        @RequestParam(value = "q", required = false) String query,
        @RequestParam(value = "categoria", required = false) Long categoryId,
        @RequestParam(value = "precioMin", required = false) Integer priceMin,
        Model model
    ) {
        layoutService.addNavbarData(model);

        List<Product> searchResult = layoutService.resultsSearch(query, categoryId, priceMin);
        if (searchResult == null) {
            searchResult = Collections.emptyList();
        }

        model.addAttribute("productos", searchResult);
        model.addAttribute("query", layoutService.getQueryName(query, categoryId));
        model.addAttribute("categoriaSeleccionada", categoryId);
        model.addAttribute("precioMin", priceMin);

        return "pages/store/search";
    }

    @GetMapping("/carrito/productos")
    public String cart(Model model) {
        layoutService.addNavbarData(model);
        User user = (User) model.getAttribute("user");
        Cart cart = cartRepository.findByUser(user).orElse(null);
        List<CartItem> cartItems = cartItemRepository.findByCart(cart);
        model.addAttribute("cartItems", cartItems);
        model.addAttribute("recommendedProducts", productService.getRecommendedProducts(cartItems));
        return "pages/store/cart";
    }

    @PostMapping("/carrito/productos/accion")
    public String procesarCarrito(
    @RequestParam("action") String action,
    @RequestParam("selectedItems") List<Long> selectedItemIds,
    @RequestParam(value = "address", required = false) String address,
    @RequestParam(value = "paymentMethod", required = false) String paymentMethod,
    Model model
    ) {

        if (action.equals("delete")) {
            cartItemRepository.deleteAllById(selectedItemIds);
        } else if (action.equals("buy")) {
            cartService.createOrder(selectedItemIds, address, paymentMethod);
            return "redirect:/TiendaLaDona/carrito/productos?success=true";
        }
    return "redirect:/TiendaLaDona/carrito/productos";
    
    }

}