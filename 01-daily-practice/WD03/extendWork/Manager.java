package extendWork;

public class Manager extends Person{
    private String bonus;
    public Manager() {

    }

    public Manager(int id, String name, double salary, String bonus) {
        super(id, name, salary);
        this.bonus = bonus;
    }

    @Override
    public void work() {
        System.out.println("管理其他人");
    }
}
