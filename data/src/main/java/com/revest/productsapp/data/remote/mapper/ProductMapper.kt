package com.revest.productsapp.data.remote.mapper

import com.revest.productsapp.data.remote.dto.ProductDto
import com.revest.productsapp.domain.model.Product

fun ProductDto.toDomain(): Product {
    return Product(
        id = id,
        title = title,
        description = description,
        price = price,
        rating = rating,
        brand = brand,
        category = category,
        thumbnail = thumbnail,
        images = images
    )
}
