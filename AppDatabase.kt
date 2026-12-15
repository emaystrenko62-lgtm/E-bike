package ru.ebikemanager.data

import android.content.Context
import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface AppDao {
    @Query("SELECT * FROM couriers ORDER BY createdAt DESC") fun couriers(): Flow<List<Courier>>
    @Query("SELECT * FROM contracts ORDER BY contractDate DESC") fun contracts(): Flow<List<Contract>>
    @Query("SELECT * FROM payments ORDER BY paidAt DESC") fun payments(): Flow<List<Payment>>
    @Query("SELECT * FROM contracts WHERE courierId = :courierId ORDER BY contractDate DESC") fun contractsFor(courierId: Long): Flow<List<Contract>>
    @Query("SELECT * FROM payments WHERE contractId = :contractId ORDER BY paidAt DESC") fun paymentsFor(contractId: Long): Flow<List<Payment>>
    @Insert suspend fun addCourier(courier: Courier): Long
    @Insert suspend fun addContract(contract: Contract): Long
    @Insert suspend fun addPayment(payment: Payment): Long
    @Update suspend fun updateContract(contract: Contract)
    @Query("SELECT COALESCE(SUM(amountKopecks),0) FROM payments WHERE contractId = :contractId") suspend fun paidFor(contractId: Long): Long
}

@Database(entities = [Courier::class, Contract::class, Payment::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun dao(): AppDao
    companion object {
        @Volatile private var INSTANCE: AppDatabase? = null
        fun get(context: Context): AppDatabase = INSTANCE ?: synchronized(this) {
            INSTANCE ?: Room.databaseBuilder(context.applicationContext, AppDatabase::class.java, "ebike_manager.db").build().also { INSTANCE = it }
        }
    }
}
