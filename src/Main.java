//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Aluno alunoFacul = new Aluno();
        alunoFacul.nome = "Matheus";
        alunoFacul.idade = 18;

        alunoFacul.fichaPessoal();

        Carro meuCarro = new Carro();
        meuCarro.modelo = "Mercedes";
        meuCarro.cor = "Preto";
        meuCarro.ano = 2022;


        meuCarro.ligar();
        meuCarro.fichatecnicao();
        int idadeDoCarro = meuCarro.calcularIdade();
        System.out.println("Ele tem : " + idadeDoCarro + " anos");













        Musica musica = new Musica();

        musica.titulo = "Hey brother";
        musica.artista = "Mc cabelinho";
        musica.anoDeLancamento = 2021;

        musica.FichaTecnica();

        musica.avaliarMusica(10);
        musica.avaliarMusica(5);
        musica.avaliarMusica(10);

        double mediaAvaliacoes = musica.mediaAvaliacao();

        System.out.println(mediaAvaliacoes);





        Calculadora numero = new Calculadora();
        int numero1 = 10;
        int numero2 = 5;
        int numero3 = 322;


        System.out.println( numero.dobrarNumero(numero1));
        System.out.println( numero.dobrarNumero(numero2));
        System.out.println( numero.dobrarNumero(numero3));
        }
    }
