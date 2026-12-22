package pl.piomin.services.datagrid.person.data;

import java.util.List;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.repository.ListCrudRepository;

import pl.piomin.services.datagrid.person.model.Person;

public interface PersonRepository extends ListCrudRepository<Person, Integer> {

    @Cacheable("findByPesel")
    public List<Person> findByPesel(String pesel);

}
