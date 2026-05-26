package demo;

public class Filosofo extends Thread{
    private Forchetta f;

    public Filosofo(Forchetta f, String name){
        super(name);
        this.f = f;
    }

    public void pensa(){

        String name = Thread.currentThread().getName();

        try{
            System.out.println(name + " vuole mangiare");
            Thread.sleep(2000);;
        }catch(InterruptedException e){
            e.printStackTrace();
        }
    }

    public void mangia(){
        String name = Thread.currentThread().getName();

        try{
            System.out.println(name + " vuole mangiare");
            f.prelevaForchette();
            Thread.sleep(4000);
            f.rilasciaForchette();
        }catch(InterruptedException e){
            e.printStackTrace();
        }
    }

    public void run(){
        while (true) {
            pensa();
            mangia();
        }
    }

}
