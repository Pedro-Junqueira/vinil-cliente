package com.vinilcliente.vinil_cliente.service;

import com.vinilcliente.vinil_cliente.model.ClienteDTO;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientResponseException;

import java.util.List;

@Service
public class ClienteApiService {

    private final RestClient restClient;

    public ClienteApiService(RestClient.Builder restClientBuilder) {
        this.restClient = restClientBuilder
                .baseUrl("http://localhost:8080")
                .defaultStatusHandler(
                    HttpStatusCode::isError,
                    (request, response) -> {
                        throw new RestClientResponseException(
                            "Erro na API: " + response.getStatusCode(),
                            response.getStatusCode(),
                            response.getStatusText(),
                            response.getHeaders(),
                            null,
                            null
                        );
                    }
                )
                .build();
    }

    public List<ClienteDTO> listarTodos() {
        return restClient.get()
                .uri("/api/clientes")
                .accept(MediaType.APPLICATION_JSON)
                .retrieve()
                .body(new ParameterizedTypeReference<List<ClienteDTO>>() {});
    }

    public ClienteDTO buscarPorId(Long id) {
        return restClient.get()
                .uri("/api/clientes/{id}", id)
                .accept(MediaType.APPLICATION_JSON)
                .retrieve()
                .body(ClienteDTO.class);
    }

    public ClienteDTO criar(ClienteDTO cliente) {
        return restClient.post()
                .uri("/api/clientes")
                .contentType(MediaType.APPLICATION_JSON)
                .body(cliente)
                .retrieve()
                .body(ClienteDTO.class);
    }

    public ClienteDTO atualizar(Long id, ClienteDTO cliente) {
        return restClient.put()
                .uri("/api/clientes/{id}", id)
                .contentType(MediaType.APPLICATION_JSON)
                .body(cliente)
                .retrieve()
                .body(ClienteDTO.class);
    }

    public void deletar(Long id) {
        restClient.delete()
                .uri("/api/clientes/{id}", id)
                .retrieve()
                .toBodilessEntity();
    }
}
