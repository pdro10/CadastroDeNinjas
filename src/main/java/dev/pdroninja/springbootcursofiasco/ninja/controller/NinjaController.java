package dev.pdroninja.springbootcursofiasco.ninja.controller;


import dev.pdroninja.springbootcursofiasco.ninja.model.Ninja;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class NinjaController {

    @GetMapping("/boasvindas")
    public String boasVindas() {
        return "Essa é a minha primeira mensagem";
    }


    @PostMapping
    public List<Ninja> save() {
        return Ninja.save();
    }
}
