public class Musica {
    String titulo;
    String artista;
    int anoDeLancamento;
    double SomaDaAvaliacao;
    int numDeAvaliacao;

        void FichaTecnica(){
                    System.out.println( "Titulo : " + titulo);
                    System.out.println( "Artista : " + artista);
                    System.out.println( "Ano de lancamento : " + anoDeLancamento);
    }
        void avaliarMusica(double nota){
            SomaDaAvaliacao += nota;
            numDeAvaliacao++;
        }

        double mediaAvaliacao(){
                return SomaDaAvaliacao / numDeAvaliacao;
            }
        }


