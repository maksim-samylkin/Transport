public class Driver {
    private final String name;

    public Driver(String name) {
        this.name = name;
    }

    public void push() {
        System.out.println(name + " прикладывает мускульную силу");
    }

    public String getName() {
        return name;
    }
}