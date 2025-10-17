package com.estudo.feigh.interfaces;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.estudo.feigh.dtos.CepResponse;

@FeignClient(name = "cepClient", url = "https://viacep.com.br/ws/")
public interface CepClient {

    @GetMapping("{cep}/json/")
    CepResponse getCepInfo(@PathVariable("cep") String cep);
}
