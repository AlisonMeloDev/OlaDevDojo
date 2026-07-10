package academy.devdojo.maratonajava.javacore.Bintroducaometodos.dominio;

public class Funcionario {
    public String nome;
    public int idade;
    public double[] salarios;

  public void mediaSal(){
      double media = 0;
      for(double salario: salarios){
          media += salario;
      }
      media /= salarios.length;
      System.out.println("\nMédia salarial de " + nome + media );

  }
}

