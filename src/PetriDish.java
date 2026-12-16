public class PetriDish {
    private final String label;
    private final Microbe[] slots;
    private int count;
    private int tickNumber;

    public PetriDish(String label, int capacity) {
        this.label = (label == null || label.isBlank()) ? "dish" : label;
        this.slots = new Microbe[(capacity >= 1 && capacity <= 100) ? capacity : 10];
        this.count = 0;
        this.tickNumber = 0;
    }

    public boolean add(Microbe m) {
        if (m == null || count == slots.length) {
            return false;
        } else {
            slots[count] = m;
            count++;
            return true;
        }
    }

    public Microbe get(int index) {
        if (index < count && index >= 0) {
            return slots[index];
        }
        return null;
    }

    public String getLabel() {
        return label;
    }

    public int getCount() {
        return count;
    }

    public int getTickNumber() {
        return tickNumber;
    }

    public int getCapacity() {
        return slots.length;
    }

    public void feedAll(int portion) {
        for (int i = 0; i < count; i++) {
            slots[i].eat(portion);
        }
    }

    public int tick() {
        tickNumber++;
        int before = count;
        int added = 0;

        for (int i = 0; i < before; i++) {
            slots[i].live();
        }

        for (int i = 0; i < before; i++) {
            Microbe d = slots[i].divide();
            if (d != null && add(d)) {
                added++;
            }
        }

        return added;
    }

    public int countAlive() {
        int alive = 0;
        for (int i = 0; i < count; i++) {
            if (slots[i].isAlive()) {
                alive++;
            }
        }
        return alive;
    }

    public Microbe strongest() {
        Microbe best = null;
        for (int i = 0; i < count; i++) {
            Microbe m = slots[i];
            if (m.isAlive() && (best == null || m.getEnergy() > best.getEnergy())) {
                best = m;
            }
        }
        return best;
    }

    public double averageEnergy() {
        int alive = countAlive();
        if (alive == 0) {
            return 0.0;
        }
        int sum = 0;
        for (int i = 0; i < count; i++) {
            if (slots[i].isAlive()) {
                sum += slots[i].getEnergy();
            }
        }
        return (double) sum / alive;
    }

    public int removeDead() {
        int next = 0;
        for (int i = 0; i < count; i++) {
            if (slots[i].isAlive()) {
                slots[next] = slots[i];
                next++;
            }
        }
        for (int i = next; i < count; i++) {
            slots[i] = null;
        }
        int removed = count - next;
        count = next;
        return removed;
    }

    public void printReport() {
        System.out.println("---" + label + " | tick " + tickNumber
                + " | " + countAlive() + " alive / " + count + " in dish (capacity " + slots.length + ") ---");
        for (int i = 0; i < count; i++) {
            System.out.println(slots[i]);
        }
    }

    public String toString() {
        return String.format("%s: %d/%d microbes, %d alive, avg energy %.1f",
                label, count, slots.length, countAlive(), averageEnergy());
    }
}


