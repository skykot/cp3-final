package com.fiap.cp3final;

import com.fiap.cp3final.domain.Pedido;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.*;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class PedidoControllerIT {

    @LocalServerPort
    int port;

    @Autowired
    TestRestTemplate rest;

    String base() { return "http://localhost:" + port + "/pedidos"; }

    @Test
    void fluxoCompletoCRUD() {
        Pedido novo = new Pedido("Gabriel", "Notebook", new BigDecimal("3500.00"));
        ResponseEntity<Pedido> postRes = rest.postForEntity(base(), novo, Pedido.class);
        assertThat(postRes.getStatusCode()).isEqualTo(HttpStatus.OK);
        Pedido criado = postRes.getBody();
        assertThat(criado).isNotNull();
        Long id = criado.getId();
        assertThat(id).isNotNull();

        ResponseEntity<Pedido[]> listRes = rest.getForEntity(base(), Pedido[].class);
        assertThat(listRes.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(listRes.getBody()).isNotEmpty();

        Pedido update = new Pedido("Gabriel", "Notebook Gamer", new BigDecimal("5200.00"));
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<Pedido> putEntity = new HttpEntity<>(update, headers);
        ResponseEntity<Pedido> putRes = rest.exchange(base() + "/" + id, HttpMethod.PUT, putEntity, Pedido.class);
        assertThat(putRes.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(putRes.getBody()).isNotNull();
        assertThat(putRes.getBody().getDescricao()).contains("Gamer");

        ResponseEntity<Void> delRes = rest.exchange(base() + "/" + id, HttpMethod.DELETE, HttpEntity.EMPTY, Void.class);
        assertThat(delRes.getStatusCode()).isEqualTo(HttpStatus.NO_CONTENT);
    }
}
