public class Musico {
    public String nome;
    public Instrumento instrumento; // O músico usa um instrumento

    public void tocarSolo() {
        System.out.println(nome + " está mandando um solo insano com sua " + instrumento.modelo + "!");
    }
}