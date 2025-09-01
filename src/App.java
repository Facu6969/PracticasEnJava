import java.util.Scanner;

public class App {
    private static final Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        ejecutarMenu();
    }
    private static void ejecutarMenu() {
        while (true) {
            System.out.println("---Guia JAVA: Operadores y Expresiones---");
            System.out.println("1. Variables Basicas y operaciones(int, double, char)");
            System.out.println("2. Operaciones entre int y double");
            System.out.println("3. Incrementar, reducir, duplicar");
            System.out.println("4. Asignaciones entre A, B, C, D");
            System.out.println("5. Par o Impar");
            System.out.println("6. Negativo o Positivo");
            System.out.println("7. Valor ASCII del primer carácter");
            System.out.println("8. Propiedades");
            System.out.println("9. Nombre");
            System.out.println("10. Circunferencia");
            System.out.println("11. Velocidad");
            System.out.println("12. Hipotenusa");
            System.out.println("13. Volumen");
            System.out.println("14. Numero de 3 cifras");
            System.out.println("15. Numero de 5 cifras posiciones impares");
            System.out.println("16. Validacion de Hora");
            System.out.println("17. Salario");
            System.out.println("0. Salir");

            int opcion = leerEntero();
            switch (opcion) {
                case 1:
                    ejercicio1();
                    break;
                case 2:
                    ejercicio2();
                    break;
                case 3:
                    ejercicio3();
                    break;
                case 4:
                    ejercicio4();
                    break;
                case 5:
                    ejercicio5();
                    break;
                case 6:
                    ejercicio6();
                    break;
                case 7:
                    ejercicio7();
                    break;
                case 8:
                    ejercicio8();
                    break;
                case 9:
                    ejercicio9();
                    break;
                case 10:
                    ejercicio10();
                    break;
                case 11:
                    ejercicio11();
                    break;
                case 12:
                    ejercicio12();
                    break;
                case 13:
                    ejercicio13();
                    break;
                case 14:
                    ejercicio14();
                    break;
                case 15:
                    ejercicio15();
                    break;
                case 16:
                    ejercicio16();
                    break;
                case 17:
                    ejercicio17();
                    break;

                case 0:
                    System.out.println("Adios");
                    return;
                default:
                    System.out.println("Opcion incorrecta");
            }

        }
    }
    //utilidades

    private static int leerEntero() {
        while (true) {
            try {
                String entrada = sc.nextLine().trim();
                return Integer.parseInt(entrada);
            }catch (Exception e){
                System.out.println("Ingrese un entero valido: ");
            }
        }
    }
    private static double leerDouble() {
        while (true) {
            try {
                String entrada = sc.nextLine().trim();/*elimina espacios al principio y al
                final para evitar errores si el usuario pone espacios de más.*/
                return Double.parseDouble(entrada);
            }catch (Exception e){
                System.out.println("Ingrese un numero valido: ");
            }
        }
    }
    private static String leerTexto() {
        while (true) {
            String s = sc.nextLine().trim();
            if (!s.isEmpty()) return s;
            System.out.print("Ingrese un texto válido: ");
        }
    }

    private static char leerChar() {
        while (true) {
            String s = sc.nextLine().trim();
            if (!s.isEmpty()) return s.charAt(0);
            System.out.print("Ingrese al menos un carácter: ");
        }
    }

    // ejercicio 1
    private static void ejercicio1() {
        System.out.println("\n[1] Variables Basicas y operaciones");
        int numN = 5;
        double numA = 8.2;
        char numC = 'A';

        System.out.println("numN: " + numN);
        System.out.println("numA: " + numA);
        System.out.println("numC: " + numC + "'");
        System.out.println("numN + numA = " + (numN + numA));
        System.out.println("numA - numN = " + (numA - numN));
        System.out.println("Valor numerico de numC: " + (int) numC);
    }
    //ejercicio 2
    private static void ejercicio2() {
        System.out.println("\n[2] Operaciones entre int y double");
        int numX = 5,  numY = 8;
        double numM = 2.5, numN = 8.2;

        System.out.println("numX: " + numX + " numY: " + numY);
        System.out.println("numM: " + numM + " numN: " + numN);
        System.out.println("numX + numY = " + (numX + numY));
        System.out.println("numM + numN = " + (numM + numN));
        System.out.println("numM - numN = " + (numM - numN));
        System.out.println("numM * numN = " + (numM * numN));
        System.out.println("numM / numN = " + (numM / numN));
        System.out.println("numY / numX = " + (numY / (double) numX));
    }
    // ejercicio 3
    private static void ejercicio3() {
        System.out.println("\n[3] Incrementar, reducir y duplicar N");
        System.out.println("Ingrese N(entero)");
        int N = leerEntero();
        N += 77;
        System.out.println("Tras sumar 77: " + N);
        N = 3;
        System.out.println("Tras reducir a 3: " + N);
        N *= 2;
        System.out.println("Tras Duplicar : " + N);
    }

    //ejercicio 4
    private static void ejercicio4() {
        System.out.println("\n[4] Asignaciones entre A, B, C, D");
        int A = 1, B = 2, C = 3, D = 4;
        System.out.printf("Valores iniciales: A=%d, B=%d, C=%d, D=%d%n", A, B, C, D);
        int iniB = B;
        B =  C;
        C = A;
        A = D;
        D = iniB;
        System.out.printf("Valor Final: A=%d, B=%d, C=%d, D=%d%n", A, B, C, D);
    }
    //ejercicio 5
    private static void ejercicio5() {
        System.out.println("\n[5] Par o Impar");
        System.out.println("Ingrese un numero valido: ");
        int A = leerEntero();
        System.out.println("A = " + A + (A % 2 == 0 ? " Es par" : " Es impar"));

        /* opcion 2
         if (A % 2 == 0) {
         System.out.println("A = " + A + " es par");
         } else {
         System.out.println("A = " + A + " es impar");
         }
         */
    }
    //Ejercicio 6
    private static void ejercicio6() {
        System.out.println("\n[6] Negativo o Positivo");
        System.out.println("Ingrese un numero valido: ");
        int B = leerEntero();
        if (B < 0) {
            System.out.println("El numero ingresado es negativo ");
        } else if (B > 0) {
            System.out.println("El numero ingresado es positivo");
        }else  {
            System.out.println("El numero ingresado es 0");
        }
    }
    //Ejercicio 7
    private static void ejercicio7() {
        System.out.println("\n[7] Valor ASCII del primer carácter de un String");
        System.out.println("Ingrese un texto: ");
        char C = leerChar();
        System.out.println("El primer caracter del texto es '" + C + "' y en ASCII es = " + (int) C);
    }
    //Ejercicio 8
    private static void ejercicio8() {
        System.out.println("\n[8] Propiedades de C");
        System.out.println("Ingrese un numero valido: ");
        int C = leerEntero();
        System.out.println(C > 0 ? "C es positivo" : (C < 0 ? "C es negativo" : "C es 0"));
        System.out.println(C == 0 ? "Es 0" : (C % 2 == 0 ? "Es par" : "Es impar"));
        System.out.println(C % 5 == 0 ? "Es multiplo de 5" : "No Es multiplo de 5");
        System.out.println(C % 10 == 0 ? "Es multiplo de 10" : "No Es multiplo de 10");
        if (C > 100) {
            System.out.println("El numero es Mayor a 100");
        } else if (C < 100) {
            System.out.println("El numero es Menor a 100");
        } else  {
            System.out.println("El numero es 100");
        }
    }
    //Ejercicio 9
    private static void ejercicio9() {
        System.out.println("\n[9] Mostrar Saludo con Nombre");
        System.out.println("Ingrese un nombre: ");
        String nombre = leerTexto();
        System.out.println("Buenos Dias, " + nombre);
    }
    //Ejercicio 10
    private static void ejercicio10() {
        System.out.println("\n[10] Calculo de la Circunferencia: Longitus y area");
        System.out.println("Ingrese el Radio: ");
        double radio = leerDouble();
        double longitud = 2 * Math.PI * radio;
        double area = Math.PI * Math.pow(radio, 2);
        System.out.println(" El Area es: " + String.format("%.2f", area));
        System.out.println("El longitud es: " + String.format("%.2f", longitud));
    }
    //Ejercicio 11
    private static void ejercicio11() {
        System.out.println("\n[11] Velocidad");
        System.out.println("Ingrese Velocidad (km/h): ");
        double vkmh = leerDouble();
        double ms = vkmh * 1000 / 3600;
        System.out.println("la velocidad en m/s = " + String.format("%.2f", ms) + " m/s");
    }
    //Ejercicio 12
    private static void ejercicio12() {
        System.out.println("\n[12] Hipotenusa");
        System.out.println("Ingrese Cateto A: ");
        double a = leerDouble();
        System.out.println(" Ingrese Cateto B: ");
        double b = leerDouble();
        double hipotenusa = Math.hypot(a, b);
        System.out.println(" Hipotenusa: " + String.format("%.2f", hipotenusa));
    }
    //Ejercicio 13
    private static void ejercicio13() {
        System.out.println("\n[13] Volumen de una Esfera");
        System.out.println(" Ingrese el valor del Radio");
        double radio = leerDouble();
        double volumen = (4 / 3) * Math.PI * Math.pow(radio, 3);
        System.out.println(" Volumen: " + String.format("%.2f", volumen));
    }
    //Ejercicio 14
    private static void ejercicio14() {
        System.out.println("\n[14] Leer numero de 3 cifras y mostrar por separado");
        System.out.println("Ingrese Un numero de 3 Cifras: ");
        int n = leerEntero();
        int abs = Math.abs(n);
        if (abs < 100 || abs > 999) {
            System.out.println("No es un numero de 3 cifras.");
            return;
        }
        int centena = abs / 100;
        int decena = (abs / 10) % 10;
        int unidades = abs % 10;
        System.out.println("Centena: " + centena);
        System.out.println("Decena: " + decena);
        System.out.println("Unidades: " + unidades);
    }
    //Ejercicio 15
    private static void ejercicio15() {
        System.out.println("\n[15] Mostrar posiciones impares de un numero de 5 cifras");
        while (true) {
            System.out.println("Ingrese un numero de 5 Cifras: ");
            String numero = leerTexto();
            if (numero.length() == 5) {
                boolean elNumero = true;

                for (int i = 0; i < numero.length(); i++) {
                    char c = numero.charAt(i);
                    if (!Character.isDigit(c)) {
                        elNumero = false;
                        break;
                    }
                }

                if (elNumero) {
                    System.out.println("posicion 1: " + numero.charAt(0));
                    System.out.println("posicion 3: " + numero.charAt(2));
                    System.out.println("posicion 5: " + numero.charAt(4));
                    break;
                }
            }
            System.out.println("Entrada invalida: el numero debe ser de 5 Cifras, intentelo de vuelta");
        }
    }
    //Ejercicio 16
    private static void ejercicio16() {
        System.out.println("\n[16] Validar Hora (H, M, S)");
        System.out.println("Indique la Hora (0 a 23): ");
        int H = leerEntero();
        System.out.println("Indique los minutos (0 a 59): ");
        int M = leerEntero();
        System.out.println("Indique los Segundos (0 a 59): ");
        int S = leerEntero();
        boolean validar = (H >= 0 && H <= 23 && M >= 0 && M <= 59 && S >= 0 && S <= 59);
        System.out.println(validar ? "Hora valida" : "Hora invalida");
    }
    //Ejercicio 17
    private static void ejercicio17() {
        System.out.println("\n[17] Salario segun Edad");
        System.out.println("Ingrese su nombre: ");
        String nombre = leerTexto();
        System.out.println("Ingrese su edad: ");
        int edad = leerEntero();
        System.out.println("Ingrese su salario Basico: ");
        double salario = leerEntero();
        if (edad < 16) {
            System.out.println("No tiene Edad para trabajar");
            return;
        }
        double salarioFinal = salario;
        if(edad >= 19 && edad <= 50) {
            salarioFinal *= 1.05;
        }else if(edad >= 51 && edad <= 60) {
            salarioFinal *= 1.10;
        }else if(edad >60) {
            salarioFinal *= 1.15;
        }
        System.out.println("el salario final de " + nombre + " es de: $" + String.format("%.2f", salarioFinal));
    }
}
