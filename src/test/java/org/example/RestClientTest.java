package org.example;

import com.example.client.api.CityApi;
import com.example.client.api.CountryApi;
import com.example.client.model.City;
import com.example.client.model.Country;
import com.example.client.model.PagedModelCity;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayNameGeneration;
import org.junit.jupiter.api.DisplayNameGenerator;
import org.junit.jupiter.api.Test;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.support.RestClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DisplayNameGeneration(DisplayNameGenerator.ReplaceUnderscores.class)
class RestClientTest {

    private CityApi cityApi;
    private CountryApi countryApi;

    @BeforeEach
    void setUp() {
        // see https://spring.io/blog/2025/09/23/http-service-client-enhancements
        int port = 8080;
        RestClient restClient = RestClient.builder()
                .baseUrl("http://localhost:%d/".formatted(port))
                .build();
        RestClientAdapter adapter = RestClientAdapter.create(restClient);
        HttpServiceProxyFactory factory =
                HttpServiceProxyFactory.builderFor(adapter).build();

        cityApi = factory.createClient(CityApi.class);
        countryApi = factory.createClient(CountryApi.class);
    }

    @Test
    @SuppressWarnings("all")
    void api_call_getAllCities() {
        List<City> allCities = cityApi.getAllCities();
        assertThat(allCities).isNotEmpty();
        System.out.println(allCities.size());
    }

    @Test
    @SuppressWarnings("all")
    void api_call_getCitiesByPage() {
        PagedModelCity citiesPage5 = cityApi.getAllCitiesPaginated(5, 10, null);
        assertThat(citiesPage5.getContent()).isNotEmpty();
        System.out.println(citiesPage5.getPage().getSize());
        System.out.println(citiesPage5.getContent().get(0).toString());
    }

    @Test
    @SuppressWarnings("all")
    void api_call_getAllCountries() {
        List<Country> allCountries = countryApi.getAllCountries();
        assertThat(allCountries).isNotEmpty();
        System.out.println(allCountries.size());
    }

    @Test
    void api_call_getCountryByCode() {
        Country fra = countryApi.getCountryByCode("FRA");
        assertThat(fra).isNotNull();
    }
}
