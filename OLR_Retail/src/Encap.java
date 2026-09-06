
public class Encap {
    public static void main(String[] args) {
        Demo d = new Demo();
        d.setId(6);
        System.out.println(d.getId());
        d.setName("Densil");
        d.setAge(22);
        System.out.println(d.getName());
        System.out.println(d.getAge());
    }
}


class Demo{
    private int id;
    private String name;
    private int age;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setId(int id){
        this.id = id;
    }

    public int getId(){
        return id;
    }
}
