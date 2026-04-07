import java.util.Scanner;
public class holamudo {
    public static void main (String[] args) {
        System.out.println("hola mundo");

        int numero= 256;
        byte numPequeño = (byte) numero;
        System.out.println(numPequeño);

      int a,b,c;
      a =1;
      b =2;
      c = a + b;
        System.out.println(c);


      int contador = 0;
      while (contador <= 5){
          System.out.println(contador);
          contador++;}

        Scanner teclado = new Scanner(System.in);
        int opcion = 0;
        while (opcion !=3){
            System.out.println("elige una opcion:");
        System.out.println("1. saudar");
        System.out.println("2. despedir");
        System.out.println("sair");
        String op = teclado.nextLine();
        opcion = Integer.parseInt(op);
        switch (opcion){
            case 1:
                System.out.println("hola");
                opcion = 3;
                break;
            case 2:
                System.out.println("adios");
                opcion = 3;
                break;
            case 3:
                System.out.println("saliendo");
                opcion = 3;
                break;

        }

        }

        for (int i =5; i<28;i+=3){
            System.out.println("indice"+i);
        }

    }
}

