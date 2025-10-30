public class App {
    public static void main(String[] args) throws Exception {
        int numero1 = 0;
        int numero2 = 0;
        boolean correcto = false;
        while (!correcto) {
            try {
                numero1 = Integer.parseInt(System.console().readLine("Introduzca un número: "));
                numero2 = Integer.parseInt(System.console().readLine("Introduzca otro número: "));
                correcto = true;
            } catch (NumberFormatException ex) {
                System.out.println("Por favor introduze un número.");
            } catch (Exception e) {
                System.out.println("Ha ocurrido un error inesperado.");
            }
        }
        int volteado1 = 0;
        int volteado2 = 0;
        int aux1 = Math.abs(numero1 * 10 + 1);
        int aux2 = Math.abs(numero2 * 10 + 1);
        while (aux1 != 0) {
            volteado1 = (volteado1 * 10) + (aux1 % 10);
            aux1 /= 10;
        }
        while (aux2 != 0) {
            volteado2 = (volteado2 * 10) + (aux2 % 10);
            aux2 /= 10;
        }
        aux1 = volteado1;
        aux2 = volteado2;
        int pares = 0;
        int impares = 0;
        while (aux1 != 0 || aux2 != 0) {
            if (aux1 <= 1) {
                aux1 = 0;
            }
            if (aux1 != 0) {
                int digito1 = aux1 % 10;
                if (digito1 % 2 == 0) {
                    aux1 /= 10;
                    pares = (pares * 10) + digito1;
                } else {
                    aux1 /= 10;
                    impares = (impares * 10) + digito1;
                }
            }
            if (aux2 <= 1) {
                aux2 = 0;
            }
            if (aux2 != 0) {
                int digito2 = aux2 % 10;
                if (digito2 % 2 == 0) {
                    aux2 /= 10;
                    pares = (pares * 10) + digito2;
                } else {
                    aux2 /= 10;
                    impares = (impares * 10) + digito2;
                }
            }
        }
        System.out.println();
        System.out.println("El número formado por los dígitos pares es " + pares);
        System.out.println("El número formado por los dígitos impares es: " + impares);
    }
}
