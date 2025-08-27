public class Condiciones {
    public static void main(String[] args) {
        //Determinar si el numero es par o impar

        int num = 7;

        if (num % 2 == 0){ ;
        System.out.println("El numero es Par");
        }else {
            System.out.println("El numero es Impar");
        }

        //operador alternario
        String resultado = num % 2 == 0 ? "El numero es Par" : "El numero es Impar";
        System.out.println(resultado)    ;


    }
}
