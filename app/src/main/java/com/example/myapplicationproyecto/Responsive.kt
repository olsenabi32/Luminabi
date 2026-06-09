package com.example.myapplicationproyecto

import com.google.gson.annotations.SerializedName
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory



data class LoginRequest(
    val username: String,
    val password: String
)

data class LoginResponse(
    val status: String,
    val message: String,
    val user: UserData?
)

data class RegisterResponse(
    val status: String,
    val message: String,
    val user: UserData?
)


data class UserData(
    val id: Int,
    val username: String,
    val first_name: String
)


data class EtapaDuelo(
    val id: Int,
    val title: String,

    @SerializedName("short_description")
    val shortDescription: String,

    val color: String, // Recibe el HEX: "#E1BEE7"

    @SerializedName("image_url")
    val imageUrl: String,

    @SerializedName("long_description")
    val longDescription: String,

    val symptoms: String?,
    val advice: String?,
    val order: Int
)


data class Post(
    @SerializedName("id") val id: Int? = null,
    @SerializedName("user_id") val userId: Int,
    @SerializedName("title") val title: String,
    @SerializedName("grief_type") val griefType: String,
    @SerializedName("content") val content: String,
    @SerializedName("created_at") val createdAt: String? = null,
    @SerializedName("updated_at") val updatedAt: String? = null
)

data class User(
    val id: Int,
    val username: String,
    val first_name: String,
    val last_name: String,
    val city: String,
    val birthdate: String,
    val password: String
)

enum class VersionEmocion(
    val consejo: String,
    val nombreCancion: String,
    val nombreArtista: String,
    val nombreImagen: String,
    val urlCancion: String
) {

    // Los enum para la pantalla de las emociones
    TRISTEZA(
        "Está bien no estar bien a veces. Date permiso para sentirlo, el sol volverá a salir.",
        "Who wants to live forever",
        "Queen",
        "@mipmap/ic_launcher_queen",
        "https://open.spotify.com/intl-es/track/3SGP8It5WDnCONyApJKRTJ?si=b61de51753164394"),

    REGULAR("Tu puedes, intenta buscar tu propia felicidad en ti mismo",
        "Opalite",
        "Taylor Swift",
        "@mipmap/ic_launcher_taylor",
        "https://open.spotify.com/intl-es/track/3yWuTOYDztXjZxdE2cIRUa?si=80f15eb5c2714ee7"),
    CALMA("Mira el lado positivo, no pasa nada, tú puedes con esto.",
        "Sometimes I'm",
        "DPR IAN",
        "@mipmap/ic_launcher_ian",
        "https://open.spotify.com/intl-es/track/3jxJsU6iTR8bmf3mbq2avt?si=4a201a77b16545c3"),

    SEMIFELIZ("No te cuestiones tanto la vida, cada día es una oportunidad",
        "C'est La Vie",
        "Amaia",
        "@mipmap/ic_launcher_amaia",
        "https://open.spotify.com/intl-es/track/2FpCmHXj7UPSuEmGXw8GFt?si=6f8fe6d96a354159"),
    FELICIDAD("¡Sigue así! Me alegro mucho de que te sientas feliz.",
        "Mixtape: Time Out",
        "Stray Kids",
        "@mipmap/ic_launcher_skz",
        "https://open.spotify.com/intl-es/track/5vMQIOhLw85H8WYIf1kEWw?si=4d720ff4d0fb4d4e")
}



object RetrofitClient {
    private const val BASE_URL = "http://192.168.1.132:8080/api/"

    val instance: ApiService by lazy {
        val retrofit = Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
        retrofit.create(ApiService::class.java)
    }
}