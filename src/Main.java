public class Main {
    public static void main(String[] args) {
        Forma rettangolo = new Rettangolo(5,3);
        Forma triangolo = new Triangolo (10, 5);

        System.out.println("Area Rettangolo: " + rettangolo.calcolaArea());
        System.out.println("Area Triangolo: " + triangolo.calcolaArea());
    }
}