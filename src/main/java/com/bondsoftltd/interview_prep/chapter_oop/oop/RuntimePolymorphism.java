package com.bondsoftltd.interview_prep.chapter_oop.oop;

abstract class Animal{
    private String name;
    private int energy;

    public Animal(String name, int energy) {
        setName(name);
        setEnergy(energy);
    }

    public String getName() {
        return name;
    }

    public final void setName(String name) {
        if (name == null || name.isBlank())
            throw new IllegalArgumentException("Name is required");
        this.name = name;
    }

    public int getEnergy() {
        return energy;
    }

    public final void setEnergy(int energy) {
        if (energy < 0)
            throw new IllegalArgumentException("Energy cannot be negative");
        this.energy = energy;
    }

    public void eat(int food) {
        if (food <= 0)
            throw new IllegalArgumentException("Food must be positive");
        energy = Math.addExact(energy, food);
    }

    public void move() {
        if (energy < 5)
            throw new IllegalStateException(name + " is too tired");
        energy -= 5;
    }

    public abstract String makeSound();
    public String makeSound(int times) {
        if (times < 1)
            throw new IllegalArgumentException("Times must be positive");
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < times; i++) {
            sb.append(makeSound()).append(" ");
        }
        return sb.toString().trim();
    }
}

public class RuntimePolymorphism {
    static class Dog extends Animal {
        public Dog(String name) { super(name, 20); }

        @Override
        public String makeSound() { return "Woof!"; }

        public void fetch()
        {
            // Dog-only behaviour
            System.out.println(getName() + " fetches the ball");
        }
    }

    static class Cat extends Animal {
        public Cat(String name) { super(name, 15); }

        @Override
        public String makeSound() { return "Meow!"; }
    }

    public static void main(String[] args) {
        Animal dog = new Dog("Rex");
        Animal cat = new Cat("Luna");

        dog.eat(10);
        dog.move();
        ((Dog) dog).fetch();   // fetch() exists only on Dog, so a cast is needed

        // Overriding in action: same call, behaviour depends on the real object
        for (Animal a : new Animal[]{dog, cat}) {
            System.out.println(a.getName() + " says " + a.makeSound());
            System.out.println(a.getName() + " says " + a.makeSound(3));
        }
    }
}
