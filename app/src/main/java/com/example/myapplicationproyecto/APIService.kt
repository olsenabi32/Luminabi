package com.example.myapplicationproyecto

import okhttp3.ResponseBody
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path


interface ApiService {
    //Para crear cuenta
    @POST("register")
    suspend fun registerUser(@Body body: HashMap<String, String>): Response<RegisterResponse>

    //Para login (¡Solo mandamos lo necesario!)
    @POST("login")
    suspend fun loginUser(@Body loginData: LoginRequest): Response<LoginResponse>

    @GET("grief-stages")
    suspend fun getGriefStages(): Response<List<EtapaDuelo>>

    @GET("posts")
    suspend fun getPosts(): Response<List<Post>>

    @DELETE("posts/{id}")
    suspend fun deletePost(@Path("id") id: Int): Response<ResponseBody>

    // Actualizar perfil
    @PUT("user/update/{id}")
    suspend fun updateProfile(@Path("id") id: Int, @Body datos: HashMap<String, String>): Response<ResponseBody>

    // Eliminar cuenta
    @DELETE("user/delete/{id}")
    suspend fun deleteAccount(@Path("id") id: Int): Response<ResponseBody>


    //Publicar un nuevo mensaje enviando el mismo objeto Post
    @POST("posts")
    suspend fun createPost(
        @Body post: Post
    ): Response<Post>

    @GET("user/{id}")
    suspend fun getUser(@Path("id") id: Int): Response<User>
}