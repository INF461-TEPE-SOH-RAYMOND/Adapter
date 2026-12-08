public class Rectangle {
    private final float longueur;
    private final float largeur;

    public Rectangle(float longueur, float largeur) {
        if (longueur < 0 || largeur < 0) {
            throw new IllegalArgumentException("Les dimensions doivent être positives ou nulles.");
        }
        this.longueur = longueur;
        this.largeur = largeur;
    }

    public float Aire() {
        return longueur * largeur;
    }

    public float Perimetre() {
        return 2.0f * (longueur + largeur);
    }
}
