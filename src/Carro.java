import javax.xml.crypto.Data;

public class Carro {
    String modelo;
    String cor;
    int ano;

    void ligar(){
        System.out.println("Ligando o " +  modelo);
    }

    void fichatecnicao(){
        System.out.println("Meu carro é :" + modelo);
        System.out.println("Meu carro é :" + cor);
        System.out.println("O ano é :" + ano);
    }

    int calcularIdade(){
        return 2025 - ano;
    }
}