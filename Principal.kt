package com.example.triangulo4amvp

import com.example.triangulo4amvp.Presenter.cls_TrianguloPresenter
import com.example.triangulo4amvp.View.cls_TrianguloView

fun main() {
    val vista = cls_TrianguloView()
    val presenter = cls_TrianguloPresenter(vista)
    vista.setPresenter(presenter)
    vista.inicio()
}