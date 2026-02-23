package org.ejercicios;

public class Pedido {
    int numeroPedido;
    EstadoPedido Estado= EstadoPedido.PENDIENTE;

    public Pedido(int numeroPedido){
       this.numeroPedido=numeroPedido;
    }

    public void avanzarEstado(){
        switch (Estado) {
            case PENDIENTE:
                Estado = EstadoPedido.PAGADO;
                break;
            case PAGADO:
                Estado = EstadoPedido.ENVIADO;
                break;
            case ENVIADO:
                Estado = EstadoPedido.ENTREGADO;
                break;
            case CANCELADO:
                System.out.println("El pedido fue cancelado");

        }

    }
    public void cancelar(){
        if ((Estado != EstadoPedido.CANCELADO)&&(Estado!=EstadoPedido.ENTREGADO)){
            Estado=EstadoPedido.CANCELADO;
            System.out.println("El pedido ha sido cancelado");
        }
        else {
            System.out.println("El pedido no puede ser cacelado porque su estado es: "+Estado);
        }
    }
    public  void verEstado(){
        System.out.println(" El estado del pedido es: "+Estado);
    }


}

