import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Armstrong {
    public static void main(String args[]){

        System.out.println("Unesite broj: ");

        Scanner sc = new Scanner(System.in);
        int broj = sc.nextInt();



        List<Integer> listaArmstrong = new ArrayList<>();
        for (int i = 1; i<broj; i++){
            int suma = 0;
            int a = i;
            while (a>0){
                int b = a % 10;
                suma +=  Math.pow(b,3);

                a = a/10;
            }
            if (suma == i){
                listaArmstrong.add(i);

            }
        }


        System.out.println("Armstrongvi brojevi su " + listaArmstrong);

    }
}
