import java.util.Scanner;

public class APE10 {
    public static void main(String[] args) {
        Scanner valor = new Scanner(System.in);
        int clientes = 0, producto = 0, cant = 0, opcion = 0;
        float valPag = 0.0f, valtot = 0.0f, pagcliente = 0.0f;
        String nombre = "";

        System.out.println("Ingrese la cantidad de clientes: ");
        clientes = valor.nextInt();

        for(int i = 1; i <= clientes; i++){
            pagcliente = 0.0f;
            System.out.println("======================================================================================");
            System.out.println("                            Bienvenido cliente " + i);
            System.out.println("======================================================================================");
            System.out.println("Ingrese su nombre: ");
            nombre = valor.next();
            
            while(true){
                System.out.println("Ingrese por favor el producto que desea comprar: \n1.Cafe: $1.5 \n2.Sandwich: $2.5 \n3.Jugo natural: $2.0");
                producto = valor.nextInt();
                 if(producto >= 1  && producto <= 3){
                    System.out.println("Ingrese las unidades que desea comprar: ");
                    cant = valor.nextInt();
                    if(producto == 1){
                        valPag = 1.5f * cant;
                    }else if(producto == 2){
                        valPag = 2.5f * cant;
                    }else if(producto == 3){
                        valPag = 2.0f * cant;
                    }
                    pagcliente += valPag;
                    valtot += valPag;
                    System.out.println("Estimado "+ nombre + " el valor a pagar por su compra es: " + pagcliente);
                    System.out.println("Desea ingresar otra compra: \n1. Si \n2. No");
                    opcion = valor.nextInt();
                    if(opcion == 2){
                        break;
                    }

                }else{
                    System.out.println("Error: Ingrese un valor entre 1 y 3: ");
                }
            }
            System.out.println("La ganancia de todas las ventas es: $" + valtot);
        }
    }
}
