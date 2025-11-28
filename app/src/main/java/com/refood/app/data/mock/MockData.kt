package com.refood.app.data.mock

import com.refood.app.domain.model.Category
import com.refood.app.domain.model.MenuCategory
import com.refood.app.domain.model.MenuChoice
import com.refood.app.domain.model.MenuItem
import com.refood.app.domain.model.MenuOption
import com.refood.app.domain.model.Restaurant

object MockData {
    
    val categories = listOf(
        Category(1, "Pizza", "🍕"),
        Category(2, "Burger", "🍔"),
        Category(3, "Sushi", "🍣"),
        Category(4, "Mexican", "🌮"),
        Category(5, "Chinese", "🥡"),
        Category(6, "Italian", "🍝"),
        Category(7, "Dessert", "🍰"),
        Category(8, "Coffee", "☕")
    )
    
    val restaurants = listOf(
        Restaurant(
            id = 1,
            name = "La Pizzeria Italiana",
            description = "Auténtica pizza napolitana horneada en horno de leña",
            address = "Calle Mayor 123, Madrid",
            logo = null,
            banner = null,
            rating = 4.8,
            totalReviews = 234,
            minPreparationTime = 20,
            maxPreparationTime = 35,
            deliveryCost = 2.50,
            isOpen = true,
            bestDiscount = 15.0
        ),
        Restaurant(
            id = 2,
            name = "Burger House",
            description = "Las mejores hamburguesas gourmet de la ciudad",
            address = "Av. Principal 456, Madrid",
            logo = null,
            banner = null,
            rating = 4.5,
            totalReviews = 189,
            minPreparationTime = 15,
            maxPreparationTime = 25,
            deliveryCost = 1.99,
            isOpen = true,
            bestDiscount = 0.0
        ),
        Restaurant(
            id = 3,
            name = "Sakura Sushi",
            description = "Sushi fresco preparado por chefs japoneses",
            address = "Plaza del Sol 78, Madrid",
            logo = null,
            banner = null,
            rating = 4.9,
            totalReviews = 412,
            minPreparationTime = 25,
            maxPreparationTime = 40,
            deliveryCost = 3.50,
            isOpen = true,
            bestDiscount = 20.0
        ),
        Restaurant(
            id = 4,
            name = "Taquería El Mexicano",
            description = "Auténticos tacos y burritos mexicanos",
            address = "Calle Luna 90, Madrid",
            logo = null,
            banner = null,
            rating = 4.6,
            totalReviews = 156,
            minPreparationTime = 10,
            maxPreparationTime = 20,
            deliveryCost = 0.0,
            isOpen = false,
            bestDiscount = 10.0
        ),
        Restaurant(
            id = 5,
            name = "Dragon Palace",
            description = "Cocina china tradicional y dim sum",
            address = "Av. Asia 234, Madrid",
            logo = null,
            banner = null,
            rating = 4.3,
            totalReviews = 98,
            minPreparationTime = 20,
            maxPreparationTime = 30,
            deliveryCost = 2.00,
            isOpen = true,
            bestDiscount = 0.0
        ),
        Restaurant(
            id = 6,
            name = "Dolce Vita",
            description = "Pasta fresca y postres italianos caseros",
            address = "Calle Roma 567, Madrid",
            logo = null,
            banner = null,
            rating = 4.7,
            totalReviews = 267,
            minPreparationTime = 25,
            maxPreparationTime = 40,
            deliveryCost = 0.0,
            isOpen = true,
            bestDiscount = 25.0
        )
    )
    
    val featuredRestaurants = restaurants.filter { it.bestDiscount > 0 }
    
    val nearbyRestaurants = restaurants.filter { it.isOpen }
    
    // Menu categories for restaurant 1 (La Pizzeria Italiana)
    val menuCategories = listOf(
        MenuCategory(1, 1, "Pizzas Clásicas", 0),
        MenuCategory(2, 1, "Pizzas Especiales", 1),
        MenuCategory(3, 1, "Pastas", 2),
        MenuCategory(4, 1, "Entrantes", 3),
        MenuCategory(5, 1, "Bebidas", 4),
        MenuCategory(6, 1, "Postres", 5)
    )
    
    // Common options for pizzas
    private val pizzaSizeOption = MenuOption(
        id = 1,
        name = "Tamaño",
        minChoices = 1,
        maxChoices = 1,
        isRequired = true,
        choices = listOf(
            MenuChoice(1, "Personal (20 cm)", 0.0, true),
            MenuChoice(2, "Mediana (30 cm)", 8.00, true),
            MenuChoice(3, "Familiar (40 cm)", 16.00, true)
        )
    )
    
