import com.sun.source.tree.BreakTree;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

//Ejercicio1
        /*int[][] numeros = new int[2][2];
        System.out.println("pon numeors para rellenar la matriz");

        for (int i = 0; i < numeros.length; i++) {
            for (int j = 0; j < numeros[0].length; j++) {
                numeros[i][j] = sc.nextInt();

            }
        }
        for (int i = 0; i < numeros.length; i++) {
            for (int j = 0; j < numeros.length; j++) {
                System.out.print(numeros[i][j] + " ");
            }
            System.out.println();


        int[][] sumaMatrix ={
                {1,2,6,5},
                {3,5,4,3},
                {7,4,3,2}
        };

        System.out.println(sumMatrix(sumaMatrix));


        int[][] sumaColumna = {
                {1, 2, 6, 5},
                {3, 5, 4, 3},
                {7, 4, 3, 2}
        };
        System.out.println(Arrays.toString(sumRow(sumaColumna)));


        int[][] sumaFila = {
                {1, 2, 6, 5},
                {3, 5, 4, 3},
                {7, 4, 3, 2}
        };
        System.out.println(Arrays.toString(sumFila(sumaFila)));


        int[][] filasCambio = {
                {1, 2, 6, 5},
                {3, 5, 4, 3},
                {7, 4, 3, 2}
        };
        System.out.println(CambioFila(filasCambio));



        int[][] numeroMayor = {
                {1, 2, 6, 5},
                {3, 5, 4, 3},
                {7, 4, 3, 2}
        };
        System.out.println(Arrays.toString(numeroMayor(numeroMayor)));


        int[][] numDiagonal = {
                {1, 2, 6},
                {3, 5, 4},
                {7, 4, 3}
        };
        System.out.println(Arrays.toString(diagonal(numDiagonal)));


        int[][] maTranspuesta = {
                {1, 2, 6},
                {3, 5, 4},
                {7, 4, 3}
        };
        int[][]matriz = arrayTranspuesta(maTranspuesta);
        for (int i = 0; i < maTranspuesta.length; i++) {
            for (int j = 0; j < maTranspuesta.length; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }


        int[]multiplicador={2,3,2,7,6,5};
        System.out.println(Arrays.toString(multiplicadoArray(multiplicador)));



        System.out.println(" pon par/impar ");
        String generar = sc.nextLine();
        System.out.println(Arrays.toString(generateArray(generar)));



        int[]arrayInverso={2,3,2,7,6,5};
        System.out.println(Arrays.toString(arrayInverso(arrayInverso)));


        System.out.println("pone numero ");
        int entero = sc.nextInt();
        System.out.println(Arrays.toString(arrayRamdon(entero)));


        int[] arrayorden = {2,8,3,4,7,357,6,432,5,757,434};
        System.out.println(Arrays.toString(ordenarArray(arrayorden)));

         */

        long bytes = 7843278444544343456L;
        System.out.println(conversion(bytes));
    }

    //Ejercicio2
    public static int sumMatrix(int[][] matrix) {
        int suma = 0;
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                suma = suma + matrix[i][j];
            }
        }

        return suma;
    }

    //EJERCICIO3
    public static int[] sumRow(int[][] matrix) {
        int sumador = 0;
        int[] sumaColum = new int[matrix.length];

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                sumaColum[i] = sumaColum[i] + matrix[i][j];
            }

        }

        return sumaColum;
    }

    public static int[] sumFila(int[][] matrix) {
        int[] sumaColum = new int[matrix[0].length];

        for (int i = 0; i < matrix[0].length; i++) {
            for (int j = 0; j < matrix.length; j++) {
                sumaColum[i] = sumaColum[i] + matrix[j][i];
            }

        }

        return sumaColum;
    }

    public static int[][] CambioFila(int[][] matrix) {


        for (int j = 0; j < matrix[0].length; j++) {
            int temp = matrix[0][j];
            matrix[0][j] = matrix[matrix.length - 1][j];
            matrix[matrix.length - 1][j] = temp;
        }
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix.length; j++) {
                if (matrix[i][j] % 2 == 0) {
                    matrix[i][j] = matrix[i][j] + 1;

                }
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }

        return matrix;
    }

    public static int[] numeroMayor(int[][] matrix) {

        int max = 0;
        int min = matrix[0][0];


        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                if (matrix[i][j] > max) {
                    max = matrix[i][j];
                }
                if (matrix[i][j] < min) {
                    min = matrix[i][j];
                }
            }

        }
        int[] mayorMenor = {max, min};
        mayorMenor[0] = max;
        mayorMenor[1] = min;

        return mayorMenor;
    }

    public static int[] diagonal(int[][] matrix) {


        int tamaño = 0;

        for (int i = matrix.length - 1; i >= 1; i--) {
            tamaño = tamaño + i;
        }

        int[] numerosEncima = new int[tamaño];
        int x = 0;
        for (int i = 0; i < matrix.length; i++) {
            for (int j = matrix[0].length - 1; j > i; j--) {
                numerosEncima[x] = matrix[i][j];
                x++;
            }
        }
        return numerosEncima;
    }

    public static int[][] arrayTranspuesta(int[][] matrix) {

        int filas = matrix.length;
        int columnas = matrix[0].length;

        int[][] transpuesta = new int[columnas][filas];

        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                transpuesta[j][i] = matrix[i][j];
            }

        }


        return transpuesta;
    }

    /*==========================================================*/
    public static int[] multiplicadoArray(int[] Array) {

        int[] nuevaArray = new int[Array.length];
        for (int i = 0; i < Array.length; i++) {
            nuevaArray[i] = 2 * Array[i];
        }


        return nuevaArray;
    }

    public static int[] generateArray(String array) {
        int[] nuevaArray = new int[20];

        if (array.equals("par")) {
            for (int i = 1; i < nuevaArray.length; i++) {
                nuevaArray[i - 1] = i * 2;
            }
        } else if (array.equals("impar")) {
            for (int i = 0; i < nuevaArray.length; i++) {
                nuevaArray[i] = (i * 2) + 1;
            }
        }
        return nuevaArray;
    }

    public static int[] arrayInverso(int[] array) {

        for (int i = 0; i < array.length / 2; i++) {
            int temp = array[i];
            array[i] = array[array.length - 1 - i];
            array[array.length - 1 - i] = temp;

        }

        return array;
    }

    public static int[] arrayRamdon(int num) {
        Random sc = new Random();
        int[] array = new int[num];
        for (int i = 0; i < array.length; i++) {
            array[i] = sc.nextInt(100);
        }


        return array;
    }

    public static int[] ordenarArray(int[] num) {


        for (int i = 0; i < num.length - 1; i++) {
            for (int j = 0; j < num.length - 1 - i; j++) {

                if (num[j] > num[j + 1]) {
                    int temp = num[j];
                    num[j] = num[j + 1];
                    num[j + 1] = temp;
                }
            }
        }
        return num;
    }

    public static String conversion(long bytes) {

        long kilo = 1024;
        long mega = kilo * 1024;
        long giga = mega * 1024;
        long tera = giga * 1024;

        long tb = bytes / tera;
        bytes %= tera;

        long gb = bytes / giga;
        bytes %= giga;

        long mb = bytes / mega;
        bytes %= mega;

        long kb = bytes / kilo;
        bytes %= kilo;

        return tb + " TB, " + gb + " GB, " + mb + " MB, " + kb + " KB y " + bytes + " bytes";

    }
}