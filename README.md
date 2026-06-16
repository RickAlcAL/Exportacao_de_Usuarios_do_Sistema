# Exportação de Usuários do Sistema - Java I/O Avançado

Este módulo foi desenvolvido em Java para automatizar o processamento e a exportação segmentada de usuários do sistema. Ele faz a varredura de um arquivo bruto de entrada, valida a integridade das linhas e faz a triagem das contas de forma automatizada, aplicando conceitos avançados de Orientação a Objetos (POO) e alta performance em manipulação de arquivos de texto.

## 🚀 Tecnologias e Conceitos Chave

* **Java 25** (Arquitetura robusta utilizando fluxos de buffers).
* **Estrutura POO Avançada:** Utilização de herança em cascata e polimorfismo para tipificar de forma flexível os diferentes tipos de usuários encontrados.
* **Manipulação de Arquivos por Buffer:** Implementação exclusiva de `BufferedReader` e `BufferedWriter` para ler e escrever no disco, mitigando gargalos de memória comuns em arquivos grandes.
* **Resiliência a Erros:** Skip inteligente de linhas em branco (`linha.isEmpty()`) e desvio de fluxo para logs de auditoria sempre que caracteres inválidos quebram o padrão esperado.

## 📦 Fluxo de Execução

O core do sistema varre o arquivo `entrada_inventario.txt` operando sob a seguinte lógica estrutural:

1.  **Identificação por Prefixo:** O sistema limpa as extremidades da string (`.trim()`) e confere se a linha pertence ao escopo de usuários válidos (utilizando tags como identificadores).
2.  **Mapeamento por Array:** O delimitador de ponto e vírgula (`;`) é usado pelo `.split()` para fatiar o registro bruto em dados de cadastro tratáveis.
3.  **Persistência em Append:** Cada categoria limpa é enviada para seu respectivo arquivo físico através do buffer ativo, preservando gravações antigas sem corromper ou apagar dados preexistentes.
4.  **Módulo de Auditoria (Logs):** Falhas de formatação ou dados desconhecidos são gravados em tempo de execução no `log_erros.txt`, notificando os Enums de exceção.

## 📁 Estrutura do Ecossistema de Arquivos

* `entrada_inventario.txt` -> Massa de dados bruta fornecida pelo sistema.
* `relatorio_valido_equipamentos.txt` -> Exportação higienizada de dados periféricos.
* `relatorio_valido_componentes.txt` -> Exportação higienizada de dados de computadores/servidores.
* `log_erros.txt` -> Rastreabilidade de falhas e payloads defeituosos ignorados durante a triagem.

## 🛠️ Instalação e Execução

1. Certifique-se de manter o diretório local `C:\Users\ADM\Teste\` configurado e com permissões de escrita habilitadas no Windows.
2. Insira a carga de dados no arquivo de entrada principal.
3. Chame o inicializador do leitor no método `main`:

```java
Computador exportador = new Computador();
exportador.leitorTXT(); // Realiza a higienização e exportação
exportador.lendoArquivoX(); // Opcional: Renderiza o relatório de auditoria direto no console
