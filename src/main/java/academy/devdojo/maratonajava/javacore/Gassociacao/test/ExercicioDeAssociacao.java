package academy.devdojo.maratonajava.javacore.Gassociacao.test;

import academy.devdojo.maratonajava.javacore.Gassociacao.dominio.*;

public class ExercicioDeAssociacao {
    public static void main(String[] args) {
        Local local = new Local("Konoha");

        Aluno aluno1 = new Aluno ("Miguel",19);
       Aluno aluno2 = new Aluno ("Natan",19);
       Aluno aluno3 = new Aluno ("Alison",19);

        Professor1 professor1 = new Professor1("Jiraya","Jutsu de invocação");

        Aluno[]  alunosParaSeminarios = {aluno1,aluno2,aluno3};

        Seminario seminario1 = new Seminario("Anime",alunosParaSeminarios, local);

        Seminario[] seminariosDisponiveis = {seminario1};

        professor1.setSeminarios(seminariosDisponiveis);

        professor1.imprime();

    }
}
