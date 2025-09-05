package com.example.miprimeraapliacion.funciones

class OpMatematicas {

    fun dividirValores(valorUno:Int, valorDos:Int):String {
        try {

            var calculo_interno: Int = valorUno / valorDos
            return calculo_interno.toString()

        }catch (e: ArithmeticException){
            return "error"

        }finally {
            println("Se ha cotrolado el error")

        }
    }
}