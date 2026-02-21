package com.example.demo.Controllers;

import com.example.demo.Models.Cliente;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.ArrayList;
import java.util.List;  

@Controller
public class ClienteController {

    @GetMapping("/cliente")
    public String mostrarCliente(Model model) {
        Cliente cliente = new Cliente(
            "Carlos", 
            "carlos@email.com", 
            26, 
            123456789   );
        model.addAttribute("cliente", cliente);
        return "cliente"; // busca cliente.html en templates
    }
    @GetMapping("/clientes")
    public String mostrarClientes(Model model) {
        List<Cliente> clientes = new ArrayList<>();
        clientes.add(new Cliente("Carlos", "Carlos123@hotmail.yes", 26, 123456789));
        clientes.add(new Cliente("Maria", "mari@hello.com", 30, 987654321));
        model.addAttribute("clientes", clientes);
        return "ClientesM";
    }
}