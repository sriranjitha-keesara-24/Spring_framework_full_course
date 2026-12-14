// Creating the Objects instead of using the XML file by using annotations we can create the objects

import com.annotations.Student;

@Configuration
public class beansConfiguration {
    // Create the methods to implement the Bean using @Bean
    public Student getStudentDetails() {
        return Student();
    }
}
