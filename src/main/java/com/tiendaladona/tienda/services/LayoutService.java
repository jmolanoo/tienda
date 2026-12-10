package com.tiendaladona.tienda.services;

import org.springframework.stereotype.Service;
import org.springframework.ui.Model;
import com.tiendaladona.tienda.models.Product;
import com.tiendaladona.tienda.models.ProductVariant;
import com.tiendaladona.tienda.repositories.CategoryRepository;

import lombok.AllArgsConstructor;

import com.tiendaladona.tienda.models.Category;
import java.util.List;
import com.tiendaladona.tienda.repositories.OrderRepository;
import com.tiendaladona.tienda.repositories.ProductVariantRepository;
import com.tiendaladona.tienda.repositories.UserRepository;
import com.tiendaladona.tienda.models.Order;

@Service
@AllArgsConstructor
public class LayoutService {
    
    private final UserService userService;
    private final CategoryRepository categoryRepository;
    private final ProductService productService;
    private final UserRepository userRepository;
    private final OrderRepository orderRepository;
    private final ProductVariantRepository productVariantRepository;


    public void addNavbarData(Model model) {
        model.addAttribute("user", userService.getSessionUser());
        model.addAttribute("categories", categoryRepository.findAll());
    }

    public List<Product> resultsSearch(String query, Long categoryId, Integer priceMin) {
        List<Product> searchResult;

        if (categoryId != null) {
            searchResult = productService.searchProductsByCategory(categoryId);
        } else if (query != null && !query.trim().isEmpty()) {
            searchResult = productService.searchProductsByQuery(query);
        } else {
            return null;
        }

        if (priceMin != null) {
            double min = priceMin.doubleValue();
            double max = min + 5000.0;

            searchResult = searchResult.stream()
                    .filter(p -> p.getPrice() != null)
                    .filter(p -> p.getPrice() >= min && p.getPrice() <= max)
                    .toList();
        }
        return searchResult;
    }

    public String getQueryName(String query, Long categoryId) {
        if (categoryId != null) {
            return categoryRepository.findById(categoryId)
                    .map(Category::getName)
                    .orElse("Categoría");
        }
        return (query != null && !query.trim().isEmpty()) ? query : "";
    }

    public void adminHomeData(Model model) {
        long totalUsers = userRepository.count();
        long totalOrders = orderRepository.count();
        int pendingOrders = orderRepository.findByStatus(Order.OrderStatus.PENDING).size();
        int doneOrders = orderRepository.findByStatus(Order.OrderStatus.DONE).size();
        List<ProductVariant> lowStock = productVariantRepository.findByStockLessThan(20);

        model.addAttribute("totalUsers", totalUsers);
        model.addAttribute("pendingOrders", pendingOrders);
        model.addAttribute("doneOrders", doneOrders);
        model.addAttribute("totalOrders", totalOrders);
        model.addAttribute("lowStockVariants", lowStock);
    }

}