import java.util.Scanner;

class PagoEnfermera {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el sueldo base: ");
        double sueldoBase = sc.nextDouble();

        System.out.print("Ingrese el turno (D para diurno, N para nocturno): ");
        char turno = sc.next().toUpperCase().charAt(0);

        double bonificacion;

        if (turno == 'D') {
            bonificacion = sueldoBase * 0.10;
        } else {
            bonificacion = sueldoBase * 0.20;
        }

        double total = sueldoBase + bonificacion;

        System.out.println("El total a pagar es: " + total);
    }
}
