# Sistema de Análise de Logs

Sistema em Java que filtra logs de servidores para detectar ataques maliciosos e gerar relatórios organizados.

## Principais pontos trabalhados

- **Java I/O**: Uso de BufferedReader e BufferedWriter para leitura e escrita de alta performance.
- **Regex**: Filtragem avançada com Named Groups para identificar Brute Force, SQL Injection e Path Traversal.
- **Gerenciamento de Recursos**: Implementação de try-with-resources para evitar vazamentos de memória.

## Fluxo do Sistema

- **Leitura**: Extrai dados brutos de arquivos `.log`.
- **Processamento**: Converte texto em objetos LogEntry via Regex.
- **Saída**: Gera um arquivo `auditoria.txt` com as ameaças catalogadas.
