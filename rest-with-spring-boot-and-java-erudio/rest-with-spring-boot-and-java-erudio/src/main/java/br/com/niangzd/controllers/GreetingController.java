package br.com.niangzd.controllers;

import br.com.niangzd.model.Greeting;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.atomic.AtomicLong;

@RestController
public class GreetingController {

    private static final String template =  "Hello, %s!";
    private static final String template2 = "Teste URL, %s!";
    private final AtomicLong counter = new AtomicLong();

    // http://localhost:8080/greeting?name="name"&test="test"
    @RequestMapping("/greeting")
    public Greeting greeting(
            @RequestParam(value = "name", defaultValue = "World")
            String name,
            @RequestParam(value = "test", defaultValue = "TESTE!!!")
            String test
            ) {
        return new Greeting(counter.incrementAndGet(), String.format(template, name), String.format(template2, test));
    }

}
