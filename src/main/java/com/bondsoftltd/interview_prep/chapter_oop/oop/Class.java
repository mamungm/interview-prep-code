package com.bondsoftltd.interview_prep.chapter_oop.oop;

public class Class {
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
    }
}
