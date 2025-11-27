package com.refood.app.data.mock

import com.refood.app.domain.model.Category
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
}
