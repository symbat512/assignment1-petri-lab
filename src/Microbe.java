public class Microbe {
    private String name;
    private final String species;
    private int energy;
    private double size;
    private int generation;
    private boolean alive;

    public Microbe(String name, String species, int energy, double size) {
        this.name = (name == null || name.isBlank()) ? "microbe" : name;
        this.species = (species == null || species.isBlank()) ? "unknown" : species;
        this.energy = (0 <= energy && energy <= 100) ? energy : 50;
        this.size = (0.5 <= size && size <= 10.0) ? size : 1.0;
        this.generation = 1;
        this.alive = true;
    }

    public Microbe(String name, String species) {
        this(name, species, 50, 1.0);
    }

    public String getName() {
        return name;
    }

    public String getSpecies() {
        return species;
    }

    public int getEnergy() {
        return energy;
    }

    public int getGeneration() {
        return generation;
    }

    public boolean isAlive() {
        return alive;
    }

    public double getSize() {
        return size;
    }

    public boolean setName(String name) {
        if (name == null || name.isBlank()) {
            return false;
        }
        this.name = name;
        return true;
    }

    public boolean setSize(double size) {
        if (0.5 <= size && size <= 10.0) {
            this.size = size;
            return true;
        }
        return false;
    }

    public int metabolism() {
        return (int) Math.ceil(size * 3);
    }

    public boolean eat(int food) {
        if (!alive || food <= 0) {
            return false;
        }
        if (food > 100 - energy) {
            energy = 100;
        } else {
            energy += food;
        }
        return true;
    }

    public void live() {
        if (!alive) {
            return;
        }
        energy -= metabolism();
        if (energy <= 0) {
            alive = false;
            energy = 0;
        }
    }
    public boolean canDivide() {
        return alive && energy>=80;
    }
    public Microbe divide(){
        if(!canDivide()){
            return null;
        }
        energy/=2;
        Microbe daughter=new Microbe(name+"-g"+(generation + 1),species,energy,size);
        daughter.generation=generation + 1;
        return daughter;
    }
    public String toString() {
        return name + " " + species + " gen " + generation
                + " | energy " + energy
                + " | size " + size
                + " | " + (alive ? "alive" : "dead");
    }
}



