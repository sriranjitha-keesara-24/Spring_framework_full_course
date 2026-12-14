
package com.google;

import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
public class CountryController {

    @GetMapping("/cities")
    public CountriesResponse getCountryDetails() {

        String url = "https://countriesnow.space/api/v0.1/countries/positions";

        RestTemplate template = new RestTemplate();

        ResponseEntity<CountriesResponse> response = template.exchange(
                url,
                HttpMethod.GET,
                null,
                CountriesResponse.class);

        return response.getBody();
    }
}
