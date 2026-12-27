package org.example;

import com.example.client.api.CountryApi;
import com.github.tomakehurst.wiremock.WireMockServer;
import com.github.tomakehurst.wiremock.client.MappingBuilder;
import com.github.tomakehurst.wiremock.core.Options;

import static com.github.tomakehurst.wiremock.client.WireMock.*;
import static com.github.tomakehurst.wiremock.core.WireMockConfiguration.options;
import static org.openapitools.mockserver.api.CountryApiMockServer.getCountryByCode200ResponseSample1;

public class WireMockServerLauncher {

    public static void main(String[] args) {
        WireMockServer wireMockServer = new WireMockServer(options()
                // .dynamicPort()
                .port(Options.DEFAULT_PORT));

        wireMockServer.start();

//        wireMockServer.stubFor(CountryApiMockServer.stubGetCountryByCode200("FRA", getCountryByCode200ResponseSample1()));
        wireMockServer.stubFor(stubGetCountryByCode200Json("FRA", getCountryByCode200ResponseSample1()));
    }

    public static MappingBuilder stubGetCountryByCode200Json(String code, String response) {
        MappingBuilder stub =
                get(urlPathTemplate(CountryApi.PATH_GET_COUNTRY_BY_CODE)).willReturn(okJson(response));

        stub = stub.withPathParam("code", equalTo(code));

        return stub;
    }

}
