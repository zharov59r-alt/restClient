package rest;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import rest.config.MyConfig;
import rest.entity.Employee;

import java.util.List;

public class App 
{
    public static void main( String[] args )
    {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(MyConfig.class);

        Communication communication = (Communication) context.getBean("communication");

       // List<Employee> employees = communication.getAllEmployee();

        //System.out.println(communication.getEmployee(3L));

        //Employee employee = new Employee("qwe", "qwe", 100, "qwe");

        //Employee employee = new Employee(17L, "ewq", "ewq", 100, "ewq");

        //communication.saveEmployee(employee);

        communication.removeEmployee(17L);

        context.close();
    }
}
