package com.lojas.cliente.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.springframework.ui.ExtendedModelMap;

import com.lojas.cliente.model.Cliente;
import com.lojas.cliente.repository.ClienteRepository;

class ClienteControllerTest {

    @Test
    void doesNotSaveClienteWhenCpfIsAlreadyRegistered() {
        ClienteRepository repository = mock(ClienteRepository.class);
        Cliente cliente = new Cliente();
        cliente.setCpf("193.651.456-98");
        cliente.setEmail("novo@example.com");
        when(repository.existsByCpf(cliente.getCpf())).thenReturn(true);

        ExtendedModelMap model = new ExtendedModelMap();
        String view = new ClienteController(repository).salvar(cliente, model);

        assertEquals("cadastrarCliente", view);
        assertEquals(false, model.getAttribute("editando"));
        assertEquals(
                "Este CPF ou e-mail já está cadastrado. Confira os dados e tente novamente.",
                model.getAttribute("erro"));
        verify(repository, never()).save(any(Cliente.class));
    }
}
