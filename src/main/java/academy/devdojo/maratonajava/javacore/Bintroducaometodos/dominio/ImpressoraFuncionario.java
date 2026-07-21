package academy.devdojo.maratonajava.javacore.Bintroducaometodos.dominio;

public class ImpressoraFuncionario {
    public void imprime (Funcionario funcionario){
        System.out.println("-------------------------");
        System.out.println(funcionario.getNome());
        System.out.println(funcionario.getIdade());
        for(double salario: funcionario.getSalarios()){
            System.out.println(salario + " ");
        }
    }
}
