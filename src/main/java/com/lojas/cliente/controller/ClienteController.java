package com.lojas.cliente.controller;

import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.server.ResponseStatusException;

import com.lojas.cliente.model.Cliente;
import com.lojas.cliente.model.NivelCliente;
import com.lojas.cliente.repository.ClienteRepository;


// Aqui fazemos os controle das informação do site. As formosas rotas Uls.
@Controller
public class ClienteController {
    private final ClienteRepository clienteRepository;

    public ClienteController(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    @GetMapping({"/", "/clientes"})
    public String inicio(Model model) {
        model.addAttribute("clientes", clienteRepository.findAll(Sort.by("nome")));
        return "index";
    }

    @GetMapping("/clientes/novo")
    public String formularioNovo(Model model) {
        prepararFormulario(model, new Cliente(), false);
        return "cadastrarCliente";
    }

    @PostMapping("/clientes")
    public String salvar(@ModelAttribute Cliente cliente, Model model) {
        if (clienteRepository.existsByCpf(cliente.getCpf())
                || clienteRepository.existsByEmail(cliente.getEmail())) {
            model.addAttribute("erro", "Este CPF ou e-mail já está cadastrado. Confira os dados e tente novamente.");
            prepararFormulario(model, cliente, false);
            return "cadastrarCliente";
        }

        clienteRepository.save(cliente);
        return "redirect:/";
    }

    @GetMapping("/clientes/{id}")
    public String detalhes(@PathVariable Long id, Model model) {
        model.addAttribute("cliente", buscarCliente(id));
        return "detalhesCliente";
    }

    @GetMapping("/clientes/{id}/editar")
    public String formularioEdicao(@PathVariable Long id, Model model) {
        prepararFormulario(model, buscarCliente(id), true);
        return "cadastrarCliente";
    }

    @PostMapping("/clientes/{id}")
    public String atualizar(@PathVariable Long id, @ModelAttribute Cliente dados, Model model) {
        Cliente cliente = buscarCliente(id);
        if (clienteRepository.existsByCpfAndIdNot(dados.getCpf(), id)
                || clienteRepository.existsByEmailAndIdNot(dados.getEmail(), id)) {
            dados.setId(id);
            model.addAttribute("erro", "Este CPF ou e-mail já está cadastrado. Confira os dados e tente novamente.");
            prepararFormulario(model, dados, true);
            return "cadastrarCliente";
        }

        cliente.setNome(dados.getNome());
        cliente.setCpf(dados.getCpf());
        cliente.setEmail(dados.getEmail());
        cliente.setTelefone(dados.getTelefone());
        cliente.setDataUltimaCompra(dados.getDataUltimaCompra());
        cliente.setNivelCliente(dados.getNivelCliente());
        clienteRepository.save(cliente);
        return "redirect:/";
    }

    @PostMapping("/clientes/{id}/excluir")
    public String excluir(@PathVariable Long id) {
        clienteRepository.delete(buscarCliente(id));
        return "redirect:/";
    }

    private void prepararFormulario(Model model, Cliente cliente, boolean editando) {
        model.addAttribute("cliente", cliente);
        model.addAttribute("niveis", NivelCliente.values());
        model.addAttribute("editando", editando); //receberar o cadastro do cliente ao salvar
    }

    private Cliente buscarCliente(Long id) {
        return clienteRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Cliente não encontrado"));
    }
}