public class Show {
    public Banda bandaPrincipal;
    public String cidade;

    public void iniciarEvento() {
        System.out.println("--- SHOW AO VIVO EM " + cidade.toUpperCase() + " ---");
        bandaPrincipal.apresentar();
    }
}
