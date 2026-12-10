package com.bondsoftltd.interview_prep.chapter_oop.oop;

public class Polymorphism {
    static class Dog {
        private String name;
        private int energy;

        public Dog(String name, int energy) {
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

        public String makeSound() { return "Woof!"; }

        public String makeSound(int times) {
            if (times < 1)
                throw new IllegalArgumentException("Times must be positive");
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < times; i++) {
                sb.append("Woof! ");
            }
            return sb.toString().trim();
        }

        public void fetch()
        {
            System.out.println(getName() + " fetches the ball");
        }
    }

    public static void main(String[] args) {
        Dog dog = new Dog("Rex", 10);

        dog.eat(10);
        dog.move();

        dog.fetch();

        System.out.println(dog.getName() + " says " + dog.makeSound());
        System.out.println(dog.getName() + " says " + dog.makeSound(3));
    }
}
