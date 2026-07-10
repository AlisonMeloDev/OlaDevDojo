package academy.devdojo.maratonajava.intoducao;

public class Aula05EstruturasCondicionais03 {
    public static void main(String[] args) {
        //Doar se salario >5000
        double salario = 3000;
        String mensagemDoar = "Eu vou doar 500 pro DevDojo";
        String mesagemNaoDoar = "Ainda não tenho condição, mas vou ter!";
        //para uma condição ternária se usa essa sintaxe condição ? verdadeiro : falso
        String resultado = salario > 5000 ? mensagemDoar : mesagemNaoDoar;

        System.out.println(resultado);
    }
}
