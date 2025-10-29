public class Carte {
    protected int cout;

    public Carte(int cout) {
        this.cout = cout;
    }

    public String toString() {
        return "Carte avec un coût de " + cout;
    }
}