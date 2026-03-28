public class Main {
    public static void main(String[] args) {
        
        Instrumento minhaGuitarra = new Instrumento();
        minhaGuitarra.marca = "Tagima";
        minhaGuitarra.modelo = "TG-510";

        
        Musico musico = new Musico();
        musico.nome = "Lilith";
        musico.instrumento = minhaGuitarra;

        
        Banda minhaBanda = new Banda();
        minhaBanda.nomeBanda = "Dogma";
        minhaBanda.genero = "Heavy Metal";
        minhaBanda.integranteDestaque = musico;

        
        Show evento = new Show();
        evento.bandaPrincipal = minhaBanda;
        evento.cidade = "Camaragibe - PE";

        
        minhaGuitarra.afinar();
        evento.iniciarEvento();
    }
}