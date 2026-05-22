package com.example.atv5dlq.application.ports.in;

import com.example.atv5dlq.core.domain.bo.PedidoErroBO;

public interface PedidoErroServicePort {
    PedidoErroBO criarPedidoErro(PedidoErroBO pedidoBO);
}