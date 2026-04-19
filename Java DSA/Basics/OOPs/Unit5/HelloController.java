package OOPs.Unit5;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/greet")
    public String sayHello() {
        return "Hello Samir! Welcome to Spring Boot.";
    }
}