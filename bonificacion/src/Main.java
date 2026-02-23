import java.util.Scanner;

class BonificacionTrabajador {

    static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese número de hijos: ");
        int numHijos = sc.nextInt();

        System.out.print("Ingrese años de servicio: ");
        int anosServi = sc.nextInt();

        int monto = 300 * numHijos;

        if (anosServi > 5) {
            monto += 800;
        } else {
            monto += 500;
        }

        System.out.println("El monto total a pagar es: " + monto + " Cop");
    }
}
