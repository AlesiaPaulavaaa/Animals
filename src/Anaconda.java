public class Anaconda extends Animal implements Dangerous{
    private double length;
    public Anaconda(String name, int age, double weight,double length) {
        super(name, age, weight);
        this.length =length;
    }

    @Override
    public void Say() {
        System.out.println("Shhhhhh.....");
    }

    public double getLength() {
        return length;
    }

    @Override
    public int getdangerousLvl() {
        return 8;
    }

    @Override
    public boolean poisonous() {
        return true;
    }
}
