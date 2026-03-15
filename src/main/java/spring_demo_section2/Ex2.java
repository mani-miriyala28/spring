package spring_demo_section2;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import spring_demo_section2.Beans.Car;
import spring_demo_section2.Beans.Person;
import spring_demo_section2.Beans.Vehicle;
import spring_demo_section2.Config.ProjectConfig;

public class Ex2 {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(ProjectConfig.class);
//        Person person = context.getBean("person", Person.class);
//        System.out.println(person.getName());
//        System.out.println(person.getVehicle());

        var person = context.getBean(Person.class);
        var vehicle = context.getBean(Vehicle.class);
        System.out.println("Person name from Spring Context is: " + person.getName());
        System.out.println("Vehicle name from Spring Context is: " + vehicle.getCarName());
        System.out.println("Vehicle that Person own is: " + person.getVehicle());
    }
}