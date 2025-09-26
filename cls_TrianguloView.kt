package com.example.triangulo4amvp.View

import com.example.triangulo4amvp.Contract.Triangulocontract

class cls_TrianguloView : Triangulocontract.TrianguloVista {

    private lateinit var presenter: Triangulocontract.TrianguloPresenter

    fun setPresenter(presentador: Triangulocontract.TrianguloPresenter) {
        presenter = presentador
    }

    fun inicio() {
        println("--- Calculadora de Figuras ---")
        println("[1] Triangulo")
        println("[2] Cuadrado")
        println("[3] Salir")
        println("Elige una opcion:")
        val figura = readln()

        when (figura) {
            "1" -> menuTriangulo()
            "2" -> menuCuadrado()
            "3" -> {
                println("Saliendo... Hasta luego")
                return
            }
            else -> {
                println("Opcion no valida.")
                inicio()
            }
        }
    }

    private fun menuTriangulo() {
        println("--- Calculadora de Triangulo ---")
        println("Captura el lado 1 del triangulo:")
        val l1 = readln().toFloatOrNull() ?: run {
            println("Entrada invalida. Volviendo al menu...")
            inicio()
            return
        }
        println("Captura el lado 2 del triangulo:")
        val l2 = readln().toFloatOrNull() ?: run {
            println("Entrada invalida. Volviendo al menu...")
            inicio()
            return
        }
        println("Captura el lado 3 del triangulo:")
        val l3 = readln().toFloatOrNull() ?: run {
            println("Entrada invalida. Volviendo al menu...")
            inicio()
            return
        }

        println("--- Menu de opciones ---")
        println("[1] Calcular el area")
        println("[2] Calcular el perimetro")
        println("[3] Determinar el tipo")
        println("[4] Volver al menu principal")
        println("Elige una opcion:")
        val op = readln()

        when (op) {
            "1" -> presenter.CalculaArea(l1, l2, l3)
            "2" -> presenter.CalculaPerimetro(l1, l2, l3)
            "3" -> presenter.CalcularTipoTriangulo(l1, l2, l3)
            "4" -> inicio()
            else -> {
                println("Opcion invalida.")
                menuTriangulo()
            }
        }
    }

    private fun menuCuadrado() {
        println("--- Calculadora de Cuadrado ---")
        println("Captura la longitud de un lado:")
        val lado = readln().toFloatOrNull() ?: run {
            println("Entrada invalida. Volviendo al menu...")
            inicio()
            return
        }

        println("--- Menu de opciones ---")
        println("[1] Calcular el area")
        println("[2] Calcular el perimetro")
        println("[3] Volver al menu principal")
        println("Elige una opcion:")
        val op = readln()

        when (op) {
            "1" -> presenter.CalculaAreaCuadrado(lado)
            "2" -> presenter.CalculaPerimetroCuadrado(lado)
            "3" -> inicio()
            else -> {
                println("Opcion invalida.")
                menuCuadrado()
            }
        }
    }

    override fun ShowArea(Area: Float) {
        println("El area del triangulo es: ${"%.2f".format(Area)} m2")
        println("Presiona Enter para continuar...")
        readln()
        inicio()
    }

    override fun ShowPerimetro(Perimetro: Float) {
        println("El perimetro del triangulo es: ${"%.2f".format(Perimetro)}")
        println("Presiona Enter para continuar...")
        readln()
        inicio()
    }

    override fun ShowTipo(Tipo: String) {
        println("El triangulo capturado es: $Tipo")
        println("Presiona Enter para continuar...")
        readln()
        inicio()
    }

    override fun ShowError() {
        println("Error! Los lados no forman un triangulo valido.")
        println("Presiona Enter para continuar...")
        readln()
        inicio()
    }

    override fun ShowAreaCuadrado(area: Float) {
        println("El area del cuadrado es: ${"%.2f".format(area)} m2")
        println("Presiona Enter para continuar...")
        readln()
        inicio()
    }

    override fun ShowPerimetroCuadrado(perimetro: Float) {
        println("El perimetro del cuadrado es: ${"%.2f".format(perimetro)}")
        println("Presiona Enter para continuar...")
        readln()
        inicio()
    }
}