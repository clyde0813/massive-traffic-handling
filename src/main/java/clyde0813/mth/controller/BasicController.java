package clyde0813.mth.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
public class BasicController {

    @RequestMapping("/hello")
    public String hello() {
        return "Hello World!";
    }
}
