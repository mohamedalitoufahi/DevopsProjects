package tutorial.backedfordevopstesting.controllers;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController()
public class APIv1 {
    @GetMapping
    public String hello() {
        return "Hello World";
    }

}
