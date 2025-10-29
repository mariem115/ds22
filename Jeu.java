public class Jeu {
    private Carte[] tabCartes;
    private int nb;

    public Jeu(int taille) {
        tabCartes = new Carte[taille];
        nb = 0;
        System.out.println("On change de main");
    }

    public void ajouter(Carte c) {
        if (nb < tabCartes.length) {
            tabCartes[nb] = c;
            nb++;
        } else {
            System.out.println("Le jeu est plein !");
        }
    }

    public void afficher() {
        for (int i = 0; i < nb; i++) {
            if (tabCartes[i] != null) {
                System.out.println(tabCartes[i]);
            }
        }
    }

    public void jouer() {
        if (nb == 0) {
            System.out.println("Plus de cartes à jouer !");
            return;
        }

        System.out.println("Je joue une carte...");
        System.out.println("La carte jouée est :");
        System.out.println(tabCartes[0]);

        for (int i = 1; i < nb; i++) {
            tabCartes[i - 1] = tabCartes[i];
        }
        tabCartes[nb - 1] = null;
        nb--;
    }
}
