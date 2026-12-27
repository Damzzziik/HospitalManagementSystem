public class Person {
    protected int id;
    private static int idGenenerator = 1;
    private String name = "Unknown";
    private int age = 0;

    public Person(){
        this.id = idGenenerator++;
    }
    public Person(String name,int age){
        this.id = idGenenerator++;
        setName(name);
        setAge(age);
    }
    public String getName() {
        return name;
    }
    public int getId(){
        return id;
    }
    public int getAge(){
        return age;
    }
    public void setName(String name){
        if (name!=null && !name.isBlank()){
            this.name = name;
        }
    }
    public void setAge(int age){
        if (age>=0 && age<=120){
            this.age = age;
        }
    }

    public void displayInfo(){
        System.out.println("ID: "+id);
        System.out.println("Name: "+name);
        System.out.println("Age: "+age);
    }

    @Override
    public String toString(){
        return "id: " + id + " " + "Name: " + name
                + " " + "Age: " + age;
    }
}
