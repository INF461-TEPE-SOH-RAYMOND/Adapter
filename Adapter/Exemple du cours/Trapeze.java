public class Trapeze {
    private final float Gbase;
    private final float Pbase;
    private final float Hauteur;
    private final float cote1;
    private final float cote2;

    public Trapeze(float Gbase, float Pbase, float Hauteur,
                   float cote1, float cote2) {
        if (Gbase < 0 || Pbase < 0 || Hauteur < 0 || cote1 < 0 || cote2 < 0) {
            throw new IllegalArgumentException("Les dimensions doivent être positives ou nulles.");
        }
        this.Gbase = Gbase;
        this.Pbase = Pbase;
        this.Hauteur = Hauteur;
        this.cote1 = cote1;
        this.cote2 = cote2;
    }

    public float Aire() {
        return ((Gbase + Pbase) * Hauteur) / 2.0f;
    }

    public float Perimetre() {
        return Gbase + Pbase + cote1 + cote2;
    }
}
