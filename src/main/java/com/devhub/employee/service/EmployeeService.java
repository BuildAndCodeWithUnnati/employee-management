package com.devhub.employee.service;

import com.devhub.employee.entity.Employee;
import com.devhub.employee.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public Employee createEmployee(Employee e){
        return employeeRepository.save(e);
    }

    public List<Employee> addEmployeeList(List<Employee> employees) {
        return employeeRepository.saveAll(employees);
    }

    public List<Employee> getAllEmployees(){
        return employeeRepository.findAll();
    }

    public Optional<Employee> getEmployeeById(Long id){
        return employeeRepository.findById(id);
    }

    public Optional<Employee> updateEmployee(Long id, Employee employee){

        return employeeRepository.findById(id).map(existingEmployee->{
            existingEmployee.setId(id);

            if (employee.getFirstname() != null) {
                existingEmployee.setFirstname(employee.getFirstname());
            }

            if (employee.getLastname() != null) {
                existingEmployee.setLastname(employee.getLastname());
            }

            if (employee.getDepartment() != null) {
                existingEmployee.setDepartment(employee.getDepartment());
            }

            if (employee.getDesignation() != null) {
                existingEmployee.setDesignation(employee.getDesignation());
            }

            if (employee.getEmail() != null) {
                existingEmployee.setEmail(employee.getEmail());
            }

            if (employee.getSalary() != null) {
                existingEmployee.setSalary(employee.getSalary());
            }


            return employeeRepository.save(existingEmployee);
        });
    }

    public boolean deleteEmployee(Long id) {
        if(!employeeRepository.existsById(id)){
            return false;
        }

        employeeRepository.deleteById(id);
        return true;
    }
}
