package pl.piomin.services.datagrid.employee.api;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import pl.piomin.services.datagrid.employee.model.Employee;
import pl.piomin.services.datagrid.employee.service.EmployeeService;

@RestController
public class EmployeeController {

    private static final Logger logger = LoggerFactory.getLogger(EmployeeController.class);

    private final EmployeeService service;

    EmployeeController(EmployeeService service) {
        this.service = service;
    }

    @GetMapping("/employees/person/{id}")
    public Employee findByPersonId(@PathVariable("id") Integer personId) {
        logger.info("findByPersonId({})", personId);
        return service.findByPersonId(personId);
    }

    @GetMapping("/employees/company/{company}")
    public List<Employee> findByCompany(@PathVariable("company") String company) {
        logger.info("findByCompany({})", company);
        return service.findByCompany(company);
    }

    @GetMapping("/employees/{id}")
    public Employee findById(@PathVariable("id") Integer id) {
        logger.info("findById({})", id);
        return service.findById(id);
    }

    @PostMapping("/employees")
    public Employee add(@RequestBody Employee emp) {
        logger.info("add({})", emp);
        return service.add(emp);
    }

}
