package com.example.atv5dlq.application.Services;

import org.springframework.transaction.annotation.Transactional;

import org.springframework.stereotype.Service;

import com.example.atv5dlq.application.ports.in.PedidoErroServicePort;
import com.example.atv5dlq.application.ports.out.persistence.PedidoErroRepositoryPort;
import com.example.atv5dlq.core.domain.bo.PedidoErroBO;

@Service
public class PedidoErroService implements PedidoErroServicePort{
    private final PedidoErroRepositoryPort pedidoErroRepositoryPort;

    public PedidoErroService(PedidoErroRepositoryPort pedidoErroRepositoryPort) {
        this.pedidoErroRepositoryPort = pedidoErroRepositoryPort;
    }

    @Override
    @Transactional
    public PedidoErroBO criarPedidoErro(PedidoErroBO pedidoErroBO) {
        return pedidoErroRepositoryPort.salvar(pedidoErroBO);
    }
}