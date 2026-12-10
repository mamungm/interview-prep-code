package com.bondsoftltd.interview_prep.chapter_oop.oop;

public class AbstractClass{
    abstract class Animal {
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

        @Override
        public String toString() {
            return "Animal name - " + name + " with energy - " + energy;
        }
    }

    class Dog extends Animal {
        public Dog(String name) { super(name, 20); }

        @Override
        public String makeSound() { return "Woof!"; }

        public void fetch()
        {
            // Dog-only behaviour
            System.out.println(getName() + " fetches the ball");
        }
    }

    class Cat extends Animal {
        public Cat(String name) { super(name, 15); }

        @Override
        public String makeSound() { return "Meow!"; }
    }

    public void main(String[] args) {
        Animal animal1 = new Dog("Dog 1");
        Animal animal2 = new Cat("Cat 2");
        Animal animal3 = new Dog("Dog 3");

        System.out.println(animal1);
        System.out.println(animal2);
        System.out.println(animal3);
    }
}
