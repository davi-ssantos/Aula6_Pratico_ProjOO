// Teste do ambiente
public class Main {

    public static void main(String[] args) {

        // Chamada da fachada
        HomeTheaterFachada homeTheater = new HomeTheaterFachada();

        // Só é necessária uma linha para dar play num filme
        homeTheater.assistirFilme("Interestelar");

        // Uma linha só para ouvir música
        homeTheater.ouvirMusica("playlist do Spotify");

        // Uma linha para desligar tudo
        homeTheater.desligarTudo();
    }
}
