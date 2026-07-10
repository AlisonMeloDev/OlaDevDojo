package academy.devdojo.maratonajava.javacore.Aintroducaoclasses.test;

import academy.devdojo.maratonajava.javacore.Aintroducaoclasses.dominio.Carro;

public class CarroTest01 {
    public static void main(String[] args) {
        Carro carro = new Carro();
        Carro carro1 = new Carro();
        carro.nome = "Fusca";
        carro.ano = 1978;
        carro.modelo = "sla ";
        System.out.println("Carro: " + carro.nome + " Ano: " + carro.ano + " Modelo: " + carro.modelo);

        carro1.nome = "Chevette";
        carro1.ano = 1978;
        carro1.modelo = "Chevrolet";
        System.out.println("Carro: " + carro1.nome + " Ano: " + carro1.ano + " Modelo: " + carro1.modelo);
    }
}
