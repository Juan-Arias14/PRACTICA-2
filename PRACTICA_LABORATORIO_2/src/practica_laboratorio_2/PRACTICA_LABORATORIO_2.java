
package practica_laboratorio_2;

import java.util.Scanner;

public class PRACTICA_LABORATORIO_2 {

    public static void main(String[] args) {
        Scanner entrada=new Scanner (System.in);
       EJERSICIO_1 Matriz= new EJERSICIO_1();
        int opc;
        int f1=0, c1=0, fa=0, ca=0, fb=0, cb=0, f=0, c=0;
        do{
            System.out.println("Calculadora Matricial");
            System.out.println("1. Suma de matrices ");
            System.out.println("2. Producto de matices ");
            System.out.println("3. Inversa de una matriz");
            System.out.println("4. Procuto de una matriz por un vector ");
            System.out.println("0. Salir ");
            opc= entrada.nextInt();
            switch (opc){
                case 1:
                     System.out.print("Filas: "); 
                     f1 = entrada.nextInt();
                     System.out.print("Columnas: "); 
                     c1 = entrada.nextInt();
                double[][] A = Matriz.leer(f1, c1);
                double[][] B = Matriz.leer(f1, c1);
                double[][] S = Matriz.sumar(A, B, f1, c1);
                System.out.println("Resultado de la suma:");
                Matriz.imprimir(S, f1, c1);
                break;
                case 2:
                System.out.print("Filas de A: "); 
                fa = entrada.nextInt();
                System.out.print("Columnas de A: ");
                ca = entrada.nextInt();
                System.out.print("Filas de B: "); 
                fb = entrada.nextInt();
                System.out.print("Columnas de B: ");
                cb = entrada.nextInt();

                if (ca != fb) {
                    System.out.println("No se pueden multiplicar (columnas de A ≠ filas de B).");
                    break;
                }

                double[][] M1 = Matriz.leer(fa, ca);
                double[][] M2 = Matriz.leer(fb, cb);
                double[][] P = Matriz.multiplicar(M1, M2, fa, ca, cb);
                System.out.println("Resultado del producto:");
                Matriz.imprimir(P, fa, cb);
                break;
                case 3:
                    System.out.print("Filas: "); 
                    f=entrada.nextInt();
                    System.out.print("Columnas: "); 
                    c=entrada.nextInt();
                    double[][] M=Matriz.leer(f,c);
                    double[][] Inv=Matriz.inversa(M,f,c);
                    if(Inv.length>0){
                        System.out.println("Matriz inversa:");
                        Matriz.imprimir(Inv,f,c);
                    }
                    break;
                
                case 4:
                         System.out.print("Filas de la matriz: "); 
                    f = entrada.nextInt();
                System.out.print("Columnas de la matriz: ");
                        c = entrada.nextInt();

                double[][] D = Matriz.leer(f, c);
                double[] v = new double[c];
                System.out.println("Ingrese el vector de tamano " + c + ":");
                for (int i = 0; i < c; i++) 
                v[i] = entrada.nextDouble();
                double[] r = Matriz.multiplicarVector(D, v, f, c);
                System.out.println("Resultado:");
                for (int i = 0; i < f; i++) System.out.print(r[i] + "\t");
                System.out.println();
                break;
                case 0:
            }
       }while (opc!=0);
    } 
}
