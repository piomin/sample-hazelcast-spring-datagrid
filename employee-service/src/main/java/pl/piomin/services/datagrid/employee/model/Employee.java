package pl.piomin.services.datagrid.employee.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

import java.io.Serializable;
import java.util.Objects;

@Entity
public class Employee implements Serializable {

    private static final long serialVersionUID = 3214253910554454648L;

    @Id
    @GeneratedValue
    private Integer id;
    private Integer personId;
    private String company;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getPersonId() {
        return personId;
    }

    public void setPersonId(Integer personId) {
        this.personId = personId;
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    @Override
    public int hashCode() {
        return Objects.hash(company, id, personId);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null || getClass() != obj.getClass())
            return false;
        Employee other = (Employee) obj;
        return Objects.equals(company, other.company)
                && Objects.equals(id, other.id)
                && Objects.equals(personId, other.personId);
    }

    @Override
    public String toString() {
        return "Employee [id=" + id + ", personId=" + personId + ", company=" + company + "]";
    }

}
