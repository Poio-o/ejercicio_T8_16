public interface Mates {

    public static boolean esCapicua(int num) {
        int volteado = voltea(num);
        boolean esCapicua = num == volteado;
        return esCapicua;
    }

    public static int voltea(int num) {
        int volteado = 0;
        while (num != 0) {
            int digito = num % 10;
            volteado = volteado * 10 + digito;
            num /= 10;
        }
        return volteado;
    }

    public static int digitos(int num) {
        int contador = 0;
        do {
            contador++;
            num /= 10;
        } while (num != 0);
        return contador;
    }

    public static boolean esPrimo(int num) {
        boolean esPrimo = true;
        if (num == 0 || num == 1) {
            esPrimo = false;
        } else {
            for (int i = 2; i <= Math.sqrt(num); i++) {
                if (num % i == 0) {
                    esPrimo = false;
                    break;
                }
            }
        }
        return esPrimo;
    }

    public static int siguientePrimo(int num) {
        int siguientePrimo = num + 1;
        while (true) {
            if (esPrimo(siguientePrimo)) {
                break;
            } else {
                siguientePrimo++;
            }
        }
        return siguientePrimo;
    }

    public static double potencia(int base, int potencia) {
        double total = 1;
        for (int i = 0; i < Math.abs(potencia); i++) {
            if (potencia > 0) {
                total *= base;
            } else {
                total /= base;
            }

        }
        return total;
    }

    public static int digitoN(int num, int posicion) {
        int digitoN = 0;
        int inverso = voltea(num);
        for (int i = 0; i <= posicion; i++) {
            int digito = inverso % 10;
            digitoN = digito;
            inverso /= 10;
        }
        return digitoN;
    }

    public static int posicionDeDigito(int num, int encontrar) {
        boolean encontrado = false;
        int posicion = 0;
        num = voltea(num);
        while (num != 0 && encontrado == false) {
            int digito = num % 10;
            if (digito == encontrar) {
                encontrado = true;
            } else {
                posicion++;
            }
            num /= 10;
        }
        if (encontrado == false) {
            posicion = -1;
        }
        return posicion;
    }

    public static int quitaPorDetras(int num, int quitar) {
        int resultado = num / (int) potencia(10, quitar);
        return resultado;
    }

    public static int quitaPorDelante(int num, int quitar) {
        int resultado = num % (int) potencia(10, digitos(num) - quitar);
        return resultado;
    }

    public static int pegaPorDetras(int num, int pegar) {
        int resultado = num * (int) potencia(10, digitos(pegar)) + pegar;
        return resultado;
    }

    public static int pegaPorDelante(int num, int pegar) {
        int resultado = pegar * (int) potencia(10, digitos(num)) + num;
        return resultado;
    }

    public static int trozoDeNumero(int num, int inicio, int fin) {
        int resultado = quitaPorDetras(num, digitos(num) - fin - 1);
        resultado = quitaPorDelante(resultado, inicio);
        return resultado;
    }

    public static int juntaNumeros(int num1, int num2) {
        int resultado = pegaPorDetras(num1, num2);
        return resultado;
    }
}
