package com.tiendaladona.tienda.services;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Arrays;

import com.tiendaladona.tienda.models.Category;
import com.tiendaladona.tienda.models.Order;
import com.tiendaladona.tienda.models.OrderDetail;
import com.tiendaladona.tienda.models.Product;
import com.tiendaladona.tienda.models.ProductVariant;
import com.tiendaladona.tienda.models.User;
import com.tiendaladona.tienda.repositories.CategoryRepository;
import com.tiendaladona.tienda.repositories.OrderDetailRepository;
import com.tiendaladona.tienda.repositories.OrderRepository;
import com.tiendaladona.tienda.repositories.ProductRepository;
import com.tiendaladona.tienda.repositories.ProductVariantRepository;
import com.tiendaladona.tienda.repositories.UserRepository;

@Component
@RequiredArgsConstructor
public class DataInitializer {

        private final CategoryRepository categoryRepository;
        private final ProductRepository productRepository;
        private final ProductVariantRepository productVariantRepository;
        private final UserRepository userRepository;
        private final PasswordEncoder passwordEncoder;
        private final OrderRepository orderRepository;
        private final OrderDetailRepository orderDetailRepository;

        @PostConstruct
        public void initData() {
                if (productRepository.count() == 0) {
    // =========================
    // CATEGORÍAS
    // =========================
    Category despensa = categoryRepository.save(new Category(null, "Despensa", "bi bi-basket"));
    Category bebidas = categoryRepository.save(new Category(null, "Bebidas", "bi bi-cup-straw"));
    Category limpieza = categoryRepository.save(new Category(null, "Limpieza", "bi bi-droplet"));
    Category snacks = categoryRepository.save(new Category(null, "Snacks", "bi bi-cake-fill"));
    Category farmacia = categoryRepository.save(new Category(null, "Farmacia", "bi bi-capsule"));
    Category papeleria = categoryRepository.save(new Category(null, "Papelería", "bi bi-book"));
    Category carnes = categoryRepository.save(new Category(null, "Carnes", "bi bi-basket2"));

    // =========================
    // BEBIDAS (10 productos)
    // =========================
    Product coca = productRepository.save(Product.builder()
            .name("Gaseosa Coca-Cola")
            .image("https://png.pngtree.com/recommend-works/png-clipart/20250112/ourmid/pngtree-three-bottles-of-coca-cola-png-image_15148128.png")
            .category(bebidas)
            .price(3000.0).build());

    Product pepsi = productRepository.save(Product.builder()
            .name("Gaseosa Pepsi")
            .image("https://w7.pngwing.com/pngs/351/90/png-transparent-pepsi-cola-bottle-illustration-fizzy-drinks-pepsi-max-pepsi-one-cola-pepsi-food-diet-pepsi-cola-wars-thumbnail.png")
            .category(bebidas)
            .price(2800.0).build());

    Product agua = productRepository.save(Product.builder()
            .name("Agua Cristal")
            .image("https://i5-mx.walmartimages.com/gr/images/product-images/img_large/00750103240108L.jpg")
            .category(bebidas)
            .price(2000.0).build());

    Product jugo = productRepository.save(Product.builder()
            .name("Jugo Del Valle Naranja")
            .image("https://www.coca-cola.com/content/dam/onexp/co/es/brands/del-valle/nuevos/delvallefresh_1-5l_citrus_seco_750x750.png")
            .category(bebidas)
            .price(5000.0).build());

    Product limonada = productRepository.save(Product.builder()
            .name("Limonada Natural")
            .image("https://drinkcentral.co/wp-content/uploads/2023/03/POSTOBON-H2O-1.5-LIMON.webp")
            .category(bebidas)
            .price(4000.0).build());

    Product te = productRepository.save(Product.builder()
            .name("Té Helado Lipton")
            .image("https://farmaciagloria.mx/13372-large_default/lipton-te-helado-durazno-600-ml.webp")
            .category(bebidas)
            .price(3500.0).build());

    Product cafe = productRepository.save(Product.builder()
            .name("Café Tostado Juan Valdez")
            .image("https://vaquitaexpress.com.co/media/catalog/product/cache/e89ece728e3939ca368b457071d3c0be/7/7/7707211631469_30.jpg")
            .category(bebidas)
            .price(12000.0).build());

    Product soda = productRepository.save(Product.builder()
            .name("Soda Postobón")
            .image("https://drinkcentral.co/wp-content/uploads/2023/03/POSTOBON-SODA-BRETANA-1.5.webp")
            .category(bebidas)
            .price(2500.0).build());

    Product energetico = productRepository.save(Product.builder()
            .name("Energético Red Bull")
            .image("https://as2.ftcdn.net/jpg/06/07/15/25/1000_F_607152511_KcG1FPPOxdMB4py8QbHDCqSJIrLdF1u7.jpg")
            .category(bebidas)
            .price(7000.0).build());

    Product cerveza = productRepository.save(Product.builder()
            .name("Cerveza Águila")
            .image("https://prodcdnmobisoft.oxxodomicilios.com/01JT9GZMCXJB2RG6Z4ZK7V2Y2R.png")
            .category(bebidas)
            .price(8000.0).build());

    productVariantRepository.saveAll(Arrays.asList(
        // Coca-Cola
        ProductVariant.builder().product(coca).size("400ml").price(3000.0).stock(100).offerPrice(2500.0).build(),
        ProductVariant.builder().product(coca).size("3L").price(9000.0).stock(30).offerPrice(8000.0).build(),
        // Pepsi
        ProductVariant.builder().product(pepsi).size("355ml").price(2800.0).stock(120).build(),
        ProductVariant.builder().product(pepsi).size("2.5L").price(8500.0).stock(40).build(),
        // Agua
        ProductVariant.builder().product(agua).size("600ml").price(2000.0).stock(200).offerPrice(1800.0).build(),
        ProductVariant.builder().product(agua).size("1.5L").price(4500.0).stock(80).build(),
        // Jugo
        ProductVariant.builder().product(jugo).size("1L").price(5000.0).stock(50).build(),
        ProductVariant.builder().product(jugo).size("250ml").price(1500.0).stock(150).build(),
        // Limonada
        ProductVariant.builder().product(limonada).size("500ml").price(4000.0).stock(70).build(),
        ProductVariant.builder().product(limonada).size("1L").price(7000.0).stock(40).build(),
        // Té
        ProductVariant.builder().product(te).size("500ml").price(3500.0).stock(60).build(),
        ProductVariant.builder().product(te).size("1L").price(6000.0).stock(30).build(),
        // Café
        ProductVariant.builder().product(cafe).size("250g").price(12000.0).stock(40).build(),
        ProductVariant.builder().product(cafe).size("500g").price(22000.0).stock(20).offerPrice(20000.0).build(),
        // Soda
        ProductVariant.builder().product(soda).size("500ml").price(2500.0).stock(100).build(),
        ProductVariant.builder().product(soda).size("2L").price(8000.0).stock(50).build(),
        // Energético
        ProductVariant.builder().product(energetico).size("250ml").price(7000.0).stock(60).build(),
        ProductVariant.builder().product(energetico).size("500ml").price(12000.0).stock(25).offerPrice(10000.0).build(),
        // Cerveza
        ProductVariant.builder().product(cerveza).size("330ml").price(8000.0).stock(90).build(),
        ProductVariant.builder().product(cerveza).size("1L").price(15000.0).stock(20).build()
    ));

    // =========================
    // DESPENSA (10 productos)
    // =========================
    Product arroz = productRepository.save(Product.builder()
            .name("Arroz Diana")
            .image("https://supertiendascomunal.com/1905-thickbox_default/arroz-diana-20-libras.jpg")
            .category(despensa).price(5000.0).build());

    Product harina = productRepository.save(Product.builder()
            .name("Harina de Trigo Blanca")
            .image("https://cdn1.totalcommerce.cloud/mercadozapatoca/product-image/es/harina-de-trigo-americana-x454g-1.webp")
            .category(despensa).price(4000.0).build());

    Product azucar = productRepository.save(Product.builder()
            .name("Azúcar Refinada")
            .image("https://vaquitaexpress.com.co/media/catalog/product/cache/e89ece728e3939ca368b457071d3c0be/7/7/7702059502025_30.jpg")
            .category(despensa).price(3500.0).build());

    Product sal = productRepository.save(Product.builder()
            .name("Sal de Mesa")
            .image("https://www.tudistribuidora.com.co/images/product/0806013.jpg")
            .category(despensa).price(2500.0).build());

    Product aceite = productRepository.save(Product.builder()
            .name("Aceite de Girasol")
            .image("https://www.pngkey.com/png/detail/238-2387235_aceite-girasol-sunflower-oil.png")
            .category(despensa).price(10000.0).build());

    Product pasta = productRepository.save(Product.builder()
            .name("Pasta Spaghetti")
            .image("https://www.merkadomi.com/wp-content/uploads/2020/06/7702085013021-1.jpg")
            .category(despensa).price(6000.0).build());

    Product lentejas = productRepository.save(Product.builder()
            .name("Lentejas")
            .image("https://vaquitaexpress.com.co/media/catalog/product/cache/e89ece728e3939ca368b457071d3c0be/7/7/7707231961911_33.jpg")
            .category(despensa).price(7000.0).build());

    Product frijoles = productRepository.save(Product.builder()
            .name("Frijoles Negros")
            .image("https://static.compreloadomicilio.com/autoserviciolaamistad/products/03856/6095ed7d5b9aa621429648.webp")
            .category(despensa).price(8000.0).build());

    Product maiz = productRepository.save(Product.builder()
            .name("Maíz Dulce")
            .image("https://vaquitaexpress.com.co/media/catalog/product/cache/e89ece728e3939ca368b457071d3c0be/7/7/7701101360576.jpg")
            .category(despensa).price(4500.0).build());

    Product avena = productRepository.save(Product.builder()
            .name("Avena Integral")
            .image("https://cdn1.totalcommerce.cloud/mercacentro/product-zoom/es/avena-toning-hojuelas-sin-gluten-x-400-g-1.webp")
            .category(despensa).price(5500.0).build());

    productVariantRepository.saveAll(Arrays.asList(
        // Arroz
        ProductVariant.builder().product(arroz).size("1kg").price(5000.0).stock(100).build(),
        ProductVariant.builder().product(arroz).size("5kg").price(22000.0).stock(50).build(),
        // Harina
        ProductVariant.builder().product(harina).size("1kg").price(4000.0).stock(120).build(),
        ProductVariant.builder().product(harina).size("2kg").price(7500.0).stock(60).build(),
        // Azúcar
        ProductVariant.builder().product(azucar).size("1kg").price(3500.0).stock(100).offerPrice(3000.0).build(),
        ProductVariant.builder().product(azucar).size("2kg").price(6500.0).stock(40).build(),
        // Sal
        ProductVariant.builder().product(sal).size("500g").price(2500.0).stock(200).build(),
        ProductVariant.builder().product(sal).size("1kg").price(4500.0).stock(80).build(),
        // Aceite
        ProductVariant.builder().product(aceite).size("500ml").price(10000.0).stock(50).build(),
        ProductVariant.builder().product(aceite).size("1L").price(18000.0).stock(25).build(),
        // Pasta
        ProductVariant.builder().product(pasta).size("500g").price(6000.0).stock(70).build(),
        ProductVariant.builder().product(pasta).size("1kg").price(11000.0).stock(40).build(),
        // Lentejas
        ProductVariant.builder().product(lentejas).size("500g").price(7000.0).stock(60).build(),
        ProductVariant.builder().product(lentejas).size("1kg").price(13000.0).stock(30).build(),
        // Frijoles
        ProductVariant.builder().product(frijoles).size("500g").price(8000.0).stock(90).build(),
        ProductVariant.builder().product(frijoles).size("1kg").price(15000.0).stock(20).build(),
        // Maíz
        ProductVariant.builder().product(maiz).size("300g").price(4500.0).stock(80).build(),
        ProductVariant.builder().product(maiz).size("500g").price(7000.0).stock(30).build(),
        // Avena
        ProductVariant.builder().product(avena).size("500g").price(5500.0).stock(60).build(),
        ProductVariant.builder().product(avena).size("1kg").price(10000.0).stock(40).build()
    ));

    // =========================
    // LIMPIEZA (10 productos)
    // =========================
    Product jabon = productRepository.save(Product.builder()
            .name("Jabón Rey")
            .image("https://i.pinimg.com/736x/b5/52/db/b552db252a0efc8015bc2dc8fd780c1e.jpg")
            .category(limpieza).price(2500.0).build());

    Product ariel = productRepository.save(Product.builder()
            .name("Detergente Ariel")
            .image("https://www.importmex.net/wp-content/uploads/2021/06/23.-ARIEL-LIQUIDO-COLOR-800-ML.jpg")
            .category(limpieza).price(12000.0).build());

    Product cloro = productRepository.save(Product.builder()
            .name("Cloro Concentrado")
            .image("https://prodcdnmobisoft.oxxodomicilios.com/01JW6V82XTSRSZNPP6P28N4XEC.jpg")
            .category(limpieza).price(5000.0).build());

    Product jabonLavaRopa = productRepository.save(Product.builder()
            .name("Jabón en Polvo")
            .image("https://www.merkadomi.com/wp-content/uploads/2018/08/MAQUI-TOP-500G-800x600.jpg")
            .category(limpieza).price(7000.0).build());

    Product suavizante = productRepository.save(Product.builder()
            .name("Suavizante Ensueño")
            .image("https://ibarramayoreo.com/images/IMAGENES/17560/01.jpg")
            .category(limpieza).price(8000.0).build());

    Product escoba = productRepository.save(Product.builder()
            .name("Escoba de Nylon")
            .image("https://cdn1.totalcommerce.cloud/casalimpia/product-image/es/escoba-de-nylon-dura-sin-mango-unidad-%28colores-surtidos%29-1.webp")
            .category(limpieza).price(5000.0).build());

    Product trapeador = productRepository.save(Product.builder()
            .name("Trapeador con Fibra")
            .image("https://www.cipacmx.com/wp-content/uploads/2025/06/Repuesto-de-trapeador.jpg")
            .category(limpieza).price(7000.0).build());

    Product limpiavidrios = productRepository.save(Product.builder()
            .name("Limpiavidrios Vitril")
            .image("https://www.aseopramhi.com/wp-content/uploads/2023/03/Limpia-Vidrios-Bio-Pistola-500ml.jpg.webp")
            .category(limpieza).price(6500.0).build());

    Product desinfectante = productRepository.save(Product.builder()
            .name("Desinfectante Lysol")
            .image("https://www.lysol.com.co/static/4be18477579ee770c53972fa3cf4eb58/b3eed/Lizol_-_CO_-_es-CO-lds_brisa_de_la_ma_ana_360ml.png")
            .category(limpieza).price(9000.0).build());

    Product escobillón = productRepository.save(Product.builder()
            .name("Escobillón de Baño")
            .image("https://cdn1.totalcommerce.cloud/casalimpia/product-image/es/churrusco-para-bano-con-base-1.webp")
            .category(limpieza).price(4500.0).build());

    productVariantRepository.saveAll(Arrays.asList(
        // Jabón
        ProductVariant.builder().product(jabon).size("250g").price(2500.0).stock(100).build(),
        ProductVariant.builder().product(jabon).size("500g").price(4500.0).stock(50).build(),
        // Ariel
        ProductVariant.builder().product(ariel).size("800ml").price(12000.0).stock(40).build(),
        ProductVariant.builder().product(ariel).size("2kg").price(22000.0).stock(20).offerPrice(20000.0).build(),
        // Cloro
        ProductVariant.builder().product(cloro).size("1L").price(5000.0).stock(80).build(),
        ProductVariant.builder().product(cloro).size("2L").price(9000.0).stock(30).build(),
        // Jabón en polvo
        ProductVariant.builder().product(jabonLavaRopa).size("1kg").price(7000.0).stock(60).build(),
        ProductVariant.builder().product(jabonLavaRopa).size("2kg").price(13000.0).stock(30).build(),
        // Suavizante
        ProductVariant.builder().product(suavizante).size("900ml").price(8000.0).stock(40).build(),
        ProductVariant.builder().product(suavizante).size("2L").price(15000.0).stock(20).build(),
        // Escoba
        ProductVariant.builder().product(escoba).size("1 unidad").price(5000.0).stock(50).build(),
        // Trapeador
        ProductVariant.builder().product(trapeador).size("1 unidad").price(7000.0).stock(30).build(),
        // Limpiavidrios
        ProductVariant.builder().product(limpiavidrios).size("500ml").price(6500.0).stock(40).build(),
        // Desinfectante
        ProductVariant.builder().product(desinfectante).size("500ml").price(9000.0).stock(25).build(),
        // Escobillón
        ProductVariant.builder().product(escobillón).size("1 unidad").price(4500.0).stock(40).build()
    ));

    // =========================
    // SNACKS (10 productos)
    // =========================
    Product doritos = productRepository.save(Product.builder()
            .name("Doritos Nacho")
            .image("https://img.lazcdn.com/g/p/0c4cb7ca08d1a6945bc7595dc41a62c9.jpg")
            .category(snacks).price(4500.0).build());

    Product choclitos = productRepository.save(Product.builder()
            .name("Choclitos Maíz Tostado")
            .image("https://www.capitalfoodservices.com/wp-content/uploads/2019/12/Choclitos_27gr.jpg")
            .category(snacks).price(3500.0).build());

    Product oreo = productRepository.save(Product.builder()
            .name("Galletas Oreo")
            .image("https://m.media-amazon.com/images/I/718cW6CmkfL._SL1100_.jpg")
            .category(snacks).price(1000.0).build());

    Product papas = productRepository.save(Product.builder()
            .name("Papas Lay's Clásicas")
            .image("https://m.media-amazon.com/images/I/91NjwbVi0+L._SL1500_.jpg")
            .category(snacks).price(4000.0).build());

    Product pringles = productRepository.save(Product.builder()
            .name("Pringles Original")
            .image("https://t4.ftcdn.net/jpg/05/33/11/41/360_F_533114120_gsmzVTYPhNGHk4PV4ao41QtCP5iZTSH0.jpg")
            .category(snacks).price(7000.0).build());

    Product nachos = productRepository.save(Product.builder()
            .name("Nachos con Queso")
            .image("https://www.pharmacys.com.ec/wcsstore/DF_CatalogAsset/images/catalog/producto/fullimage/10440P-1.jpg")
            .category(snacks).price(6000.0).build());

    Product galletasChoco = productRepository.save(Product.builder()
            .name("Galletas Choco Chips")
            .image("https://plazavea.vteximg.com.br/arquivos/ids/26761765-418-418/20356285.jpg")
            .category(snacks).price(3500.0).build());

    Product manies = productRepository.save(Product.builder()
            .name("Maní Salado")
            .image("https://prodcdnmobisoft.oxxodomicilios.com/01HNE6QBSKMXXCVYH2FNT1QVWV.jpg")
            .category(snacks).price(3000.0).build());

    Product caramelos = productRepository.save(Product.builder()
            .name("Caramelos de Menta")
            .image("https://m.media-amazon.com/images/I/51uRAkl9voL._UF1000,1000_QL80_.jpg")
            .category(snacks).price(2000.0).build());

    Product galletasSaladas = productRepository.save(Product.builder()
            .name("Galletas Saladas Ritz")
            .image("https://supermercadocomunal.com/verbenal/2261-large_default/galletas-ritz-saladas-6-und-224-gr.jpg")
            .category(snacks).price(3500.0).build());

    productVariantRepository.saveAll(Arrays.asList(
        ProductVariant.builder().product(doritos).size("150g").price(4500.0).stock(50).build(),
        ProductVariant.builder().product(doritos).size("300g").price(8000.0).stock(30).build(),
        ProductVariant.builder().product(choclitos).size("120g").price(3500.0).stock(60).build(),
        ProductVariant.builder().product(choclitos).size("250g").price(7000.0).stock(30).build(),
        ProductVariant.builder().product(oreo).size("6 pack").price(5000.0).stock(80).build(),
        ProductVariant.builder().product(papas).size("150g").price(4000.0).stock(50).build(),
        ProductVariant.builder().product(pringles).size("160g").price(7000.0).stock(40).build(),
        ProductVariant.builder().product(nachos).size("200g").price(6000.0).stock(35).offerPrice(5000.0).build(),
        ProductVariant.builder().product(galletasChoco).size("120g").price(3500.0).stock(50).build(),
        ProductVariant.builder().product(manies).size("100g").price(3000.0).stock(60).build(),
        ProductVariant.builder().product(caramelos).size("50g").price(2000.0).stock(100).build(),
        ProductVariant.builder().product(galletasSaladas).size("200g").price(3500.0).stock(40).build()
    ));

    // =========================
    // FARMACIA (10 productos)
    // =========================
    Product acetaminofen = productRepository.save(Product.builder()
            .name("Acetaminofén 500mg")
            .image("https://casaysaluddroguerias.com/wp-content/uploads/2022/08/ACETAMINOFEN-500-MG-X-100-TAB-LAFRANCOL.jpg")
            .category(farmacia).price(1500.0).build());

    Product alcohol = productRepository.save(Product.builder()
            .name("Alcohol Antiséptico 500ml")
            .image("https://www.kipclin.com/images/virtuemart/product/ALCOHOL%20ANTISEPTICO%20JGB%20BOTELLA%20700%20ML-min.jpg")
            .category(farmacia).price(6000.0).build());

    Product ibuprofeno = productRepository.save(Product.builder()
            .name("Ibuprofeno 400mg")
            .image("https://www.lasanteca.com/userfiles/2018/12/IBUPROFENO-800MG-CAJA-POR-50-TABLETAS-INCLINADO.jpg")
            .category(farmacia).price(2500.0).build());

    Product vendaje = productRepository.save(Product.builder()
            .name("Vendaje Elástico 5cm")
            .image("https://m.media-amazon.com/images/I/81UFHInX5HL._UF894,1000_QL80_.jpg")
            .category(farmacia).price(4000.0).build());

    Product termometro = productRepository.save(Product.builder()
            .name("Termómetro Digital")
            .image("https://profamiliarmanizales.com/wp-content/uploads/2024/07/200029662-1.jpg")
            .category(farmacia).price(15000.0).build());

    Product cremapiel = productRepository.save(Product.builder()
            .name("Crema Hidratante Nivea")
            .image("https://img.nivea.com/-/media/miscellaneous/media-center-items/f/c/0/b3cfc21dbc1f482ba3e2acf2a6c5c15c-web_1010x1180_transparent_png.png")
            .category(farmacia).price(12000.0).build());

    Product pastadental = productRepository.save(Product.builder()
            .name("Pasta Dental Colgate")
            .image("https://thumbs.dreamstime.com/b/colgate-18150473.jpg")
            .category(farmacia).price(7000.0).build());

    Product cepillo = productRepository.save(Product.builder()
            .name("Cepillo Dental Oral-B")
            .image("https://cdn1.totalcommerce.cloud/mercadozapatoca/product-image/es/cepillo-dental-oral-b-sensitive-purificacion-x2u-1.webp")
            .category(farmacia).price(5000.0).build());

    Product analgésico = productRepository.save(Product.builder()
            .name("Analgésico Naproxeno 250mg")
            .image("https://www.drogueriasanjorge.com/wp-content/uploads/2024/04/NAPROXENO-500-MG-10-TABLETAS-AG.jpg")
            .category(farmacia).price(3500.0).build());

    Product vitaminas = productRepository.save(Product.builder()
            .name("Vitaminas Centrum")
            .image("https://m.media-amazon.com/images/I/71O7IMxoXyL.jpg")
            .category(farmacia).price(20000.0).build());

    productVariantRepository.saveAll(Arrays.asList(
        ProductVariant.builder().product(acetaminofen).size("Tabletas x10").price(1500.0).stock(300).build(),
        ProductVariant.builder().product(acetaminofen).size("Tabletas x20").price(3000.0).stock(150).build(),
        ProductVariant.builder().product(alcohol).size("500ml").price(6000.0).stock(70).build(),
        ProductVariant.builder().product(alcohol).size("1L").price(11000.0).stock(30).offerPrice(10000.0).build(),
        ProductVariant.builder().product(ibuprofeno).size("Tabletas x10").price(2500.0).stock(200).build(),
        ProductVariant.builder().product(ibuprofeno).size("Tabletas x20").price(4500.0).stock(100).build(),
        ProductVariant.builder().product(vendaje).size("1 unidad").price(4000.0).stock(100).build(),
        ProductVariant.builder().product(termometro).size("1 unidad").price(15000.0).stock(20).build(),
        ProductVariant.builder().product(cremapiel).size("100ml").price(12000.0).stock(40).build(),
        ProductVariant.builder().product(cremapiel).size("200ml").price(20000.0).stock(20).offerPrice(18000.0).build(),
        ProductVariant.builder().product(pastadental).size("100g").price(7000.0).stock(80).build(),
        ProductVariant.builder().product(cepillo).size("1 unidad").price(5000.0).stock(60).build(),
        ProductVariant.builder().product(analgésico).size("Tabletas x10").price(3500.0).stock(150).build(),
        ProductVariant.builder().product(vitaminas).size("100 tabletas").price(20000.0).stock(30).build()
    ));

    // =========================
    // PAPELERÍA (10 productos)
    // =========================
    Product cuaderno = productRepository.save(Product.builder()
            .name("Cuaderno Universitario")
            .image("https://cdn1.totalcommerce.cloud/normaco/product-image/es/agenda-premium-kiut-2026-your-presence-matters-2.webp")
            .category(papeleria).price(4000.0).build());

    Product lapiz = productRepository.save(Product.builder()
            .name("Lápiz HB")
            .image("https://panafargo.com/wp-content/uploads/2024/08/lapiz-2HB-jumbo.jpg")
            .category(papeleria).price(1000.0).build());

    Product borrador = productRepository.save(Product.builder()
            .name("Borrador Faber-Castell")
            .image("https://medios.papeleriamodelo.com/wp-content/uploads/2020/06/borrador-negro-faber-castell-tk20b-2.jpg")
            .category(papeleria).price(1500.0).build());

    Product marcador = productRepository.save(Product.builder()
            .name("Marcador Permanente")
            .image("https://acdn-us.mitiendanube.com/stores/399/204/products/marcador-permanente-doricolor-azul1-78c28c0575c371dec915934728143982-640-0.jpg")
            .category(papeleria).price(2500.0).build());

    Product regla = productRepository.save(Product.builder()
            .name("Regla Plástica 30cm")
            .image("https://medios.papeleriamodelo.com/wp-content/uploads/2015/08/regla-30-economica.jpg")
            .category(papeleria).price(2000.0).build());

    Product carpeta = productRepository.save(Product.builder()
            .name("Carpeta de Anillas")
            .image("https://i.pinimg.com/736x/85/8d/7d/858d7d46c6ea6c77931467153f6933b1.jpg")
            .category(papeleria).price(5000.0).build());

    Product tijera = productRepository.save(Product.builder()
            .name("Tijeras Escolares")
            .image("https://www.shutterstock.com/image-photo/school-scissors-open-green-handle-260nw-2486154153.jpg")
            .category(papeleria).price(3500.0).build());

    Product pegamento = productRepository.save(Product.builder()
            .name("Pegamento Líquido")
            .image("https://lacasadelestudiante.com.co/wp-content/uploads/2021/05/colbon-sipega.jpg")
            .category(papeleria).price(3000.0).build());

    Product resaltador = productRepository.save(Product.builder()
            .name("Resaltador Fluorescente")
            .image("https://www.suescun.com.co/wp-content/uploads/2021/06/resaltador-pelikan-verde-1.jpg")
            .category(papeleria).price(2500.0).build());

    Product cinta = productRepository.save(Product.builder()
            .name("Cinta Adhesiva")
            .image("https://comercialpapelera.com.co/tienda/3679-large_default/cinta-transparente-48mx100m.jpg")
            .category(papeleria).price(2000.0).build());

    productVariantRepository.saveAll(Arrays.asList(
        ProductVariant.builder().product(cuaderno).size("100 hojas").price(4000.0).stock(80).build(),
        ProductVariant.builder().product(lapiz).size("1 unidad").price(1000.0).stock(200).build(),
        ProductVariant.builder().product(borrador).size("1 unidad").price(1500.0).stock(150).build(),
        ProductVariant.builder().product(marcador).size("1 unidad").price(2500.0).stock(100).build(),
        ProductVariant.builder().product(regla).size("30cm").price(2000.0).stock(120).build(),
        ProductVariant.builder().product(carpeta).size("1 unidad").price(5000.0).stock(60).build(),
        ProductVariant.builder().product(tijera).size("1 unidad").price(3500.0).stock(70).build(),
        ProductVariant.builder().product(pegamento).size("50ml").price(3000.0).stock(90).build(),
        ProductVariant.builder().product(resaltador).size("1 unidad").price(2500.0).stock(100).build(),
        ProductVariant.builder().product(cinta).size("1 unidad").price(2000.0).stock(80).build()
    ));

    // =========================
    // CARNES (10 productos)
    // =========================
    Product res = productRepository.save(Product.builder()
            .name("Carne de Res")
            .image("https://www.shutterstock.com/image-photo/meat-pulp-piece-fresh-beef-600nw-2518106541.jpg")
            .category(carnes).price(25000.0).build());

    Product pollo = productRepository.save(Product.builder()
            .name("Carne de Pollo")
            .image("https://definicion.de/wp-content/uploads/2013/05/pollo-1.jpg")
            .category(carnes).price(15000.0).build());

    Product cerdo = productRepository.save(Product.builder()
            .name("Carne de Cerdo")
            .image("https://thumbs.dreamstime.com/b/trozos-de-carne-cerdo-cruda-aislados-fondo-blanco-179912220.jpg")
            .category(carnes).price(20000.0).build());

    Product pescado = productRepository.save(Product.builder()
            .name("Filete de Pescado")
            .image("https://www.shutterstock.com/image-photo/raw-salmon-steaks-trout-steak-260nw-2298564035.jpg")
            .category(carnes).price(18000.0).build());

    Product salchicha = productRepository.save(Product.builder()
            .name("Salchicha Viena")
            .image("https://supermercadometropolis.com/wp-content/uploads/2021/07/SALCHICHA-VIENA-RONDA-150-G-min-1.jpg")
            .category(carnes).price(12000.0).build());

    Product chorizo = productRepository.save(Product.builder()
            .name("Chorizo Criollo")
            .image("https://t3.ftcdn.net/jpg/01/66/15/14/360_F_166151446_xDu7QvOwMnWu72Jk4R56ZGj2IvOsYXBM.jpg")
            .category(carnes).price(14000.0).build());

    Product jamon = productRepository.save(Product.builder()
            .name("Jamón de Pavo")
            .image("https://vaquitaexpress.com.co/media/catalog/product/cache/e89ece728e3939ca368b457071d3c0be/7/7/7701101356210_30.jpg")
            .category(carnes).price(18000.0).build());

    Product tocino = productRepository.save(Product.builder()
            .name("Tocino Ahumado")
            .image("https://d31f1ehqijlcua.cloudfront.net/n/a/b/2/5/ab25cfa4be76806bf8d4211b56e383bf560bd95f_DeliMeats_313730_01.jpg")
            .category(carnes).price(22000.0).build());

    Product carneMolida = productRepository.save(Product.builder()
            .name("Carne Molida de Res")
            .image("https://www.shutterstock.com/image-photo/minced-beef-meat-isolated-ground-600nw-2104230329.jpg")
            .category(carnes).price(20000.0).build());

    Product pechuga = productRepository.save(Product.builder()
            .name("Pechuga de Pollo")
            .image("https://thumbs.dreamstime.com/b/una-pechuga-de-pollo-cruda-39444717.jpg")
            .category(carnes).price(18000.0).build());

    productVariantRepository.saveAll(Arrays.asList(
        ProductVariant.builder().product(res).size("500g").price(25000.0).stock(50).build(),
        ProductVariant.builder().product(res).size("1kg").price(48000.0).stock(30).build(),
        ProductVariant.builder().product(pollo).size("500g").price(15000.0).stock(60).build(),
        ProductVariant.builder().product(pollo).size("1kg").price(29000.0).stock(40).build(),
        ProductVariant.builder().product(cerdo).size("500g").price(20000.0).stock(50).build(),
        ProductVariant.builder().product(cerdo).size("1kg").price(38000.0).stock(20).build(),
        ProductVariant.builder().product(pescado).size("500g").price(18000.0).stock(40).build(),
        ProductVariant.builder().product(pescado).size("1kg").price(35000.0).stock(20).build(),
        ProductVariant.builder().product(salchicha).size("250g").price(12000.0).stock(50).build(),
        ProductVariant.builder().product(chorizo).size("250g").price(14000.0).stock(50).build(),
        ProductVariant.builder().product(jamon).size("250g").price(18000.0).stock(40).build(),
        ProductVariant.builder().product(tocino).size("250g").price(22000.0).stock(20).build(),
        ProductVariant.builder().product(carneMolida).size("500g").price(20000.0).stock(60).offerPrice(18000.0).build(),
        ProductVariant.builder().product(pechuga).size("500g").price(18000.0).stock(50).build()
    ));
}


                // Usuarios
                if (userRepository.count() == 0) {
                        userRepository.save(User.builder()
                                        .name("Admin")
                                        .email("admin@mail.com")
                                        .password(passwordEncoder.encode("admin123"))
                                        .role(User.Role.ROLE_ADMINISTRATOR)
                                        .build());

                        userRepository.save(User.builder()
                                        .name("pepe")
                                        .email("pepe@mail.com")
                                        .password(passwordEncoder.encode("pepe123"))
                                        .role(User.Role.ROLE_CLIENT)
                                        .build());

                        userRepository.save(User.builder()
                                        .name("juan")
                                        .email("juan@mail.com")
                                        .password(passwordEncoder.encode("juan123"))
                                        .role(User.Role.ROLE_CLIENT)
                                        .build());

                        userRepository.save(User.builder()
                                        .name("maria")
                                        .email("maria@mail.com")
                                        .password(passwordEncoder.encode("maria123"))
                                        .role(User.Role.ROLE_CLIENT)
                                        .build());

                        userRepository.save(User.builder()
                                .name("carlos")
                                .email("carlos@mail.com")
                                .password(passwordEncoder.encode("carlos123"))
                                .role(User.Role.ROLE_CLIENT)
                                .build());

                        userRepository.save(User.builder()
                                .name("laura")
                                .email("laura@mail.com")
                                .password(passwordEncoder.encode("laura123"))
                                .role(User.Role.ROLE_CLIENT)
                                .build());

                        userRepository.save(User.builder()
                                .name("andres")
                                .email("andres@mail.com")
                                .password(passwordEncoder.encode("andres123"))
                                .role(User.Role.ROLE_CLIENT)
                                .build());

                        userRepository.save(User.builder()
                                .name("sofia")
                                .email("sofia@mail.com")
                                .password(passwordEncoder.encode("sofia123"))
                                .role(User.Role.ROLE_CLIENT)
                                .build());

                        userRepository.save(User.builder()
                                .name("diego")
                                .email("diego@mail.com")
                                .password(passwordEncoder.encode("diego123"))
                                .role(User.Role.ROLE_CLIENT)
                                .build());
                }

                // Órdenes
                if (orderRepository.count() == 0) {
                        User pepe = userRepository.findByEmail("pepe@mail.com").orElseThrow();
                        User juan = userRepository.findByEmail("juan@mail.com").orElseThrow();
                        User maria = userRepository.findByEmail("maria@mail.com").orElseThrow();

                        ProductVariant coca400 = productVariantRepository.findByProduct_NameAndSize("Gaseosa Coca-Cola", "400ml").orElseThrow();
                        ProductVariant coca3L = productVariantRepository.findByProduct_NameAndSize("Gaseosa Coca-Cola", "3L").orElseThrow();
                        ProductVariant pepsi355 = productVariantRepository.findByProduct_NameAndSize("Gaseosa Pepsi", "355ml").orElseThrow();
                        ProductVariant agua600 = productVariantRepository.findByProduct_NameAndSize("Agua Cristal", "600ml").orElseThrow();
                        ProductVariant doritos150 = productVariantRepository.findByProduct_NameAndSize("Doritos Nacho", "150g").orElseThrow();
                        ProductVariant ariel2kg = productVariantRepository.findByProduct_NameAndSize("Detergente Ariel", "2kg").orElseThrow();

                        // 1️⃣ Pedido de Pepe
                        Order order1 = orderRepository.save(Order.builder()
                                        .user(pepe)
                                        .date(LocalDateTime.now().minusDays(5))
                                        .status(Order.OrderStatus.DONE)
                                        .address("Calle 123 #45-67, Bogotá")
                                        .paymentMethod("Tarjeta")
                                        .total(8500.0)
                                        .build());

                        orderDetailRepository.saveAll(Arrays.asList(
                                        OrderDetail.builder()
                                                        .order(order1)
                                                        .productVariant(coca400)
                                                        .amount(1)
                                                        .unitPrice(2500.0)
                                                        .subtotal(2500.0)
                                                        .build(),
                                        OrderDetail.builder()
                                                        .order(order1)
                                                        .productVariant(doritos150)
                                                        .amount(1)
                                                        .unitPrice(4500.0)
                                                        .subtotal(4500.0)
                                                        .build()
                        ));

                        // 2️⃣ Pedido de Juan
                        Order order2 = orderRepository.save(Order.builder()
                                        .user(juan)
                                        .date(LocalDateTime.now().minusDays(3))
                                        .status(Order.OrderStatus.PENDING)
                                        .address("Carrera 45 #10-50, Medellín")
                                        .paymentMethod("Efectivo")
                                        .total(10800.0)
                                        .build());

                        orderDetailRepository.saveAll(Arrays.asList(
                                        OrderDetail.builder()
                                                        .order(order2)
                                                        .productVariant(agua600)
                                                        .amount(2)
                                                        .unitPrice(1800.0)
                                                        .subtotal(3600.0)
                                                        .build(),
                                        OrderDetail.builder()
                                                        .order(order2)
                                                        .productVariant(pepsi355)
                                                        .amount(2)
                                                        .unitPrice(2800.0)
                                                        .subtotal(5600.0)
                                                        .build()
                        ));

                        // 3️⃣ Pedido de María
                        Order order3 = orderRepository.save(Order.builder()
                                        .user(maria)
                                        .date(LocalDateTime.now().minusDays(2))
                                        .status(Order.OrderStatus.DONE)
                                        .address("Av. 30 de Agosto #22, Pereira")
                                        .paymentMethod("Nequi")
                                        .total(15000.0)
                                        .build());

                        orderDetailRepository.save(OrderDetail.builder()
                                        .order(order3)
                                        .productVariant(ariel2kg)
                                        .amount(1)
                                        .unitPrice(12000.0)
                                        .subtotal(12000.0)
                                        .build());

                        // 4️⃣ Segundo pedido de Pepe
                        Order order4 = orderRepository.save(Order.builder()
                                        .user(pepe)
                                        .date(LocalDateTime.now().minusDays(1))
                                        .status(Order.OrderStatus.PENDING)
                                        .address("Calle 123 #45-67, Bogotá")
                                        .paymentMethod("Tarjeta")
                                        .total(9000.0)
                                        .build());

                        orderDetailRepository.save(OrderDetail.builder()
                                        .order(order4)
                                        .productVariant(coca3L)
                                        .amount(1)
                                        .unitPrice(8000.0)
                                        .subtotal(8000.0)
                                        .build());

                        // 5️⃣ Pedido de Juan (finalizado)
                        Order order5 = orderRepository.save(Order.builder()
                                        .user(juan)
                                        .date(LocalDateTime.now().minusDays(7))
                                        .status(Order.OrderStatus.DONE)
                                        .address("Carrera 45 #10-50, Medellín")
                                        .paymentMethod("Efectivo")
                                        .total(3500.0)
                                        .build());

                        orderDetailRepository.save(OrderDetail.builder()
                                        .order(order5)
                                        .productVariant(agua600)
                                        .amount(2)
                                        .unitPrice(1750.0)
                                        .subtotal(3500.0)
                                        .build());

                        // 6️⃣ Pedido de María (nuevo)
                        Order order6 = orderRepository.save(Order.builder()
                                        .user(maria)
                                        .date(LocalDateTime.now())
                                        .status(Order.OrderStatus.PENDING)
                                        .address("Av. 30 de Agosto #22, Pereira")
                                        .paymentMethod("Efectivo")
                                        .total(6300.0)
                                        .build());

                        orderDetailRepository.saveAll(Arrays.asList(
                                        OrderDetail.builder()
                                                        .order(order6)
                                                        .productVariant(doritos150)
                                                        .amount(1)
                                                        .unitPrice(4500.0)
                                                        .subtotal(4500.0)
                                                        .build(),
                                        OrderDetail.builder()
                                                        .order(order6)
                                                        .productVariant(agua600)
                                                        .amount(1)
                                                        .unitPrice(1800.0)
                                                        .subtotal(1800.0)
                                                        .build()
                        ));
                }
        }
}
