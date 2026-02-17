import java.util.Scanner;

class objFastFood {

    String tipoComida;
    String tamano;
    String descripcion;
    double precio;
    String estadoPedido;

    public objFastFood(String tipoComida, String tamano, String descripcion, double precio, String estadoPedido) {
        this.tipoComida = tipoComida;
        this.tamano = tamano;
        this.descripcion = descripcion;
        this.precio = precio;
        this.estadoPedido = estadoPedido;
    }

    public void mostrarPedido() {
        System.out.println("Tipo de comida: " + tipoComida);
        System.out.println("Tamaño: " + tamano);
        System.out.println("Descripción: " + descripcion);
        System.out.println("Precio: $" + precio);
        System.out.println("Estado del pedido: " + estadoPedido);
        System.out.println("-----------------------------------");
    }
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        objFastFood[][] pedidos = new objFastFood[4][4];

        String[] opcionesComida = {"Perro", "Hamburguesa", "Salchipapa", "Perra"};
        String[] opcionesTamano = {"Grande", "Mediano", "Pequeño"};

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {

                System.out.println("\nPedido [" + i + "][" + j + "]");

                System.out.println("Seleccione Tipo de comida:");
                for (int k = 0; k < opcionesComida.length; k++) {
                    System.out.println((k + 1) + ". " + opcionesComida[k]);
                }
                int opcionComida = sc.nextInt();
                sc.nextLine();

                System.out.println("Seleccione Tamaño:");
                for (int k = 0; k < opcionesTamano.length; k++) {
                    System.out.println((k + 1) + ". " + opcionesTamano[k]);
                }
                int opcionTamano = sc.nextInt();
                sc.nextLine();

                System.out.println("Ingrese descripción:");
                String descripcion = sc.nextLine();
                System.out.println("Ingrese precio:");
                double precio = sc.nextDouble();
                sc.nextLine();
                System.out.println("Ingrese estado del pedido:");
                String estado = sc.nextLine();
                pedidos[i][j] = new objFastFood(
                        opcionesComida[opcionComida - 1],
                        opcionesTamano[opcionTamano - 1],
                        descripcion,
                        precio,
                        estado
                );
            }
        }
        System.out.println("\n=== LISTA COMPLETA DE PEDIDOS ===");

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                pedidos[i][j].mostrarPedido();
            }
        }
        sc.close();
    }
}