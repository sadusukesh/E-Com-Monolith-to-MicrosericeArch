package com.cartservice.cartservice;



import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientResponseException;

import java.util.Optional;

@RequiredArgsConstructor
@Component
public class ProductClient {
    private final RestClient productRestClient;

    public Optional<ProductClientResponse> getProductById(Long productId) {
        try {
            ProductClientResponse response = productRestClient.get()
                    .uri("/api/products/{id}", productId)
                    .retrieve()
                    .body(ProductClientResponse.class);
            return Optional.ofNullable(response);
        } catch (RestClientResponseException e) {
            if (e.getStatusCode() == HttpStatus.NOT_FOUND) {
                return Optional.empty();
            }
            throw e;
        }
    }

    public boolean reduceStock(Long productid, int quantity) {
        try {
            productRestClient.put()
                    .uri(uriBuilder -> uriBuilder
                            .path("/api/products/{id}/reduce-stock")
                            .queryParam("quantity", quantity)
                            .build(productid))
                    .retrieve()
                    .toBodilessEntity();
            return true;
        } catch (RestClientResponseException ex) {
            if (ex.getStatusCode() == HttpStatus.BAD_REQUEST || ex.getStatusCode() == HttpStatus.NOT_FOUND) {
                return false;
            }
            throw ex;
        }


    }
}
