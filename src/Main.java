public class Main {

    public static void main(String[] args) {

        Cane sanBernardo = new Cane("Bau bau", "Carne", "San Bernardo");

        Passerotto passerDomesticus = new Passerotto("Pio pio", "Vermi", "Passer domesticus");

        // Stampa info sui cani

        sanBernardo.dormi();
        sanBernardo.verso();
        sanBernardo.mangia();
        sanBernardo.getRazza();

    }

}
