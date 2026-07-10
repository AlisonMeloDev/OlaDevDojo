package academy.devdojo.maratonajava.intoducao;

public class Aula06EstruturaDeRepeticao05 {
    public static void main(String[] args) {
        double valorTotal = 65000;
        for (int parcela =(int)valorTotal; parcela >= 1; parcela--) {
            double valorParcela = valorTotal /  parcela;
            if(valorParcela <1000){
                continue;
            }
            System.out.println("parcela " + parcela + " R$ " + valorParcela);
        }
    }
}