package ru.ebikemanager.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "couriers")
data class Courier(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val fullName: String,
    val phone: String = "",
    val notes: String = "",
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "contracts")
data class Contract(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val courierId: Long,
    val bikeModel: String,
    val serialNumber: String = "",
    val contractDate: Long = System.currentTimeMillis(),
    val totalPriceKopecks: Long,
    val downPaymentKopecks: Long = 0,
    val termMonths: Int,
    val monthlyPaymentKopecks: Long,
    val note: String = "",
    val isClosed: Boolean = false
)

@Entity(tableName = "payments")
data class Payment(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val contractId: Long,
    val amountKopecks: Long,
    val paidAt: Long = System.currentTimeMillis(),
    val comment: String = ""
)
