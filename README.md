DLQ Auditor Service
Este projeto foi desenvolvido como atividade da disciplina de Arquitetura de Software, pertencente ao 5º período do curso de Engenharia de Software da Faculdade Assis Gurgacz - FAG.

Objetivo

O objetivo do projeto é desenvolver um serviço responsável por consumir mensagens com falha presentes na fila DLQ (Dead Letter Queue) do serviço SQS da Amazon Web Services.

Após o consumo da mensagem, o sistema realiza uma triagem para classificar a severidade do erro com base na quantidade total de itens do pedido. Em seguida, as informações são persistidas em um banco de dados de auditoria, permitindo futuras consultas, rastreabilidade e análises operacionais.

Arquitetura Escolhida

A arquitetura adotada para o desenvolvimento da aplicação foi a Arquitetura Hexagonal.

Essa abordagem foi escolhida devido à sua modularidade, baixo acoplamento e alta flexibilidade, permitindo que serviços externos sejam substituídos sem impactar diretamente as regras de negócio da aplicação.

Com a Arquitetura Hexagonal, o núcleo do sistema permanece independente de tecnologias específicas, facilitando manutenção, testes e futuras evoluções da infraestrutura quando comparada a arquiteturas tradicionais, como MVC e Layered Architecture.

Além disso, essa arquitetura possibilita:

implementação de mecanismos de backup e redundância;
substituição do banco de dados sem alteração da regra de negócio;
troca do serviço de mensageria;
criação de novos métodos de entrada e saída de dados;
maior facilidade para testes unitários e integração;
separação clara entre domínio, aplicação e infraestrutura.