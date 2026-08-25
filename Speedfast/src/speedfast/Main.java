package speedfast;

public class Main {

    public static void main(String[] args) {

        PedidoComida comida = new PedidoComida(101, "Av. Providencia 123", 4);

        PedidoEncomienda encomienda = new PedidoEncomienda(102, "Av. Las Condes 456", 8);

        PedidoExpress express = new PedidoExpress(103, "Av. Matta 789", 6);

        System.out.println("===== PEDIDO COMIDA =====");
        comida.mostrarResumen();
        System.out.println("Tiempo estimado: " + comida.calcularTiempoEntrega() + " minutos");

        System.out.println();

        System.out.println("===== PEDIDO ENCOMIENDA =====");
        encomienda.mostrarResumen();
        System.out.println("Tiempo estimado: " + encomienda.calcularTiempoEntrega() + " minutos");

        System.out.println();

        System.out.println("===== PEDIDO EXPRESS =====");
        express.mostrarResumen();
        System.out.println("Tiempo estimado: " + express.calcularTiempoEntrega() + " minutos");
    }
}