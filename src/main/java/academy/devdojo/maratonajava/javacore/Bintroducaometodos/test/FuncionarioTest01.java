package academy.devdojo.maratonajava.javacore.Bintroducaometodos.test;

import academy.devdojo.maratonajava.javacore.Bintroducaometodos.dominio.Funcionario;
import academy.devdojo.maratonajava.javacore.Bintroducaometodos.dominio.ImpressoraFuncionario;

public class FuncionarioTest01 {
    public static void main(String[] args) {
        Funcionario funcionario = new Funcionario();
        ImpressoraFuncionario imprime = new ImpressoraFuncionario();

        funcionario.setNome("Roberto");
        funcionario.setIdade(32);
        funcionario.setSalarios(new double[]{2100, 2452.50, 1900});

        imprime.imprime(funcionario);
        funcionario.mediaSal();

    }
}
