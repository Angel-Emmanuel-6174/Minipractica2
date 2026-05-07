import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        float ISR = .1F;


        System.out.println("ESCRIBA SU NOMBRE: ");
        String nombre = sc.nextLine();
        System.out.println("ESCRIBA SUS HORAS TRABAJADAS: ");
        float hrs = sc.nextInt();
        System.out.println("PAGO POR HORA: ");
        float pagoHora = sc.nextInt();

        float salBruto = hrs*pagoHora;
        float isr = ISR*salBruto;
        float salNeto = salBruto-isr;
        System.out.println("SALARIO BRUTO$: "+salBruto);
        System.out.println("ISR (10%): "+isr);
        System.out.println("SALARIO NETO: "+salNeto);
        if(salNeto>1200){
            System.out.println("EMPLEADO CON INGRESOS ALTOS");
        }


    }
}