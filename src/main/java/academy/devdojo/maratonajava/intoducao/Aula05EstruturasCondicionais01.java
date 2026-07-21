package academy.devdojo.maratonajava.intoducao;

public class Aula05EstruturasCondicionais01 {
    public static void main(String[] args) {
        int idade = 15;
        boolean isAtirizadpComprarBebida = idade >= 18;

        if(isAtirizadpComprarBebida){
            System.out.println("Autorizado a comprar bebida alcolica");

            if(!isAtirizadpComprarBebida){
                System.out.println("Não atourizado a comprar bebida alcolica");
            }
        }

    }
}
