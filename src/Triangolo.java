public class Triangolo implements Forma{
    private int base;
    private int altezza;

    public Triangolo(int base, int altezza) {
        this.base = base;
        this.altezza = altezza;
    }

        @Override
    public double calcolaArea(){
        return (double) (base * altezza) / 2;
    }
}

