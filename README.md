
# Conversor de Moedas – Projeto Java (Eclipse)

Aplicação em Java construída no **Eclipse IDE**, utilizando o console para interação com o usuário. O projeto realiza:

- Conversão de moedas para Real (BRL)
- Exibição de cotações
- Cálculo de IOF
- Gestão de um “cofrinho” contendo moedas
- Menu interativo no console

---

## Estrutura do Projeto

```
src/
 ├── Principal.java      # Classe com menu e interação via console
 ├── Cofrinho.java       # Gerencia moedas adicionadas
 ├── Moeda.java          # Classe base para moedas
 ├── Dolar.java          # Conversão USD → BRL
 ├── Euro.java           # Conversão EUR → BRL
 └── Real.java           # Representa moeda BRL
```

---

## Execução

1. Abra o **Eclipse**
2. Vá em `File → Import → Existing Java Project`
3. Selecione a pasta do projeto
4. Execute a classe principal:

```
Principal.java → Run As → Java Application
```

---

## Menu Principal

```
================= MENU =================
1 - Converter Moeda
2 - Mostrar cotação
3 - Calcular IOF
4 - Fechar programa
Escolha uma opção:
```

---

## Conversão de Moeda

O sistema solicita:

```
Informe o tipo de moeda: 1-Dólar 2-Euro 3-Real
Informe o valor em moeda:
```

E exibe o resultado convertido para BRL.

As cotações são definidas no código.

---

## Cotações (exemplo)

```
USD → BRL = 4.92
EUR → BRL = 5.38
```

---

## Cálculo de IOF

```
Informe o valor base:
IOF aplicado: 6.38%
Valor com IOF: R$ X.XX
```

---

## Cofrinho

Funcionalidades esperadas com base nas classes:

- Adicionar moedas
- Remover moedas
- Listar moedas
- Somar total em moedas
- Converter tudo para Real

---

## Comentários

O arquivo `Principal.java` contém o menu e a interação com o usuário, conforme visto na imagem:

```java
//Classe principal que contém menu de console e parte de interação com o usuário.
```

---

## Requisitos
- Java 8+
- Eclipse IDE
- Console habilitado

---

## Licença
Defina a licença desejada (ex.: MIT).

