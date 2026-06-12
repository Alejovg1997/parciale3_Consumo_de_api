package com.example.apis_movil.model

data class DogResponse(
    val message: String,  // URL de la imagen
    val status: String
)

data class DogBreedsResponse(
    val message: Map<String, List<String>>,  // { "husky": [], "labrador": [] }
    val status: String
)
