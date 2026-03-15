package spring_demo_section2.Beans;

public class Person {

    public Person(){
        System.out.println("Person class called");
    }

        public String name;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public Vehicle vehicle;

        public Vehicle getVehicle() {
            return vehicle;
        }
        public void setVehicle(Vehicle vehicle) {
            this.vehicle = vehicle;
        }
}
