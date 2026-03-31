package br.fiap.cantina;

import org.springframework.ws.server.endpoint.annotation.*;

@Endpoint
public class CantinaEndpoint {

    private static final String NAMESPACE_URI = "http://fiap.br/cantina";

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "listarProdutosRequest")
    @ResponsePayload
    public ListarProdutosResponse listarProdutos(@RequestPayload String request) {

        ListarProdutosResponse response = new ListarProdutosResponse();
        response.getProdutos().add("Coxinha");
        response.getProdutos().add("Pastel");
        response.getProdutos().add("Refrigerante");
        response.getProdutos().add("Suco");

        return response;
    }
}