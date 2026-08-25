package exp5;

public class employee {
    String name;
    double salary;

    public employee() {}

    public employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    public void display() {
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
    }

    public static void main(String[] args) {
        manager m = new manager("Alice", 85000, 12000);
        clerk c = new clerk("Bob", 32000, 4000);

        System.out.println("Manager details:");
        m.display();
        System.out.println();
        System.out.println("Clerk details:");
        c.display();
    }
}

class manager extends employee {
    double bonus;

    public manager(String name, double salary, double bonus) {
        super(name, salary);
        this.bonus = bonus;
    }

    @Override
    public void display() {
        super.display();
        System.out.println("Bonus: " + bonus);
    }
}   

class clerk extends employee {
    double allowance;

    public clerk(String name, double salary, double allowance) {
        super(name, salary);
        this.allowance = allowance;
    }

    @Override
    public void display() {
        super.display();
        System.out.println("Allowance: " + allowance);
    }
}
