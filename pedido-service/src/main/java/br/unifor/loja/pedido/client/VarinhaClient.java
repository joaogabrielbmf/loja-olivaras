package br.unifor.loja.pedido.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

// CAMADA DE INTEGRACAO (Camadas) / COMUNICACAO ENTRE MICROSERVICES
@Component
public class VarinhaClient {

    @Value("${varinha.service.url}")
    private String urlBase;

    private RestTemplate http = new RestTemplate();


    public VarinhaDTO buscar(Long id) {
        try {
            return http.getForObject(urlBase + "/api/varinhas/" + id, VarinhaDTO.class);
        } catch (HttpClientErrorException.NotFound e) {
            return null; // varinha nao existe
        } catch (Exception e) {
            throw new RuntimeException("varinha-service indisponível");
        }
    }

    public void baixarEstoque(Long id, int quantidade) {
        try {
            http.put(urlBase + "/api/varinhas/" + id + "/baixar/" + quantidade, null);
        } catch (Exception e) {
            throw new RuntimeException("Não foi possível baixar o estoque no varinha-service");
        }
    }
}
