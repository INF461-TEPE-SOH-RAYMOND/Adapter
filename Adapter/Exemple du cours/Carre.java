public class Carre implements Icarre {
    private final float cote;

    public Carre(float cote) {
        if (cote < 0) {
            throw new IllegalArgumentException("La longueur du côté doit être positive ou nulle.");
        }
        this.cote = cote;
    }

    @Override
    public float Aire() {
        return cote * cote;
    }

    @Override
    public float Perimetre() {
        return 4.0f * cote;
    }
}
