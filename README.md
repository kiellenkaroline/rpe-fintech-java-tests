
# RPE Fintech - Java (Maven) - Testes Unitários (JUnit 5)

Pequena aplicação em Java demonstrando regras de negócio para faturas/pagamentos e uma suíte de testes unitários usando **JUnit 5**.
Projeto configurado como Maven, com plugin JaCoCo para geração de relatórios de cobertura.

## Regras de negócio
- Não permitir pagamento quando o cliente estiver bloqueado.
- Aplicar juros por atraso (2% por dia) quando a data de pagamento for posterior à data de vencimento.
- Pagamentos parciais são acumulados; fatura é marcada como **PAGA** somente quando o acumulado ≥ valor devido.
- Troco retornado quando pagamento excede o valor devido.

## Como rodar
(Recomendado: ter Java 17+ e Maven instalados)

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

## Observações
- Não usei Mockito conforme solicitado; todos os testes usam somente JUnit 5.
- Para capturar um print do relatório JaCoCo, execute `mvn clean package` localmente e abra `target/site/jacoco/index.html`, então gere e envie o screenshot.
