package academy.devdojo.maratonajava.intoducao;

public class Aula06EstruturaDeRepeticao02 {
    public static void main(String[] args) {
      // imprima todos os numeros de 0 à 1000000
        for( int i = 0;i<=1000000;i+=10){
            if (i % 2 == 0) {
                System.out.println(i);
            }
        }
    }
}
