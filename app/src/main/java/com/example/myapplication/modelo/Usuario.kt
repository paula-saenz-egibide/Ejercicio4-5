package com.example.myapplication.modelo

data class Usuario(
    var nombre: String = "",
    var apellidos: String = "",
    var edad: Int = 0,
    val vehiculos: MutableList<Vehiculo> = mutableListOf()
)