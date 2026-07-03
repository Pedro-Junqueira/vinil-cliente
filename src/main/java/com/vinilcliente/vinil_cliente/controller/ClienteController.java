package com.vinilcliente.vinil_cliente.controller;

import com.vinilcliente.vinil_cliente.model.ClienteDTO;
import com.vinilcliente.vinil_cliente.service.ClienteApiService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/clientes")
public class ClienteController {

    private final ClienteApiService clienteApiService;

    public ClienteController(ClienteApiService clienteApiService) {
        this.clienteApiService = clienteApiService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("clientes", clienteApiService.listarTodos());
        return "clientes/lista";
    }

    @GetMapping("/novo")
    public String formNovo(Model model) {
        model.addAttribute("cliente", new ClienteDTO());
        return "clientes/form";
    }

    @PostMapping("/novo")
    public String criar(@ModelAttribute ClienteDTO cliente, Model model) {
        try {
            clienteApiService.criar(cliente);
            return "redirect:/clientes";
        } catch (Exception e) {
            model.addAttribute("cliente", cliente);
            model.addAttribute("erro", "Ja existe um cliente cadastrado com esse e-mail ou CPF.");
            return "clientes/form";
        }
    }

    @GetMapping("/{id}/editar")
    public String formEditar(@PathVariable Long id, Model model) {
        model.addAttribute("cliente", clienteApiService.buscarPorId(id));
        return "clientes/form";
    }

    @PostMapping("/{id}/editar")
    public String atualizar(@PathVariable Long id, @ModelAttribute ClienteDTO cliente, Model model) {
        try {
            clienteApiService.atualizar(id, cliente);
            return "redirect:/clientes";
        } catch (Exception e) {
            model.addAttribute("cliente", cliente);
            model.addAttribute("erro", "Ja existe um cliente cadastrado com esse e-mail ou CPF.");
            return "clientes/form";
        }
    }

    @PostMapping("/{id}/deletar")
    public String deletar(@PathVariable Long id) {
        clienteApiService.deletar(id);
        return "redirect:/clientes";
    }
}
