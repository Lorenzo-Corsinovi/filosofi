package demo;

public class Main {
    public static void main(String[] args) {
        String name = Thread.currentThread().getName();

        Forchetta ff = new Forchetta(5);

        
        Filosofo f1 = new Filosofo(ff, "Socrate");
        Filosofo f2 = new Filosofo(ff, "Platone");
        Filosofo f3 = new Filosofo(ff, "Aristotele");
        Filosofo f4 = new Filosofo(ff, "Epicuro");
        Filosofo f5 = new Filosofo(ff, "Eraclito");
        
        f1.start();
        f2.start();
        f3.start();
        f4.start();
        f5.start();

    }
}