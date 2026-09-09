package plantilla.Limpia.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CalculadoraController {

    @GetMapping("/sumar")
    public int sumar(@RequestParam int a, @RequestParam  int b){
        return a + b;
    }

    @GetMapping("/restar")
    public int restar(@RequestParam int a, @RequestParam  int b){
        return a - b;
    }

    @GetMapping("/dividir")
    public int dividir(@RequestParam int a, @RequestParam  int b){
        return a / b;
    }

    @GetMapping("/multiplicar")
    public int multiplicar(@RequestParam int a, @RequestParam  int b){
        return a * b;
    }
}
