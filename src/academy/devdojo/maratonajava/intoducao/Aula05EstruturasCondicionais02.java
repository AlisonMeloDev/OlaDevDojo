package academy.devdojo.maratonajava.intoducao;

public class Aula05EstruturasCondicionais02 {
    public static void main(String[] args) {
        // idade < 15 categoria infantil
        //idade >=15 && <18 categoria juvenil
        //idade >18 categoria adulto
        int idade = 9;
        String categoria;
        if (idade < 15) {
            categoria = "Categoria Infantil";
        } else if (idade >= 15 && idade < 8) {
            categoria = "Caregoria Juvenil";
        } else {
            categoria = "Categoria A dulto";
        }
        System.out.println(categoria);
    }
}
