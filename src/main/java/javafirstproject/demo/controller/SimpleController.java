package javafirstproject.demo.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/simple/apis")
public class SimpleController {
    public String getSimple()
    {
        System.out.print("get the result simple");
        return "simple";
    }
}
