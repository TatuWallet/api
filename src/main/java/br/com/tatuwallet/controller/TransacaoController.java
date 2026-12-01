package br.com.tatuwallet.controller;

import br.com.tatuwallet.dto.request.TransacaoRequest;
import br.com.tatuwallet.dto.response.TransacaoDto;
import br.com.tatuwallet.service.TransacaoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/transacoes")
public class TransacaoController {

    private final TransacaoService transacaoService;

    public TransacaoController(TransacaoService transacaoService) {
        this.transacaoService = transacaoService;
    }

    @PostMapping
    public ResponseEntity<TransacaoDto> transferir(@RequestBody @Valid TransacaoRequest dto) {
        TransacaoDto response = transacaoService.transferirEth(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}