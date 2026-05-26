package demo;

public class Forchetta {
    private int nf;

    public Forchetta(int nf) {
        this.nf = nf;
    }

    public int getNf() {
        return nf;
    }

    public void setNf(int nf) {
        this.nf = nf;
    }

    public synchronized void prelevaForchette(){
        String name = Thread.currentThread().getName();

        while (this.nf < 2) {
            try{
                System.out.println(name + " devi aspettare");
                wait();
            }catch(InterruptedException e) {
                e.printStackTrace();
            }
        }

        System.out.println(name + " inizia per mangiare");
        nf -= 2;
    }

    public void rilasciaForchette(){
        String name = Thread.currentThread().getName();

        System.out.println(name + " smette di mangiare");
        this.nf += 2;
        notifyAll();
    }

}
