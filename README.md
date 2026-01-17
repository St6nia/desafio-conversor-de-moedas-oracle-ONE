# 🎁 Desafio Conversor de Moedas ORACLE ONE 2025

Projeto simples em **Java** de um Conversor de Moedas, suportando até *6 padrões de conversão.*  
O usuário pode escolher qual dos 6 padrões de conversão utilizar, obtendo uma conversão
atualizada entre as moedas escolhidas.

---

## 🚀 Funcionalidades

- Escolher qual conversão será realizada.
- Realizar a conversão utilizando de uma **API** para a conversão.
- Exibir a conversão das moedas escolhidas com base na cotação atual delas.
- Após a conversão, o menu inicial de conversão aparece novamente, permitindo
  o usuário converter outras moedas ou sair da aplicação.

---

## 🛠️ Tecnologias utilizadas

- **Java** → estrutura da aplicação.  
- **Gson** → biblioteca java para serializar/desserializar json em Java.
- **ExchangeRate-API** → API pública para obter a taxa de conversão de uma moeda escolhida.

---

## 📂 Estrutura de pastas

```bash
.
├── Main.java                    # Classe principal
├── Components                   # Pacote do projeto
    ├── Taxes.java               # Classe que representa a conversão
    └── ConversionRates.java     # Classe que armazena as taxas de conversão entre as moedas
