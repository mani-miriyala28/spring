package spring_demo_section2.Beans;

public class Vehicle {

    public Vehicle(){
        System.out.println("Vehicle class called");
    }

    public String carName;

        public String getCarName() {
            return carName;
        }

        public void setCarName(String carName) {
            this.carName = carName;
        }

        @Override
        public String toString() {
            return "Vehicle{" +
                    "carName='" + carName + '\'' +
                    '}';
        }


}
