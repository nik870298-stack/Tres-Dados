import java.util.Random;

public class Main {
    public static void main(String[] args) {
        int i = 0;
        int D1, D2,D3, sumaD1 = 0, sumaD2 = 0, sumaD3 = 0;
        for ( i = 0; i <= 5; i++) {
            Random Aleatorio = new Random();
            D1 = Aleatorio.nextInt((6-1)+1)+1;
            D2 = Aleatorio.nextInt((6-1)+1)+1;
            D3 = Aleatorio.nextInt((6-1)+1)+1;
            sumaD1 += D1;
            sumaD2 += D2;
            sumaD3 += D3;

        }
        if (sumaD1>sumaD2 && sumaD2>sumaD3){
            System.out.println("El dado uno es el mayor numero con:" +sumaD1);
            System.out.println("El dado dos es el numero neutral con:" +sumaD2);
            System.out.println("El dado tres es el menor numero con:" +sumaD3);
        } else if (sumaD2>sumaD1 && sumaD1>sumaD3) {
            System.out.println("El dado dos es el mayor numero con:" +sumaD2);
            System.out.println("El dado uno es el numero neutral con:" +sumaD1);
            System.out.println("El dado tres es el menor numero con:" +sumaD3);
        } else if (sumaD3>sumaD1 && sumaD1>sumaD2) {
            System.out.println("El dado tres es el mayor numero con:" +sumaD3);
            System.out.println("El dado uno es el numero neutral con:" +sumaD1);
            System.out.println("El dado dos es el menor numero con:" +sumaD2);
        } else if (sumaD1>sumaD3 && sumaD3>sumaD2) {
            System.out.println("El dado uno es el mayor numero con" +sumaD1);
            System.out.println("El dado tres es el numero neutral con:" +sumaD3);
            System.out.println("El dado dos es el menor numero con:" +sumaD2);
        } else if (sumaD2>sumaD3 && sumaD3>sumaD1) {
            System.out.println("El dado dos es el mayor numero con:" +sumaD2);
            System.out.println("El dado tres es el numero neutral con:" +sumaD3);
            System.out.println("El dado uno es el menor numero con:" +sumaD1);
        } else if (sumaD3>sumaD2 && sumaD2>sumaD1){
            System.out.println("El dado tres es el mayor numero con:" +sumaD3);
            System.out.println("El dado dos es el numero neutral con:" +sumaD2);
            System.out.println("El dado uno es el menor numero con:" +sumaD1);
        } else if (sumaD1>=sumaD2 && sumaD2>= sumaD3){
            System.out.println("Hubo un empate entre los tres dados");
        } else if (sumaD1>=sumaD2){
            System.out.println("Hubo un empate entre el dado uno y dos, el tercer dado saco:" +sumaD3);
        } else if (sumaD2>=sumaD3){
            System.out.println("Hubo un empate entre el dado dos y tres, el primer dado saco:" +sumaD1);
        } else if (sumaD3>=sumaD1){
            System.out.println("Hubo un empate entre el dado tres y uno, el segundo dado saco:" +sumaD2);
        }

    }
}