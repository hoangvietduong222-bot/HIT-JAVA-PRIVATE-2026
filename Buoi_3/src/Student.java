public class Student {
    private String studentId;
    private String name;
    private String age;
    private Car car;

    public Student(String studentId, String name, String age, Car car) {
        this.studentId = studentId;
        this.name = name;
        this.age = age;
        this.car = car;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAge() {
        return age;
    }

    public void setAge(String age) {
        this.age = age;
    }

    public Car getCar() {
        return car;
    }

    public void setCar(Car car) {
        this.car = car;
    }

    String introduce(){
        return "Mình tên là " + this.name + this.age + " tuổi, đi xe " + car.getBrand() + " biển số " + car.getLicensePlate();
    }
}
