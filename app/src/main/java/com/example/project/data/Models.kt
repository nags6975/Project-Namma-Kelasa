package com.example.project.data

import java.util.UUID

enum class Skill {
    PAINTER, TILER, GARDENER, ELECTRICIAN, PLUMBER, CARPENTER, MASON
}

data class Worker(
    val id: String = UUID.randomUUID().toString(),
    val name: String,
    val skill: Skill,
    val experienceYears: Int,
    val dailyWage: Double,
    val location: String,
    val rating: Float,
    val reviewCount: Int,
    val availability: Boolean = true,
    val contactNumber: String,
    val profileImageUrl: String? = null,
)

data class Customer(
    val id: String = UUID.randomUUID().toString(),
    val name: String,
    val email: String,
    val phoneNumber: String,
    val address: String,
)

data class Booking(
    val id: String = UUID.randomUUID().toString(),
    val workerId: String,
    val customerId: String,
    val skill: Skill,
    val date: String,
    val time: String,
    val status: BookingStatus = BookingStatus.PENDING,
    val totalAmount: Double,
)

enum class BookingStatus {
    PENDING, CONFIRMED, COMPLETED, CANCELLED
}

data class Review(
    val id: String = UUID.randomUUID().toString(),
    val workerId: String,
    val customerId: String,
    val customerName: String,
    val rating: Float,
    val comment: String,
    val date: String,
)
