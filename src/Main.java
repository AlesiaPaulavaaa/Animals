//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

                System.out.println("=== ANIMAL DEMO ===\n");


                Dog dog = new Dog("Dog", 3, 15.5, " Nope");
                Anaconda snake = new Anaconda("Anaconda", 4, 22.0, 4.2);

                // Show animal info
                System.out.println("Dog Info:");
                System.out.println("Name: " + dog.getName());
                System.out.println("Age: " + dog.getAge());
                System.out.println("Weight: " + dog.getWeight());
                System.out.println("Breed: " + dog.getBreed());
                System.out.print("Sound: ");
                dog.Say();

                System.out.println("\nSnake Info:");
                System.out.println("Name: " + snake.getName());
                System.out.println("Age: " + snake.getAge());
                System.out.println("Weight: " + snake.getWeight());
                System.out.println("Length: " + snake.getLength() + "m");
                System.out.println("Danger Level: " + snake.getdangerousLvl());
                System.out.println("Poisonous: " + snake.poisonous());
                System.out.print("Sound: ");
                snake.Say();


                System.out.println("\n=== POLYMORPHISM ===");
                Animal animal1 = dog;
                Animal animal2 = snake;

                System.out.print(animal1.getName() + " says: ");
                animal1.Say();

                System.out.print(animal2.getName() + " says: ");
                animal2.Say();


                System.out.println("\n=== FEEDING ===");
                dog.eat();
                System.out.println(dog.getName() + " new weight: " + dog.getWeight());

                snake.eat();
                System.out.println(snake.getName() + " new weight: " + snake.getWeight());


                System.out.println("\n=== DANGER CHECK ===");
                if (snake instanceof Dangerous) {
                    Dangerous dangerousSnake = snake;
                    System.out.println(snake.getName() + " is dangerous!");
                    System.out.println("Danger level: " + dangerousSnake.getdangerousLvl());
                }

                System.out.println("\n=== ANIMAL LIST ===");
                Animal[] animals = {dog, snake};

                for (Animal animal : animals) {
                    System.out.println(animal.getName() + " - " +
                            animal.getClass().getSimpleName());
                }
            }
        }

