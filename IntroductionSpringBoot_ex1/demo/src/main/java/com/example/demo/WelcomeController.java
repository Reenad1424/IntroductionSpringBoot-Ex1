package com.example.demo;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.ArrayList;
import java.util.List;

@RestController
public class WelcomeController {

    @GetMapping("/name")
    public String name() {
        return "My name is Reenad Almadhi";
    }

    @GetMapping("/age")
    public String age() {
        return "My age is 22";
    }

    @GetMapping("/check/status")
    public String status() {
        return "Everything OK";
    }

    @GetMapping("/health")
    public String health() {
        return "Server health is up and running";
    }

    @GetMapping("/names")
    public List<String> names() {
        ArrayList<String> names =new ArrayList<>();
        names.add("Reenad");
        names.add("Raneem");
        names.add("Reema");

        return names;
    }
}







