package academy.devdojo.maratonajava.intoducao;

public class Aula07Arrays03 {
    public static void main(String[] args) {
        String [] nomes = new String[3];
        nomes[0] = "Okarun";
        nomes[1] = "Zoro";
        nomes[2] = "Musashi";
        //nomes.length serve para pegar o tamanho do array
        for (int i = 0; i < nomes.length; i++) {
            System.out.println(nomes[i]);
        }

    }
}
