public class PetriTests {
    private static int passed = 0, failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) { passed++; System.out.println("PASS " + name); }
        else { failed++; System.out.println("FAIL " + name); }
    }

    public static void main(String[] args) {
        // normal
        Microbe a = new Microbe("Bob", "E.coli", 90, 1.0);
        check("energy is saved", a.getEnergy() == 90);
        Microbe d = a.divide();
        check("parent keeps half", a.getEnergy() == 45);

        // boundary
        Microbe b = new Microbe("B", "E.coli", 100, 1.0);
        check("energy 100 is valid", b.getEnergy() == 100);

        // invalid
        Microbe c = new Microbe("", "E.coli", 500, -3);
        check("blank name replaced", c.getName().equals("microbe"));

        // normal
        check("daughter name", d.getName().equals("Bob-g2"));
        check("daughter generation", d.getGeneration() == 2);

// boundary
        Microbe e = new Microbe("E", "E.coli", 80, 1.0);
        check("can divide at 80", e.canDivide());
        Microbe f = new Microbe("F", "E.coli", 79, 1.0);
        check("cannot divide at 79", !f.canDivide());

// invalid
        check("negative food rejected", !a.eat(-5));
        check("big size rejected", !a.setSize(20));

        System.out.println("passed: " + passed + ", failed: " + failed);
    }
}