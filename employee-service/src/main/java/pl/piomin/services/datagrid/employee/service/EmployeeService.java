package pl.piomin.services.datagrid.employee.service;

import com.hazelcast.config.IndexType;
import com.hazelcast.core.HazelcastInstance;
import com.hazelcast.map.IMap;
import com.hazelcast.query.Predicate;
import com.hazelcast.query.Predicates;
import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import pl.piomin.services.datagrid.employee.data.EmployeeRepository;
import pl.piomin.services.datagrid.employee.model.Employee;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

@Service
public class EmployeeService {

    private static final Logger logger = LoggerFactory.getLogger(EmployeeService.class);

    private final EmployeeRepository repository;
    private final HazelcastInstance instance;

    private IMap<Integer, Employee> map;

    EmployeeService(EmployeeRepository repository, HazelcastInstance instance) {
        this.repository = repository;
        this.instance = instance;
    }

    @PostConstruct
    public void init() {
        map = instance.getMap("employee");
        map.addIndex(IndexType.HASH, "company");
        logger.info("Employees cache: {}", map.size());
    }

    public Employee findByPersonId(Integer personId) {
        Predicate<Integer, Employee> predicate = Predicates.equal("personId", personId);
        logger.info("Employee cache find");
        Collection<Employee> ps = map.values(predicate);
        logger.info("Employee cached: {}", ps);
        if (!ps.isEmpty()) {
            return ps.iterator().next();
        }
        logger.info("Employee cache find");
        Employee emp = repository.findByPersonId(personId);
        logger.info("Employee: {}", emp);
        map.set(emp.getId(), emp);
        return emp;
    }

    public List<Employee> findByCompany(String company) {
        Predicate<Integer, Employee> predicate = Predicates.equal("company", company);
        logger.info("Employees cache find");
        Collection<Employee> ps = map.values(predicate);
        logger.info("Employees cache size: {}", ps.size());
        if (!ps.isEmpty()) {
            return new ArrayList<>(ps);
        }
        logger.info("Employees find");
        List<Employee> e = repository.findByCompany(company);
        logger.info("Employees size: {}", e.size());
        e.parallelStream().forEach(it -> {
            map.putIfAbsent(it.getId(), it);
        });
        return e;
    }

    public Employee findById(Integer id) {
        Employee e = map.get(id);
        if (e != null)
            return e;
        e = repository.findById(id).orElseThrow();
        map.set(id, e);
        return e;
    }

    public Employee add(Employee e) {
        e = repository.save(e);
        map.set(e.getId(), e);
        return e;
    }

}
