package com.refood.app.data.mock

import com.refood.app.domain.model.Category
import com.refood.app.domain.model.MenuCategory
import com.refood.app.domain.model.MenuItem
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
    
    val menuItems = listOf(
        // Pizzas Clásicas
        MenuItem(1, 1, 1, "Pizza Margherita", "Tomate, mozzarella fresca, albahaca y aceite de oliva", 28.90, 24.90, null, true),
        MenuItem(2, 1, 1, "Pizza Pepperoni", "Tomate, mozzarella y pepperoni picante", 32.90, null, null, true),
        MenuItem(3, 1, 1, "Pizza Quattro Formaggi", "Mozzarella, gorgonzola, parmesano y fontina", 35.90, null, null, true),
        MenuItem(4, 1, 1, "Pizza Hawaiana", "Tomate, mozzarella, jamón y piña", 30.90, null, null, true),
        
        // Pizzas Especiales
        MenuItem(5, 1, 2, "Pizza Trufa Negra", "Crema de trufa, mozzarella, champiñones y rúcula", 45.90, 38.90, null, true),
        MenuItem(6, 1, 2, "Pizza Diavola", "Tomate, mozzarella, salame picante y chile", 34.90, null, null, true),
        MenuItem(7, 1, 2, "Pizza Capricciosa", "Tomate, mozzarella, jamón, alcachofas, aceitunas y champiñones", 36.90, null, null, true),
        
        // Pastas
        MenuItem(8, 1, 3, "Spaghetti Carbonara", "Pasta con huevo, guanciale, pecorino y pimienta negra", 26.90, null, null, true),
        MenuItem(9, 1, 3, "Lasagna Bolognese", "Capas de pasta con ragú de carne y bechamel", 28.90, null, null, true),
        MenuItem(10, 1, 3, "Fettuccine Alfredo", "Pasta con salsa cremosa de parmesano", 24.90, null, null, true),
        MenuItem(11, 1, 3, "Penne Arrabbiata", "Pasta con tomate, ajo y chile picante", 22.90, 18.90, null, true),
        
        // Entrantes
        MenuItem(12, 1, 4, "Bruschetta Clásica", "Pan tostado con tomate, ajo y albahaca", 14.90, null, null, true),
        MenuItem(13, 1, 4, "Carpaccio de Res", "Finas láminas de res con rúcula y parmesano", 22.90, null, null, true),
        MenuItem(14, 1, 4, "Caprese", "Mozzarella fresca, tomate y albahaca", 18.90, null, null, true),
        MenuItem(15, 1, 4, "Arancini", "Bolas de arroz rellenas de queso, fritas", 16.90, null, null, true),
        
        // Bebidas
        MenuItem(16, 1, 5, "Limonada Italiana", "Limón fresco con hierbabuena", 8.90, null, null, true),
        MenuItem(17, 1, 5, "Agua San Pellegrino", "Agua mineral con gas 750ml", 6.90, null, null, true),
        MenuItem(18, 1, 5, "Coca Cola", "Lata 330ml", 5.90, null, null, true),
        MenuItem(19, 1, 5, "Vino de la Casa", "Copa de vino tinto o blanco", 12.90, null, null, true),
        
        // Postres
        MenuItem(20, 1, 6, "Tiramisú", "Clásico postre italiano con café y mascarpone", 14.90, null, null, true),
        MenuItem(21, 1, 6, "Panna Cotta", "Crema italiana con frutos rojos", 12.90, null, null, true),
        MenuItem(22, 1, 6, "Gelato Artesanal", "3 bolas de helado a elegir", 10.90, null, null, true)
    )
    
    fun getMenuForRestaurant(restaurantId: Int): List<MenuItem> {
        return menuItems.filter { it.restaurantId == restaurantId }
    }
    
    fun getCategoriesForRestaurant(restaurantId: Int): List<MenuCategory> {
        return menuCategories.filter { it.restaurantId == restaurantId }
    }
}
