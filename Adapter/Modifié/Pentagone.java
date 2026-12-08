public class Pentagone {
    private final float cote;

    public Pentagone(float cote) {
        if (cote < 0) {
            throw new IllegalArgumentException("La longueur du côté doit être positive ou nulle.");
        }
        this.cote = cote;
    }

    public float Aire() {
        
        double facteur = Math.sqrt(5.0 * (5.0 + 2.0 * Math.sqrt(5.0))) / 4.0;
        return (float) (facteur * cote * cote);
    }

    public float Perimetre() {
        return 5.0f * cote;
    }
}
