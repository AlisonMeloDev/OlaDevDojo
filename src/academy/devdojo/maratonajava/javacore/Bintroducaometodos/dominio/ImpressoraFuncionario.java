package academy.devdojo.maratonajava.javacore.Bintroducaometodos.dominio;

public class ImpressoraFuncionario {
    public void imprime (Funcionario funcionario){
        System.out.println("-------------------------");
        System.out.println(funcionario.nome);
        System.out.println(funcionario.idade);
        for(double salario: funcionario.salarios){
            System.out.println(salario + " ");
        }
    }
}
