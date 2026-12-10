package com.bondsoftltd.interview_prep.chapter_oop.oop;

public class Interface {
    interface Animal{
        String getName();
        int getEnergy();
        void eat(int food);
        void move();
        String makeSound();
    }

    class Dog implements Animal {
        private String name;
        private int energy;

        public Dog(String name)
        {
            setName(name);
            setEnergy(20);
        }

        @Override
        public String getName() {
            return name;
        }

        public final void setName(String name) {
            if (name == null || name.isBlank())
                throw new IllegalArgumentException("Name is required");
            this.name = name;
        }

        @Override
        public int getEnergy() {
            return energy;
        }

        public final void setEnergy(int energy) {
            if (energy < 0)
                throw new IllegalArgumentException("Energy cannot be negative");
            this.energy = energy;
        }

        @Override
        public void eat(int food) {
            if (food <= 0)
                throw new IllegalArgumentException("Food must be positive");
            energy = Math.addExact(energy, food);
        }

        @Override
        public void move() {
            if (energy < 5)
                throw new IllegalStateException(name + " is too tired");
            energy -= 5;
        }

        @Override
        public String makeSound() { return "Woof!"; }

        public void fetch()
        {
            // Dog-only behaviour
            System.out.println(getName() + " fetches the ball");
        }
    }

    class Cat implements Animal {
        private String name;
        private int energy;

        public Cat(String name) {
            setName(name);
            setEnergy(15);
        }

        @Override
        public String getName() {
            return name;
        }

        public final void setName(String name) {
            if (name == null || name.isBlank())
                throw new IllegalArgumentException("Name is required");
            this.name = name;
        }

        @Override
        public int getEnergy() {
            return energy;
        }

        public final void setEnergy(int energy) {
            if (energy < 0)
                throw new IllegalArgumentException("Energy cannot be negative");
            this.energy = energy;
        }

        @Override
        public void eat(int food) {
            if (food <= 0)
                throw new IllegalArgumentException("Food must be positive");
            energy = Math.addExact(energy, food);
        }

        @Override
        public void move() {
            if (energy < 5)
                throw new IllegalStateException(name + " is too tired");
            energy -= 5;
        }

        @Override
        public String makeSound() { return "Meow!"; }
    }

    public void main(String[] args) {
        Animal animal1 = new Dog("Dog 1");
        Animal animal2 = new Cat("Cat 2");
        Animal animal3 = new Dog("Dog 3");

        Animal[] array = {animal1, animal2, animal3};
        for(Animal animal : array){
            animal.eat(20);
            System.out.println("After eating energy of " + animal.getName() + " is " + animal.getEnergy());
            animal.move();
            System.out.println("Moving makes the energy to " + animal.getEnergy());
            System.out.println("Making sound " + animal.makeSound());
        }
    }
}
