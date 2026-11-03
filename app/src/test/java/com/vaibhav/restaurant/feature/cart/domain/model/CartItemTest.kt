package com.vaibhav.restaurant.feature.cart.domain.model

import org.junit.Assert.assertEquals
import org.junit.Test

class CartItemTest {

    @Test
    fun `totalPrice multiplies price by quantity`() {
        val item = CartItem(
            menuItemId = "item-1",
            name = "Burger",
            price = 8.5,
            imageUrl = "",
            quantity = 3
        )

        assertEquals(25.5, item.totalPrice, 0.0001)
    }

    @Test
    fun `totalPrice is zero when quantity is zero`() {
        val item = CartItem(
            menuItemId = "item-1",
            name = "Burger",
            price = 8.5,
            imageUrl = "",
            quantity = 0
        )

        assertEquals(0.0, item.totalPrice, 0.0001)
    }
}
