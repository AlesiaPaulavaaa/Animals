public abstract class Animal {
    protected String name;
    protected int age;
    protected double weight;

    public Animal() {
    }

    public Animal(String name) {
        this.name = name;
    }
    public Animal( String name, int age, double weight){
        this.name=name;
        this.age=age;
        this.weight =weight;
    }
    public void eat(){
        System.out.println("it is eating....");
        weight += 0.1;
    }
    public abstract void Say();

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getWeight() {
        return weight;
    }

    public int getAge() {
        return age;
    }

    public String getName() {
        return name;
    }
}
