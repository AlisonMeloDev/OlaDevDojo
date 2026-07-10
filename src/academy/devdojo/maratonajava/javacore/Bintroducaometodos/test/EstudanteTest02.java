package academy.devdojo.maratonajava.javacore.Bintroducaometodos.test;

import academy.devdojo.maratonajava.javacore.Bintroducaometodos.dominio.Estudante;
import academy.devdojo.maratonajava.javacore.Bintroducaometodos.dominio.ImpressoraEstudante;

public class EstudanteTest02 {
    public static void main(String[] args) {
        Estudante estudante01 = new Estudante();
        Estudante estudante02 = new Estudante();
        estudante01.nome = "Mussashi";
        estudante01.idade = 19;
        estudante01.sexo = 'm';

        estudante02.nome = "Myamoto";
        estudante02.idade = 19;
        estudante02.sexo = 'm';

        estudante01.imprime();
        estudante02.imprime();
    }
}
