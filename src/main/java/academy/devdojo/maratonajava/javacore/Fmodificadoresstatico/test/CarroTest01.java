package academy.devdojo.maratonajava.javacore.Fmodificadoresstatico.test;

import academy.devdojo.maratonajava.javacore.Fmodificadoresstatico.dominio.Carro;

public class CarroTest01 {
    public static void main(String[] args) {

    Carro carro01 = new Carro("Tesla", 250);
    Carro carro02 = new Carro("Subaru", 250);
    Carro carro03 = new Carro("Fusca Azul", 300);

        carro01.imprime();
        carro02.imprime();
        carro03.imprime();
    }
}
