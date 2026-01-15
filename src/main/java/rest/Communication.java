package rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.client.RestTemplate;
import rest.entity.Employee;

import java.sql.SQLOutput;
import java.util.List;

@Component
public class Communication {

    private final String URL = "http://localhost:8080/api/employees";

    @Autowired
    private RestTemplate restTemplate;

    public List<Employee> getAllEmployee() {
        ResponseEntity<List<Employee>> responseEntity =
                restTemplate.exchange(
                        URL,
                        HttpMethod.GET,
                        null,
                        new ParameterizedTypeReference<List<Employee>>() {});

        List<Employee> employees = responseEntity.getBody();

        return employees;
    }

    public Employee getEmployee(Long id) {

        Employee employee = restTemplate.getForObject(
                        URL + "/" + id,
                            Employee.class);

        return employee;
    }

    public void saveEmployee(Employee employee) {
        Long id = employee.getId();

        if (id == null) {
            ResponseEntity<String> responseEntity = restTemplate.postForEntity(
                    URL,
                    employee,
                    String.class
            );
            System.out.println("add");
            System.out.println(responseEntity.getBody());
        }
        else {
            restTemplate.put(
                    URL,
                    employee
            );
            System.out.println("update");

        }

    }

    public void removeEmployee(Long id) {
        restTemplate.delete(
                URL + "/" + id
        );
        System.out.println("delete");
    }

}
