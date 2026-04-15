// Subsistema responsável pelo player de mídia
public class PlayerMidia {

    public void ligar() {
        System.out.println("Player de mídia: ligando...");
    }

    public void desligar() {
        System.out.println("Player de mídia: desligando...");
    }

    public void reproduzir(String midia) {
        System.out.println("Player de mídia: reproduzindo " + midia);
    }

    public void pausar() {
        System.out.println("Player de mídia: pausado.");
    }
}
