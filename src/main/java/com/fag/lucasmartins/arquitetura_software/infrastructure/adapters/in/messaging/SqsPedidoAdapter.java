package com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.messaging;

import org.springframework.stereotype.Component;

import com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.messaging.dto.PedidoEventDto;

import io.awspring.cloud.sqs.annotation.SqsListener;

@Component
public class SqsPedidoAdapter {

    // Se o seu serviço tiver outro nome (ex: PessoaService), mude aqui!
    // private final PedidoService pedidoService; 

    // public SqsPedidoAdapter(PedidoService pedidoService) {
    //    this.pedidoService = pedidoService;
    // }

    @SqsListener("${queue.order-events}")
    public void listen(PedidoEventDto dto) {
        
        System.out.println("==========================================");
        System.out.println("====== MENSAGEM RECEBIDA DA AWS SQS ======");
        System.out.println("Cliente ID: " + dto.getCustomerId());
        System.out.println("Origem: " + dto.getOrigin());
        System.out.println("Data: " + dto.getOccurredAt());
        System.out.println("==========================================");

        // Aqui você chamaria o seu Service para salvar no banco.
        // Exemplo: pedidoService.salvar(dto);
        
        System.out.println("====== PEDIDO PROCESSADO COM SUCESSO =====");
    }
}