package com.example.triangulo4amvp.Contract

interface Triangulocontract {

    interface TrianguloModel {
        fun CalcularArea(lado1: Float, lado2: Float, lado3: Float): Float
        fun CalcualrPerimetro(lado1: Float, lado2: Float, lado3: Float): Float
        fun VerificarTriangulo(lado1: Float, lado2: Float, lado3: Float): Boolean
        fun CalcularTipoTriangulo(lado1: Float, lado2: Float, lado3: Float): String
        fun CalcularAreaCuadrado(lado: Float): Float
        fun CalcularPerimetroCuadrado(lado: Float): Float
    }

    interface TrianguloPresenter {
        fun CalculaArea(lado1: Float, lado2: Float, lado3: Float)
        fun CalculaPerimetro(lado1: Float, lado2: Float, lado3: Float)
        fun CalcularTipoTriangulo(lado1: Float, lado2: Float, lado3: Float)
        fun CalculaAreaCuadrado(lado: Float)
        fun CalculaPerimetroCuadrado(lado: Float)
    }

    interface TrianguloVista {
        fun ShowArea(Area: Float)
        fun ShowPerimetro(Perimetro: Float)
        fun ShowTipo(Tipo: String)
        fun ShowError()
        fun ShowAreaCuadrado(area: Float)
        fun ShowPerimetroCuadrado(perimetro: Float)
    }
}