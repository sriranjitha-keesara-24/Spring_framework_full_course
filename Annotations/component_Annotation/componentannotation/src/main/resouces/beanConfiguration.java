import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.component.AddressDetailsUsingAutowiredAnnotations;
import com.component.Employee;

@Configuration
public class beanConfiguration {
    @Bean
    public AddressDetailsUsingAutowiredAnnotations getAddressDetials() {
        AddressDetailsUsingAutowiredAnnotations add = new AddressDetailsUsingAutowiredAnnotations();
        add.setStreetName("Narayanapuram");
        add.setStreetNo(10);
        add.setCity("khammam");
        add.setState("Telangana");
        add.setPinCode("507209");
        return add;
    }

    @Bean(name = "employee")
    public Employee getEmployeeDetails(AddressDetailsUsingAutowiredAnnotations address) {
        Employee emp = new Employee();
        emp.setEmpName("ranjitha");
        emp.setEmpId("10");
        emp.setEmpAddress(address);
        return emp;
    }
}
