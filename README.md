
# RPE Fintech - Java (Maven) - Testes Unitários (JUnit 5)

Pequena aplicação Java que simula o processamento de pagamentos de faturas, com regras de negócio bem definidas e uma suíte de testes unitários automatizados desenvolvida com JUnit 5.
O projeto utiliza o Maven como gerenciador de dependências e o JaCoCo para medir a cobertura de testes.

## Sobre o projeto

Este projeto foi desenvolvido para demonstrar o uso de testes unitários automatizados em uma aplicação simples, garantindo alta cobertura das funcionalidades críticas.

O sistema representa um fluxo básico de pagamentos de faturas, com cálculo de juros por atraso e validações de status do cliente.

## Regas de negócio

1. Cliente bloqueado → não pode realizar pagamentos.
2. Juros de 2% ao dia → aplicados em caso de atraso.
3. Pagamentos parciais → são acumulados até quitar o valor total.
4. Fatura quitada → marcada como PAGA quando o total pago ≥ valor da fatura.
5. Troco → caso o pagamento exceda o valor devido, o valor excedente é retornado.

## Relatorio

![Captura de tela 2025-10-07 134726](https://github.com/user-attachments/assets/20db368d-c7cd-43dc-b18b-50352ff84b8d)



## Tecnologias utilizadas

Java 17+
JUnit 5
Maven
JaCoCo

## Como rodar
(Recomendado: ter Java 17+ e Maven instalados)

1. Clonar o repositório
git clone https://github.com/SEU_USUARIO/rpe-fintech.git
cd rpe-fintech

2. Compilar o projeto
mvn clean compile

3. Executar a aplicação (opcional, se tiver classe Main)
mvn exec:java

```bash
# executar os testes
mvn test

# gerar relatório JaCoCo (HTML)
mvn clean package
# após isso, abrir target/site/jacoco/index.html
```

## Entregáveis
- Código-fonte em `src/main/java/com/rpefintech`
- Testes em `src/test/java/com/rpefintech`
- `pom.xml` com dependência JUnit e plugin JaCoCo
- Instruções para gerar o relatório de cobertura

Autor

Kiellen Karoline
Estudante de Sistemas de Informação | Desenvolvedora Java | Entusiasta de tecnologia
📫 @kiellen.dev
