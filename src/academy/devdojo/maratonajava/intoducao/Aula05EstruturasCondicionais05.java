package academy.devdojo.maratonajava.intoducao;

public class Aula05EstruturasCondicionais05 {
    public static void main(String[] args) {
        //imprima o dia da semana, considerando um somo domingo
        byte dia = 5;
        switch (dia) {
            case 1:
                System.out.println("domingo");
                break;
            case 2:
                System.out.println("Segunda");
                break;
            case 3:
                System.out.println("Terça");
                break;
            case 4:
                System.out.println("Quarta");
                break;
            case 5:
                System.out.println("Quinta");
                break;
            case 6:
                System.out.println("Sexta");
                break;
            case 7:
                System.out.println("Sabado");
                break;
            default:
                System.out.println("Opçaão inválida");
        }

        char sexo = 'm';
        switch (sexo){
            case 'm':
                System.out.println("Homen");
            case 'f':
                System.out.println("Mulher");
                break;
            default:
                System.out.println("Invalido");
        }
    }
}
