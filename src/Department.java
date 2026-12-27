public class Department {
    private String name;
    private Doctor[] doctors;

    public Department(String name,Doctor[] doctors){
        this.name = name;
        this.doctors = doctors;
    }

    public void displayInfo(){
        System.out.println(name);
        for (int i = 0; i < doctors.length; i++) {
            System.out.println(doctors[i]);
        }
    }
}
