public class Banda {
    public String nomeBanda;
    public String genero;
    public Musico integranteDestaque;

    public void apresentar() {
        System.out.println("No palco: " + nomeBanda + " (" + genero + ")");
        integranteDestaque.tocarSolo();
    }
}
