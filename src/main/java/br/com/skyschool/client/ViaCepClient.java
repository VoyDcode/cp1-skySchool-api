package br.com.skyschool.client;

import br.com.skyschool.dto.AddressDto;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;

@HttpExchange
public interface ViaCepClient {

    @GetExchange("/{cep}/json")
    AddressDto getAddress(@PathVariable("cep") String cep);
}
