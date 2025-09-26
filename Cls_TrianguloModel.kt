package com.example.triangulo4amvp.Model

import com.example.triangulo4amvp.Contract.Triangulocontract
import kotlin.math.sqrt

class Cls_TrianguloModel : Triangulocontract.TrianguloModel {
    override fun CalcularArea(
        lado1: Float,
        lado2: Float,
        lado3: Float
    ): Float {
        val s = (lado1 + lado2 + lado3) / 2
        return sqrt(s * (s - lado1) * (s - lado2) * (s - lado3)).toFloat()
    }

    override fun CalcualrPerimetro(
        lado1: Float,
        lado2: Float,
        lado3: Float
    ): Float {
        return lado1 + lado2 + lado3
    }

    override fun VerificarTriangulo(
        lado1: Float,
        lado2: Float,
        lado3: Float
    ): Boolean {
        return (lado1 + lado2 > lado3) && (lado1 + lado3 > lado2) && (lado2 + lado3 > lado1)
    }

    override fun CalcularTipoTriangulo(
        lado1: Float,
        lado2: Float,
        lado3: Float
    ): String {
        return when {
            lado1 == lado2 && lado2 == lado3 -> "Equilatero"
            lado1 != lado2 && lado2 != lado3 && lado1 != lado3 -> "Escaleno"
            else -> "Isosceles"
        }
    }

    override fun CalcularAreaCuadrado(lado: Float): Float {
        return lado * lado
    }

    override fun CalcularPerimetroCuadrado(lado: Float): Float {
        return 4 * lado
    }
}