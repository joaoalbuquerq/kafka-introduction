package com.pedroalmeida.api;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/kafka")
public class HelloController {

    private HelloProducer helloProducer;
    public HelloController(HelloProducer helloProducer) {
        this.helloProducer = helloProducer;
    }

    @GetMapping("/hello/{name}")
    public String sayHello(@PathVariable("name") String name) {
        helloProducer.sendMessage("Olá: " + name);
        return "Ok";
    }

}

