package javafirstproject.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/demo/apis")
public class DemoController {
    @GetMapping("/demo1")
    public String getDemo(){
        System.out.println("this is our first demp api");
        return "this is our first demo API";
    }
    @GetMapping("/demo2")
    public String  getDemo2(){
        System.out.println("this is our second demo api");
        return "this is our first demo API";
    }

}
