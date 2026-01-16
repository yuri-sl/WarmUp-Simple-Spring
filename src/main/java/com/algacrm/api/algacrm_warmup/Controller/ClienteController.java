package com.algacrm.api.algacrm_warmup.Controller;

import com.algacrm.api.algacrm_warmup.Model.Cliente;
import com.algacrm.api.algacrm_warmup.Repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cliente")
public class ClienteController {

    @Autowired
    private ClienteRepository clienteRepository;

    @GetMapping("/health")
    @ResponseStatus(HttpStatus.OK)
    public String verifyHealth(){
        return "It's working";
    }

    @GetMapping
    public List<Cliente> getAllClientes(){
        return clienteRepository.findAll();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Cliente addNovoCliente(@RequestBody Cliente dados){
        return clienteRepository.save(dados);
    }

}
