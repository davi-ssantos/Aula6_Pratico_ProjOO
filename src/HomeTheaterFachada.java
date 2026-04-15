// Fachada que simplifica o uso dos subsistemas
// O cliente interagirá apenas com essa classe

public class HomeTheaterFachada {
    // Referências para todos os subsistemas
    private TV tv;
    private Projetor projetor;
    private Receiver receiver;
    private PlayerMidia playerMidia;
    private SistemaDeSom sistemaDeSom;
    private LuzAmbiente luzAmbiente;

    public HomeTheaterFachada() {
        this.tv = new TV();
        this.projetor = new Projetor();
        this.receiver = new Receiver();
        this.playerMidia = new PlayerMidia();
        this.sistemaDeSom = new SistemaDeSom();
        this.luzAmbiente = new LuzAmbiente();
    }

    // Condições ideais para ver um filme
    public void assistirFilme(String filme) {
        System.out.println("Vai fazendo a pipoca que vamos ter cinema...");
        luzAmbiente.ligar();
        luzAmbiente.definirIntensidade(20); // luz baixa
        projetor.ligar();
        projetor.definirModo("cinema");
        receiver.ligar();
        receiver.definirVolume(30);
        sistemaDeSom.ligar();
        sistemaDeSom.definirModoSurround(true);
        playerMidia.ligar();
        playerMidia.reproduzir(filme);
        System.out.println("Tudo pronto! Tenha um bom filme!\n");
    }

    // Condições ideais para ouvir música
    public void ouvirMusica(String musica) {
        System.out.println("Espero que sua playlist esteja boa, vamos ouvir música!...");
        luzAmbiente.ligar();
        luzAmbiente.definirIntensidade(60);
        tv.ligar();
        tv.definirEntrada("Bluetooth");
        receiver.ligar();
        receiver.definirVolume(20);
        sistemaDeSom.ligar();
        sistemaDeSom.definirModoSurround(false);
        playerMidia.ligar();
        playerMidia.reproduzir(musica);
        System.out.println("Dance muito!\n");
    }

    // Shutdown geral
    public void desligarTudo() {
        System.out.println("Até mais, desligando Home Theater...");
        playerMidia.pausar();
        playerMidia.desligar();
        sistemaDeSom.desligar();
        receiver.desligar();
        projetor.desligar();
        tv.desligar();
        luzAmbiente.desligar();
        System.out.println("Isso é tudo p-pessoal!\n");
    }
}