package com.bondsoftltd.interview_prep.chapter_oop.oop;

public class Object {
    static class Animal{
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

        @Override
        public String toString() {
            return "Animal name - " + name + " with energy - " + energy;
        }
    }

    public static void main(String[] args) {
        Animal animal1 = new Animal("Animal 1", 10);
        Animal animal2 = new Animal("Animal 2", 20);
        Animal animal3 = new Animal("Animal 3", 30);

        System.out.println(animal1);
        System.out.println(animal2);
        System.out.println(animal3);
    }
}