    private val pizzaCrustOption = MenuOption(
        id = 2,
        name = "Tipo de Masa",
        minChoices = 1,
        maxChoices = 1,
        isRequired = true,
        choices = listOf(
            MenuChoice(4, "Masa tradicional", 0.0, true),
            MenuChoice(5, "Masa delgada y crujiente", 0.0, true),
            MenuChoice(6, "Borde relleno de queso", 4.50, true),
            MenuChoice(7, "Masa integral", 2.00, true)
        )
    )
    
    private val pizzaExtrasOption = MenuOption(
        id = 3,
        name = "Ingredientes Extra",
        minChoices = 0,
        maxChoices = 5,
        isRequired = false,
        choices = listOf(
            MenuChoice(8, "Extra queso mozzarella", 3.50, true),
            MenuChoice(9, "Pepperoni", 4.00, true),
            MenuChoice(10, "Champiñones frescos", 3.00, true),
            MenuChoice(11, "Jamón serrano", 5.00, true),
            MenuChoice(12, "Aceitunas negras", 2.50, true),
            MenuChoice(13, "Rúcula fresca", 2.00, true),
            MenuChoice(14, "Anchoas", 4.50, false)
        )
    )
    
    // Pasta options
    private val pastaTypeOption = MenuOption(
        id = 4,
        name = "Tipo de Pasta",
        minChoices = 1,
        maxChoices = 1,
        isRequired = true,
        choices = listOf(
            MenuChoice(15, "Spaghetti", 0.0, true),
            MenuChoice(16, "Penne", 0.0, true),
            MenuChoice(17, "Fettuccine", 0.0, true),
            MenuChoice(18, "Rigatoni", 0.0, true),
            MenuChoice(19, "Tagliatelle", 1.50, true)
        )
    )
    
    private val pastaAddonsOption = MenuOption(
        id = 5,
        name = "Añadir a tu pasta",
        minChoices = 0,
        maxChoices = 3,
        isRequired = false,
        choices = listOf(
            MenuChoice(20, "Pollo a la parrilla", 6.00, true),
            MenuChoice(21, "Camarones", 8.00, true),
            MenuChoice(22, "Tocino crujiente", 4.00, true),
            MenuChoice(23, "Extra parmesano", 2.50, true)
        )
    )
    
    // Beverage options
    private val beverageSizeOption = MenuOption(
        id = 6,
        name = "Tamaño",
        minChoices = 1,
        maxChoices = 1,
        isRequired = true,
        choices = listOf(
            MenuChoice(24, "Regular (330ml)", 0.0, true),
            MenuChoice(25, "Grande (500ml)", 2.00, true)
        )
    )
    
    // Gelato options
    private val gelatoFlavorOption = MenuOption(
        id = 7,
        name = "Sabores (elige 3)",
        minChoices = 3,
        maxChoices = 3,
        isRequired = true,
        choices = listOf(
            MenuChoice(26, "Vainilla", 0.0, true),
            MenuChoice(27, "Chocolate", 0.0, true),
            MenuChoice(28, "Fresa", 0.0, true),
            MenuChoice(29, "Pistacho", 0.0, true),
            MenuChoice(30, "Tiramisú", 0.0, true),
            MenuChoice(31, "Limón", 0.0, true),
            MenuChoice(32, "Stracciatella", 0.0, true)
        )
    )
    
    private val gelatoToppingsOption = MenuOption(
        id = 8,
        name = "Toppings",
        minChoices = 0,
        maxChoices = 2,
        isRequired = false,
        choices = listOf(
            MenuChoice(33, "Salsa de chocolate", 1.50, true),
            MenuChoice(34, "Crema batida", 1.00, true),
            MenuChoice(35, "Nueces caramelizadas", 2.00, true),
            MenuChoice(36, "Sprinkles de colores", 0.50, true)
        )
    )

