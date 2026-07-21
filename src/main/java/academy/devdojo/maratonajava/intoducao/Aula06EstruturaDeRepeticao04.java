package academy.devdojo.maratonajava.intoducao;

public class Aula06EstruturaDeRepeticao04 {
    // Dado o valor se um carro, descubra quantas vezes ele pode ser parcelado
    // Condição valorParcela>= 1000
    public static void main(String[] args) {
        double  valorTotal = 65000;
       // int valorParcela = 1000;
        for (int parcela = 1; parcela <=valorTotal ; parcela++) {
            double valorParcela = valorTotal /  parcela;
            if(valorParcela < 1000){
                break;
            }
            System.out.println("parcela " + parcela + " R$ " + valorParcela);
        }
    }
}
