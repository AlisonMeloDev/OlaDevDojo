package academy.devdojo.maratonajava.javacore.Bintroducaometodos.test;

import academy.devdojo.maratonajava.javacore.Bintroducaometodos.dominio.Estudante;
import academy.devdojo.maratonajava.javacore.Bintroducaometodos.dominio.ImpressoraEstudante;

public class EstudanteTest01 {
    public static void main(String[] args) {
        Estudante estudante01 = new Estudante();
        Estudante estudante02 = new Estudante();
        ImpressoraEstudante impressora = new ImpressoraEstudante();
        estudante01.nome = "Mussashi";
        estudante01.idade = 19;
        estudante01.sexo = 'm';

        estudante02.nome = "Myamoto";
        estudante02.idade = 19;
        estudante02.sexo = 'm';

        impressora.imprime(estudante01);
        impressora.imprime(estudante02);
    }
}