    val menuItems = listOf(
        // Pizzas Clásicas
        MenuItem(1, 1, 1, "Pizza Margherita", "Tomate, mozzarella fresca, albahaca y aceite de oliva. Nuestra pizza más icónica, preparada con los mejores ingredientes italianos importados.", 28.90, 24.90, null, true, listOf(pizzaSizeOption, pizzaCrustOption, pizzaExtrasOption)),
        MenuItem(2, 1, 1, "Pizza Pepperoni", "Tomate, mozzarella y pepperoni picante. El clásico americano con nuestro toque italiano.", 32.90, null, null, true, listOf(pizzaSizeOption, pizzaCrustOption, pizzaExtrasOption)),
        MenuItem(3, 1, 1, "Pizza Quattro Formaggi", "Mozzarella, gorgonzola, parmesano y fontina. Para los amantes del queso.", 35.90, null, null, true, listOf(pizzaSizeOption, pizzaCrustOption, pizzaExtrasOption)),
        MenuItem(4, 1, 1, "Pizza Hawaiana", "Tomate, mozzarella, jamón y piña. La combinación dulce-salada que enamora.", 30.90, null, null, true, listOf(pizzaSizeOption, pizzaCrustOption, pizzaExtrasOption)),
        
        // Pizzas Especiales
        MenuItem(5, 1, 2, "Pizza Trufa Negra", "Crema de trufa, mozzarella, champiñones portobello y rúcula fresca. Una experiencia gourmet única.", 45.90, 38.90, null, true, listOf(pizzaSizeOption, pizzaCrustOption, pizzaExtrasOption)),
        MenuItem(6, 1, 2, "Pizza Diavola", "Tomate, mozzarella, salame picante, chile jalapeño y aceite de chile. Solo para valientes.", 34.90, null, null, true, listOf(pizzaSizeOption, pizzaCrustOption, pizzaExtrasOption)),
        MenuItem(7, 1, 2, "Pizza Capricciosa", "Tomate, mozzarella, jamón, alcachofas, aceitunas y champiñones. La favorita de la casa.", 36.90, null, null, true, listOf(pizzaSizeOption, pizzaCrustOption, pizzaExtrasOption)),
        
        // Pastas
        MenuItem(8, 1, 3, "Spaghetti Carbonara", "Pasta al dente con huevo, guanciale curado, pecorino romano y pimienta negra recién molida. Receta tradicional romana.", 26.90, null, null, true, listOf(pastaTypeOption, pastaAddonsOption)),
        MenuItem(9, 1, 3, "Lasagna Bolognese", "Capas de pasta fresca con ragú de carne cocinado lentamente, bechamel cremosa y parmesano gratinado.", 28.90, null, null, true, emptyList()),
        MenuItem(10, 1, 3, "Fettuccine Alfredo", "Pasta con nuestra salsa cremosa de parmesano y mantequilla. Simple pero irresistible.", 24.90, null, null, true, listOf(pastaTypeOption, pastaAddonsOption)),
        MenuItem(11, 1, 3, "Penne Arrabbiata", "Pasta con salsa de tomate casera, ajo asado y chile picante. El clásico con carácter.", 22.90, 18.90, null, true, listOf(pastaTypeOption, pastaAddonsOption)),
        
        // Entrantes
        MenuItem(12, 1, 4, "Bruschetta Clásica", "Pan rústico tostado con tomate fresco, ajo confitado, albahaca y aceite de oliva extra virgen.", 14.90, null, null, true, emptyList()),
        MenuItem(13, 1, 4, "Carpaccio de Res", "Finas láminas de res premium con rúcula, lascas de parmesano y vinagreta de limón.", 22.90, null, null, true, emptyList()),
        MenuItem(14, 1, 4, "Caprese", "Mozzarella di bufala, tomate de viña maduro, albahaca fresca y reducción de balsámico.", 18.90, null, null, true, emptyList()),
        MenuItem(15, 1, 4, "Arancini", "Bolas de arroz arborio rellenas de mozzarella fundida, fritas hasta quedar doradas.", 16.90, null, null, true, emptyList()),
        
        // Bebidas
        MenuItem(16, 1, 5, "Limonada Italiana", "Limón fresco de Amalfi con hierbabuena y un toque de miel.", 8.90, null, null, true, listOf(beverageSizeOption)),
        MenuItem(17, 1, 5, "Agua San Pellegrino", "Agua mineral con gas importada de Italia, 750ml.", 6.90, null, null, true, emptyList()),
        MenuItem(18, 1, 5, "Coca Cola", "Lata 330ml bien fría.", 5.90, null, null, true, emptyList()),
        MenuItem(19, 1, 5, "Vino de la Casa", "Copa de vino tinto Chianti o blanco Pinot Grigio, selección del sommelier.", 12.90, null, null, true, emptyList()),
        
        // Postres
        MenuItem(20, 1, 6, "Tiramisú", "Nuestro clásico postre italiano con café espresso, mascarpone cremoso y cacao amargo. Receta de la nonna.", 14.90, null, null, true, emptyList()),
        MenuItem(21, 1, 6, "Panna Cotta", "Crema italiana sedosa con coulis de frutos rojos y una hoja de menta fresca.", 12.90, null, null, true, emptyList()),
        MenuItem(22, 1, 6, "Gelato Artesanal", "3 bolas de nuestro helado artesanal hecho en casa. Elige tus sabores favoritos.", 10.90, null, null, true, listOf(gelatoFlavorOption, gelatoToppingsOption))
    )
    
    fun getMenuForRestaurant(restaurantId: Int): List<MenuItem> {
        return menuItems.filter { it.restaurantId == restaurantId }
    }
    
    fun getCategoriesForRestaurant(restaurantId: Int): List<MenuCategory> {
        return menuCategories.filter { it.restaurantId == restaurantId }
    }
    
    fun getMenuItem(id: Int): MenuItem? {
        return menuItems.find { it.id == id }
    }
}
