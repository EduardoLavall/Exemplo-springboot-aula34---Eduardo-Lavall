package br.edu.ufn.aula34;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ExercicioController {

    @GetMapping("/nome")
    public String nome() {
        return "Joao da Silva";
    }

    @GetMapping("/cpf")
    public String cpf() {
        return "123.456.789-00";
    }

    @GetMapping("/endereco")
    public String endereco() {
        return "Joao da Silva - Rua das Flores, 123";
    }

    @GetMapping("/soma")
    public String soma(@RequestParam int a, @RequestParam int b) {
        return "Resultado: " + (a + b);
    }
}
