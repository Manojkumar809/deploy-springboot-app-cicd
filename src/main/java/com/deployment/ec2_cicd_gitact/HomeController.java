package com.deployment.ec2_cicd_gitact;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
public class HomeController {

    @GetMapping("/")
    public String home(@RequestParam String name) {
        return "Hello " +name+ ", welcome to home page.";
    }

    @GetMapping("/home")
    public String home() {
        return "Hello, welcome to sub home page.";
    }
    
}
