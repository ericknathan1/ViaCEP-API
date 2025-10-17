package com.estudo.feigh.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.estudo.feigh.dtos.CepResponse;
import com.estudo.feigh.interfaces.CepClient;


@RestController
@RequestMapping("/cep")
public class CepController {

    @Autowired
    private CepClient cepClient;


    @GetMapping("/endereco/{cep}")
    public ResponseEntity<CepResponse> getCep(@PathVariable("cep") String cep) {
        return ResponseEntity.ok(cepClient.getCepInfo(cep));
    }
    
}
