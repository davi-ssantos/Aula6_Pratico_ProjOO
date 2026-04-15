// Subsistema responsável pelo receiver de áudio
public class Receiver {

    public void ligar() {
        System.out.println("Receiver: ligando...");
    }

    public void desligar() {
        System.out.println("Receiver: desligando...");
    }

    public void definirVolume(int volume) {
        System.out.println("Receiver: volume definido para " + volume);
    }
}
