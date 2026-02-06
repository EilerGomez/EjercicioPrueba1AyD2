package org.example;

public class Main {

    static void imprimirArray(int []arr){ //funcion que sirve para imprimir arreglos
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
        }
        System.out.println();
    }

    static void LeftRotation(int[] arr, int d){//funcion principal de rotacion con parametros arreglo y cantidad de rotacion
        int[] arrP;//creacion de arreglo auxiliar
        arrP = arr;//asignacion de arreglo auxiliar
        imprimirArray(arrP); //imprimir el arreglo antes de la rotacion

        for (int i = 0; i < d; i++) { // ciclo de la rotacion
            int prim = arrP[0]; //guardo el valor del indice 0 del arreglo en una variable auxiliar
            for (int j = 0; j < arrP.length; j++) {//ciclo for que asigna el valor de n el de n+1
                if(j==arrP.length-1){//este if me ayuda a no tener errores de excepcion si ha llegado al ultimo indice
                    arrP[arrP.length-1]=prim;//asignamos al ultimo indice el valor del primero
                    break;
                }
                arrP[j]=arrP[j+1];//simplemente asignamos lo que tiene el arreglo en n el valor de n+1
            }
        }

        //COMPLEJIDAD O N CUADRADO POR LOS CICLOS REPETITIVOS
        imprimirArray(arrP);//imprimo el arreglo despues
    }
    public static void main(String[] args) {//funcion prinicpal main
        int[] arr= {1, 2, 3, 4, 5}; //arreglo inicial
        int iteracion = 2;//numero de rotaciones
        LeftRotation(arr,iteracion);//llamada de la funcion rotacion
    }
}
