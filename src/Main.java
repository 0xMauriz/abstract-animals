public class Main {

    public static void main(String[] args) {

        Cane sanBernardo = new Cane("Bau bau", "Carne", "San Bernardo");

        Passerotto passerDomesticus = new Passerotto("Pio pio", "Vermi", "Passer domesticus");

        Aquila aquilaChrysaetos = new Aquila("Raaaaa", "Carne", "Aquila chrysaetos");

        Delfino tursiopsTruncatus = new Delfino("Iiiiiiih", "Carne di pesce", "Tursiops truncatus");

        // Stampa info sui cani

        sanBernardo.dormi();
        sanBernardo.verso();
        sanBernardo.mangia();
        sanBernardo.getRazza();

        // Stampa info sui passerotti

        passerDomesticus.dormi();
        passerDomesticus.verso();
        passerDomesticus.mangia();
        passerDomesticus.getSpecie();

        // Stampa info sulle aquile

        aquilaChrysaetos.dormi();
        aquilaChrysaetos.verso();
        aquilaChrysaetos.mangia();
        aquilaChrysaetos.getSpecie();

        // Stampa info sui delfini

        tursiopsTruncatus.dormi();
        tursiopsTruncatus.verso();
        tursiopsTruncatus.mangia();
        tursiopsTruncatus.getSpecie();

        // Vola o nuota?

        faiNuotare(sanBernardo);
        faiNuotare(tursiopsTruncatus);
        faiVolare(aquilaChrysaetos);
        faiVolare(passerDomesticus);

    }

    static void faiVolare(IVolante animale) {
        animale.vola();
    }

    static void faiNuotare(INuotante animale) {
        animale.nuota();
    }

}
