package org.ejercicios;
import org.ejercicios.Pedido;


public class Main {
    public static void main(String[] args) {
        Pedido nuevoPedido= new Pedido(1);

        nuevoPedido.verEstado();

        nuevoPedido.avanzarEstado();
        nuevoPedido.verEstado();

        nuevoPedido.avanzarEstado();
        nuevoPedido.verEstado();

        nuevoPedido.avanzarEstado();
        nuevoPedido.verEstado();

        nuevoPedido.cancelar();




    }
}