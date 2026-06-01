package com.example.data.api

import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.Query

interface ZxpediaApi {

    @GET("health")
    suspend fun getHealth(): HealthResponse

    @POST("auth/login")
    suspend fun login(@Body request: LoginRequest): LoginResponse
    
    @POST("auth/register")
    suspend fun register(@Body request: RegisterRequest): RegisterResponse

    @GET("dashboard")
    suspend fun getDashboard(): DashboardResponse

    @GET("products/{catalog}")
    suspend fun getProducts(
        @Path("catalog") catalog: String,
        @Query("brand") brand: String? = null,
        @Query("search") search: String? = null
    ): ProductsResponse

    @GET("profile")
    suspend fun getProfile(): ProfileResponse
}

// Data Classes (simplified for rapid PRD implementation)
data class BaseResponse<T>(val message: String, val data: T)
data class HealthResponse(val status: String, val timestamp: String)

data class LoginRequest(val email: String, val password: String, val device_name: String = "android")
data class LoginResponse(val message: String, val data: LoginData)
data class LoginData(val token: String, val user: User)

data class RegisterRequest(val name: String, val email: String, val password: String, val password_confirmation: String)
data class RegisterResponse(val message: String, val data: RegisterData)
data class RegisterData(val email: String, val email_verified: Boolean)
    
data class User(val id: Int, val name: String, val email: String, val balance: Int, val role: String)

data class DashboardResponse(val data: DashboardData)
data class DashboardData(
    val user: User?,
    val balances: Balances,
    val stats: Stats,
    val recent_transactions: List<Transaction>,
    val announcements: List<Announcement>
)
data class Balances(val vpn: Int, val data_package: Int)
data class Stats(val vpn_accounts: Int, val active_vpn_accounts: Int, val pending_topups: Int)
data class Transaction(val id: Int, val amount: Int, val description: String, val created_at: String)
data class Announcement(val id: Int, val title: String, val image_url: String?)

data class ProductsResponse(val data: List<Product>)
data class Product(val id: Int, val name: String, val code: String, val price: Int, val brand: String)

data class ProfileResponse(val data: User)
