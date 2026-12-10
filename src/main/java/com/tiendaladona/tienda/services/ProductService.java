package com.tiendaladona.tienda.services;

import com.tiendaladona.tienda.models.Product;
import com.tiendaladona.tienda.models.ProductVariant;
import com.tiendaladona.tienda.repositories.ProductRepository;
import org.springframework.stereotype.Service;
import java.util.*;
import java.util.stream.Collectors;

import org.apache.commons.text.similarity.JaroWinklerSimilarity;
import com.tiendaladona.tienda.repositories.ProductVariantRepository;
import com.tiendaladona.tienda.models.CartItem;
import com.tiendaladona.tienda.models.Category;
import com.tiendaladona.tienda.repositories.CategoryRepository;
import lombok.AllArgsConstructor;



@Service
@AllArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final ProductVariantRepository productVariantRepository;
    private final CategoryRepository categoryRepository;
    
    public List<Product> searchProductsByCategory(Long categoryId) {
        if (categoryId == null) return List.of();
        return productRepository.findByCategory_Id(categoryId);
    }

    public List<ProductVariant> getVariantsOnOffer() {
        return productVariantRepository.findByOfferPriceNotNull();
    }

    public List<Product> getRecommendedProducts() {
        List<Product> allProducts = productRepository.findAll();

        return allProducts.stream()
                .map(product -> {
                    List<ProductVariant> normalVariants = product.getProductVariants().stream()
                            .filter(v -> v.getOfferPrice() == null)
                            .toList();

                    if (!normalVariants.isEmpty()) {
                        product.setProductVariants(normalVariants);
                        return product;
                    } else {
                        return null;
                    }
                })
                .filter(Objects::nonNull)
                .toList();
    }

    public List<Product> searchProductsByQuery(String query) {
        if (query == null || query.trim().isEmpty()) {
            return List.of();
        }

        String cleanedQuery = query.trim().toLowerCase();

        Set<String> substrings = new HashSet<>();
        if (cleanedQuery.length() >= 4) {
            for (int i = 0; i <= cleanedQuery.length() - 4; i++) {
                substrings.add(cleanedQuery.substring(i, i + 4));
            }
        } else {
            substrings.add(cleanedQuery);
        }

        List<Product> possibleResults = new ArrayList<>();
        for (String sub : substrings) {
            possibleResults.addAll(productRepository.findByNameContainingIgnoreCase(sub));
        }

        possibleResults = new ArrayList<>(new LinkedHashSet<>(possibleResults));

        if (possibleResults.isEmpty()) return possibleResults;

        JaroWinklerSimilarity jw = new JaroWinklerSimilarity();
        possibleResults.sort((a, b) -> {
            Double simA = jw.apply(cleanedQuery, a.getName().toLowerCase());
            Double simB = jw.apply(cleanedQuery, b.getName().toLowerCase());
            return simB.compareTo(simA);
        });

        Product closestMatch = possibleResults.get(0);

        List<Product> productsRelatedByCategory = productRepository.findByCategory_Id(closestMatch.getCategory().getId());

        LinkedHashSet<Product> searchResults = new LinkedHashSet<>(possibleResults);
        searchResults.addAll(productsRelatedByCategory);

        return new ArrayList<>(searchResults);
    }

    public List<Product> getRecommendedProducts(List<CartItem> cartItems) {
        List<Long> variantIds = cartItems.stream()
                .map(item -> item.getProductVariant().getId())
                .collect(Collectors.toList());

        if (variantIds == null || variantIds.isEmpty()) {
            return Collections.emptyList();
        }

        List<ProductVariant> variants = productVariantRepository.findAllById(variantIds);

        Set<Long> excludeProductIds = variants.stream()
                .map(v -> v.getProduct().getId())
                .collect(Collectors.toSet());

        Set<Long> categoryIds = variants.stream()
                .map(v -> v.getProduct().getCategory().getId())
                .collect(Collectors.toSet());

        return productRepository.findDistinctByCategoryIdInAndIdNotIn(
                new ArrayList<>(categoryIds),
                new ArrayList<>(excludeProductIds)
        );
    }

    public void createProduct(String name, String image, Double price, String size, Integer stock, Long categoryId) {
        Category category = categoryRepository.findById(categoryId).orElse(null);
        Product newProduct = new Product();
        newProduct.setName(name);
        newProduct.setImage(image);
        newProduct.setPrice(price);
        newProduct.setCategory(category);
        productRepository.save(newProduct);
        createVariant(newProduct.getId(), size, price, stock);
    }

    public void createVariant(Long productId, String size, Double price, Integer stock) {
        Product product = productRepository.findById(productId).orElse(null);
        ProductVariant variant = new ProductVariant();
        variant.setProduct(product);
        variant.setSize(size);
        variant.setPrice(price);
        variant.setStock(stock);
        productVariantRepository.save(variant);
    }
}