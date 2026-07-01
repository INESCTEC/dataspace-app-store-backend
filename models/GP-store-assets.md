# Graph Pattern Visualizer & JSON Payload Reference

Este projeto processa e visualiza padrões de grafos a partir de cargas úteis (payloads) em formato JSON. O repositório contém a especificação dos dados e as estruturas lógicas necessárias para mapear nós e arestas.

## 🚀 Sobre o Projeto

O projeto nasceu da necessidade de converter dados estruturados complexos em representações visuais de grafos relacionais. Ele permite que analistas e programadores identifiquem conexões ocultas em grandes volumes de dados.

### 💰 Agradecimento de Financiamento

Este trabalho foi financiado pelo **[Nome da Entidade Financiadora, ex: Horizonte Europa / FCT]** sob o acordo de subvenção n.º **[Número do Contrato/Bolsa]**. Agradecemos o apoio contínuo ao desenvolvimento de ferramentas de código aberto para a ciência de dados.

---

## 📦 Payload JSON

Abaixo encontra-se o exemplo padrão do payload aceite pela aplicação. Este ficheiro define a estrutura de dados inicial.

```json
{
  "projectId": "graph-analysis-2026",
  "timestamp": "2026-07-01T16:54:00Z",
  "version": "1.0.0",
  "data": {
    "nodes": [
      { "id": "N1", "label": "Utilizador", "properties": { "name": "Alice" } },
      { "id": "N2", "label": "Serviço", "properties": { "type": "Autenticação" } },
      { "id": "N3", "label": "IP", "properties": { "address": "192.168.1.50" } }
    ],
    "edges": [
      { "source": "N1", "target": "N2", "relation": "ACESSA" },
      { "source": "N2", "target": "N3", "relation": "LOGADO_EM" }
    ]
  }
}
```

---

## 📊 Padrões de Grafos (Graph Patterns)

O sistema analisa o payload acima e renderiza os seguintes padrões estruturais:

### 1. Padrão Linear (Cadeia de Conexão)
Mapeia sequências diretas de dependência entre múltiplos nós.
*   **Fluxo:** `Utilizador (N1)` ➡️ `Serviço (N2)` ➡️ `IP (N3)`
*   **Aplicação:** Rastreamento de acessos e auditoria de segurança.

### 2. Padrão Estrela (Hub and Spoke)
Ocorre quando um único nó central se liga a múltiplos nós periféricos independentes.
*   **Estrutura:** Um nó central do tipo `Serviço` ligado a vários nós `IP`.
*   **Aplicação:** Identificação de servidores centrais sobrecarregados.

---

## 🛠️ Como Utilizar

1.  Instale as dependências: `npm install` ou `pip install -r requirements.txt`.
2.  Coloque o seu ficheiro JSON na pasta `/data/payload.json`.
3.  Execute o visualizador: `npm start` ou `python main.py`.
4.  Abra o navegador em `http://localhost:3000`.

