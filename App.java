import java.util.Arrays;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        BubbleSort bs = new BubbleSort();

        int n = 1;
        int[] arr= new int[n];
        int[] arrOriginal = new int[n];

        boolean bandera = true;

        do{
        System.out.println("==================\nMENU\n==============\n1.- Ingresar número\n2.- Imprimir arreglo original\n3.- Implementar Bubble Sort\n4.- Encontrar diferencia\n5.- Imprimir arreglo y otras más ");
        System.out.print("Ingresa la opción: ");
        int opc = sc.nextInt();

        switch (opc) {
            case 1:
            System.out.print("Ingresa el tamaño de la lista: ");
            n = sc.nextInt();
            arr= new int[n];
            for (int i = 0; i < n; i++) {
            System.out.print("Ingresa un número: ");
            int a = sc.nextInt();
            arr[i] = a;
            arrOriginal = Arrays.copyOf(arr, arr.length);
        }   
        break;
        
        case 2:
            System.out.println("\nLa lista principal es: "+Arrays.toString(arr));
            break;

        case 3:
            bs.sort(arrOriginal);
            System.out.println("\nLista arreglada es: "+Arrays.toString(arrOriginal));
            break;

        case 4:
            int prim = arr[0];
            int ult = arr[arr.length - 1];
            System.out.println("El primero es: "+prim);
            System.out.println("El último valor es: "+ult);
            System.out.println("La diferencia de los valores es de: "+(ult-prim));
            break;
        case 5:
            System.out.println("Arreglo original: " + Arrays.toString(arr));
            bs.sort(arrOriginal);
            System.out.println("Arreglo arreglado: " + Arrays.toString(arrOriginal));

            prim = arr[0];
            ult = arr[arr.length - 1];
            System.out.println("El primero es: "+prim);
            System.out.println("El último valor es: "+ult);
            System.out.println("La diferencia de los valores es de: "+(ult-prim));
            break;
        case 6:
                bandera = false;
                System.out.println("Saliendo...");
            break;
        }
  }while(bandera);
}
}