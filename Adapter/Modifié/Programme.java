public class Programme {
    public static void main(String[] args) {
        Icarre[] figures = {
            new Carre(5.0f),
            new AdaptTrapeze(8.0f, 4.0f, 3.0f, 3.0f, 5.0f),
            new AdaptPentagone(4.0f),
            new AdaptRectangle(6.0f, 3.0f)
        };

        String[] noms = {"Carré", "Trapèze adapté", "Pentagone adapté", "Rectangle adapté"};

        System.out.println("Calcul des figures géométriques");
        for (int i = 0; i < figures.length; i++) {
            System.out.println("\n" + noms[i]);
            System.out.printf("Aire       : %.2f%n", figures[i].Aire());
            System.out.printf("Périmètre  : %.2f%n", figures[i].Perimetre());
        }
    }
}
