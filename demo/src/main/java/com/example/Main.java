package com.example;

public class Main {
    public static void main(String[] args) {
        
        ReferenciaPersonal ref = new ReferenciaPersonal("Laura Gómez", "Hermana", "3124567890");

        cliente cliente = new cliente("Carlos Pérez", "1023456789", "Calle 123", "3109876543", ref);

  
        System.out.println(cliente.resumenCliente());
        System.out.println(cliente.getReferencia().resumenReferencia());


        if (cliente.validarCedula()) {
            System.out.println("✅ Cédula válida");
        } else {
            System.out.println("❌ Cédula inválida");
        }
    }
}