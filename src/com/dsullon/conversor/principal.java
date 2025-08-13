package com.dsullon.conversor;

import com.dsullon.conversor.calculos.ConversorMoneda;

import java.math.BigDecimal;
import java.util.Scanner;

public class principal {
   public static void main(String[] args){
       Scanner teclado = new Scanner(System.in);
       Double importe = 0.0;
       int opcion = 0;

       System.out.println("Ingrese el importe");
       importe = teclado.nextDouble();

       String menu = """
                ***************************************
                Bienvenido/a al conversor de monedas
                
                1 - Dolar => Peso Argentino
                2 - Peso Argentino => Dolar
                3 - Dolar => Real Brasileño
                4 - Real Brasileño Dolar
                5 - Dolar => Peso Colombiano
                6 - Peso Colombiano => Dolar
                7 - Dolar => Sol Peruano
                8 - Sol Peruano => Dolar
                9 - Salir
                """;

       while(opcion!=9){
           System.out.println(menu);
           opcion = teclado.nextInt();
           switch (opcion) {
               case 1:
                   ConversorMoneda.convertir("USD", "ARS", importe);
                   break;
               case 2:
                   ConversorMoneda.convertir("ARS", "USD", importe);
                   break;
               case 3:
                   ConversorMoneda.convertir("USD", "BRL", importe);
                   break;
               case 4:
                   ConversorMoneda.convertir("BRL", "USD", importe);
                   break;
               case 5:
                   ConversorMoneda.convertir("USD", "COP", importe);
                   break;
               case 6:
                   ConversorMoneda.convertir("COP", "USD", importe);
                   break;
               case 7:
                   ConversorMoneda.convertir("USD", "PEN", importe);
                   break;
               case 8:
                   ConversorMoneda.convertir("PEN", "USD", importe);
                   break;
               default:
                   System.out.println("La opción seleccionada no es válida.");
           }
           //System.out.println(resultado);
       }
   }
}
