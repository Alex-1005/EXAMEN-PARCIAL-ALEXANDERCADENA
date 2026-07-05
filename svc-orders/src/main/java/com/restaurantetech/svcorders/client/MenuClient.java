package com.restaurantetech.svcorders.client;

import com.restaurantetech.svcorders.dto.response.DishResponse;
import com.restaurantetech.svcorders.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class MenuClient {

    private final WebClient menuWebClient;

    public DishResponse getDishById(Long dishId) {
        return menuWebClient.get()
                .uri("/api/menu/dishes/{id}", dishId)
                .retrieve()
                .onStatus(HttpStatusCode::is4xxClientError, response -> {
                    if (response.statusCode().value() == 404) {
                        return Mono.error(new ResourceNotFoundException(
                                "El plato con id " + dishId + " no existe."));
                    }
                    return response.createException();
                })
                .bodyToMono(DishResponse.class)
                .onErrorMap(WebClientResponseException.NotFound.class, ex ->
                        new ResourceNotFoundException("El plato con id " + dishId + " no existe."))
                .block();
    }
}
