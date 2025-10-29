public class Terrain extends Carte {
    private char couleur;

    public Terrain(char couleur) {
        super(0);
        this.couleur = couleur;
        System.out.println("Un nouveau terrain.");
    }

    public String getCouleurNom() {
        switch (couleur) {
            case 'B':
                return "Blanc";
            case 'b':
                return "Bleu";
            case 'n':
                return "Noir";
            case 'r':
                return "Rouge";
            case 'v':
                return "Vert";
            default:
                return "Inconnue";
        }
    }

    public String toString() {
        return "Un terrain " + getCouleurNom();
    }
}
