# Herança e Polimorfismo em Java

Projeto de estudo (IntelliJ IDEA) baseado no capítulo **"Herança e polimorfismo"** do curso *Programação Orientada a Objetos com Java* (Prof. Dr. Nelio Alves – educandoweb.com.br).

O projeto reúne as demonstrações das aulas e os exercícios do capítulo (resolvidos e de fixação), cada um em seu próprio pacote, com uma classe `Program` executável.

---

## Sumário

1. [Como abrir e executar](#como-abrir-e-executar)
2. [Estrutura do projeto](#estrutura-do-projeto)
3. [Herança](#1-herança)
4. [Modificador `protected`](#2-modificador-de-acesso-protected)
5. [Upcasting e downcasting](#3-upcasting-e-downcasting)
6. [Sobreposição, `super` e `@Override`](#4-sobreposição-palavra-super-e-anotação-override)
7. [Classes e métodos `final`](#5-classes-e-métodos-final)
8. [Polimorfismo](#6-polimorfismo)
9. [Classes abstratas](#7-classes-abstratas)
10. [Métodos abstratos](#8-métodos-abstratos)
11. [Exercícios](#exercícios)
12. [Resumo rápido](#resumo-rápido)

---

## Como abrir e executar

1. No IntelliJ IDEA: **File → Open…** e selecione a pasta `heranca-polimorfismo`.
2. Se o IntelliJ pedir, configure um JDK em **File → Project Structure → Project → SDK** (JDK 17 ou superior).
3. Abra a classe `Program` do pacote desejado e clique em ▶ **Run** (ou `Shift + F10`).

| Pacote          | Classe principal                     | Assunto                                                     |
|-----------------|--------------------------------------|-------------------------------------------------------------|
| `contas`        | `contas.application.Program`         | Herança, upcasting/downcasting, `@Override`, `super`, `final`, polimorfismo |
| `funcionarios`  | `funcionarios.application.Program`   | Exercício resolvido – funcionários próprios e terceirizados |
| `produtos`      | `produtos.application.Program`       | Exercício de fixação – etiquetas de preço                   |
| `figuras`       | `figuras.application.Program`        | Exercício resolvido – classes e métodos abstratos           |
| `impostos`      | `impostos.application.Program`       | Exercício de fixação – imposto de pessoa física/jurídica    |

Pela linha de comando (opcional):

```bash
javac -d out $(find src -name "*.java")
java -cp out contas.application.Program
```

---

## Estrutura do projeto

```
heranca-polimorfismo/
├── .idea/                         # configuração do IntelliJ
├── heranca-polimorfismo.iml       # módulo do IntelliJ
├── README.md
└── src/
    ├── contas/
    │   ├── application/Program.java
    │   └── entities/
    │       ├── Account.java
    │       ├── BusinessAccount.java
    │       └── SavingsAccount.java
    ├── funcionarios/
    │   ├── application/Program.java
    │   └── entities/
    │       ├── Employee.java
    │       └── OutsourcedEmployee.java
    ├── produtos/
    │   ├── application/Program.java
    │   └── entities/
    │       ├── Product.java
    │       ├── ImportedProduct.java
    │       └── UsedProduct.java
    ├── figuras/
    │   ├── application/Program.java
    │   └── entities/
    │       ├── enums/Color.java
    │       ├── Shape.java        (abstrata)
    │       ├── Rectangle.java
    │       └── Circle.java
    └── impostos/
        ├── application/Program.java
        └── entities/
            ├── TaxPayer.java     (abstrata)
            ├── Individual.java
            └── Company.java
```

---

## 1. Herança

**Herança** é um tipo de associação que permite que uma classe **herde todos os dados e comportamentos** de outra.

```java
class A extends B
```

**Vantagens:**
- **Reuso** de atributos e métodos (dados e comportamento);
- Base para o **polimorfismo**.

**Definições importantes:**

| Termo | Significado |
|---|---|
| Relação **"é-um"** | `BusinessAccount` *é uma* `Account` |
| Generalização / especialização | A superclasse é a forma genérica; a subclasse é a especializada |
| Superclasse (classe base) / subclasse (classe derivada) | `Account` / `BusinessAccount` |
| Herança / extensão | Em Java, herdar = `extends` |

> ⚠️ Herança é uma associação **entre classes**, e não entre objetos.

**Exemplo:** um banco tem uma conta comum e uma conta para empresas. A conta empresarial tem tudo o que a conta comum tem, **mais** um limite de empréstimo e a operação de realizar empréstimo.

```
        Account
   - number : Integer
   - holder : String
   # balance : Double
   + withdraw(amount)
   + deposit(amount)
            ▲
            │ extends
     BusinessAccount
   - loanLimit : Double
   + loan(amount)
```

```java
public class BusinessAccount extends Account {
    private Double loanLimit;

    public BusinessAccount(Integer number, String holder, Double balance, Double loanLimit) {
        super(number, holder, balance);   // chama o construtor da superclasse
        this.loanLimit = loanLimit;
    }

    public void loan(double amount) { ... }
}
```

---

## 2. Modificador de acesso `protected`

Suponha que, para realizar um empréstimo, seja descontada uma taxa de 10.0:

```java
public void loan(double amount) {
    if (amount <= loanLimit) {
        balance += amount - 10.0;   // ❌ erro se balance for private em Account
    }
}
```

Se `balance` for `private` na superclasse, a subclasse **não consegue acessá-lo**. A solução é declará-lo como `protected`, que permite acesso pelas **subclasses** (e pelas classes do mesmo pacote).

```java
protected Double balance;
```

| Modificador | Mesma classe | Mesmo pacote | Subclasse | Qualquer lugar |
|---|:-:|:-:|:-:|:-:|
| `private`   | ✅ | ❌ | ❌ | ❌ |
| (padrão)    | ✅ | ✅ | ❌* | ❌ |
| `protected` | ✅ | ✅ | ✅ | ❌ |
| `public`    | ✅ | ✅ | ✅ | ✅ |

\* somente se a subclasse estiver no mesmo pacote.

---

## 3. Upcasting e downcasting

### Upcasting
- Casting da **subclasse para a superclasse**.
- É **automático** (sempre seguro, pois toda subclasse "é uma" superclasse).
- Uso comum: **polimorfismo**.

```java
BusinessAccount bacc = new BusinessAccount(1002, "Maria", 0.0, 500.0);

Account acc1 = bacc;
Account acc2 = new BusinessAccount(1003, "Bob", 0.0, 200.0);
Account acc3 = new SavingsAccount(1004, "Anna", 0.0, 0.01);
```

### Downcasting
- Casting da **superclasse para a subclasse**.
- Exige **cast explícito** e pode falhar em tempo de execução (`ClassCastException`).
- Use **`instanceof`** para testar o tipo antes.
- Uso comum: métodos que recebem parâmetros genéricos (ex.: `equals`).

```java
BusinessAccount acc4 = (BusinessAccount) acc2;
acc4.loan(100.0);

// BusinessAccount acc5 = (BusinessAccount) acc3;  // compila, mas explode: acc3 é SavingsAccount!

if (acc3 instanceof BusinessAccount) {
    BusinessAccount acc5 = (BusinessAccount) acc3;
    acc5.loan(200.0);
    System.out.println("Loan!");
}
if (acc3 instanceof SavingsAccount) {
    SavingsAccount acc5 = (SavingsAccount) acc3;
    acc5.updateBalance();
    System.out.println("Update!");
}
```

> 💡 Desde o Java 16 também existe o *pattern matching*: `if (acc3 instanceof SavingsAccount sa) { sa.updateBalance(); }`

---

## 4. Sobreposição, palavra `super` e anotação `@Override`

### Sobreposição (sobrescrita / *override*)
É a **reimplementação, na subclasse, de um método da superclasse**, com a mesma assinatura.

É fortemente recomendável usar a anotação **`@Override`**:
- facilita a leitura e a compreensão do código;
- avisa ao compilador, que acusa erro se o método não sobrescrever nada (boa prática).

**Exemplo:** o saque tem taxa de 5.0, mas a conta poupança não deve pagar essa taxa.

```java
// Account
public void withdraw(double amount) {
    balance -= amount + 5.0;
}

// SavingsAccount
@Override
public void withdraw(double amount) {
    balance -= amount;
}
```

### Palavra `super`
Permite chamar a **implementação da superclasse**.

**Exemplo:** em `BusinessAccount`, o saque é feito normalmente pela superclasse e desconta mais 2.0.

```java
@Override
public void withdraw(double amount) {
    super.withdraw(amount);   // amount + 5.0
    balance -= 2.0;           // + 2.0
}
```

### `super` em construtores
Também é usado para reaproveitar o construtor da superclasse — e deve ser a **primeira instrução** do construtor:

```java
public BusinessAccount(Integer number, String holder, Double balance, Double loanLimit) {
    super(number, holder, balance);
    this.loanLimit = loanLimit;
}
```

**Resultado de um saque de 200.00 com saldo de 1000.00:**

| Classe | Regra | Saldo final |
|---|---|---|
| `Account` | `amount + 5.0` | 795.00 |
| `SavingsAccount` | `amount` | 800.00 |
| `BusinessAccount` | `super` (+5.0) e mais 2.0 | 793.00 |

---

## 5. Classes e métodos `final`

Palavra-chave: **`final`**

| Onde | Efeito |
|---|---|
| Classe | Impede que a classe seja **herdada** |
| Método | Impede que o método seja **sobreposto** |

```java
public final class SavingsAccount extends Account { ... }   // ninguém herda de SavingsAccount

@Override
public final void withdraw(double amount) {                 // ninguém sobrescreve este withdraw
    balance -= amount;
}
```

**Pra quê?**
- **Segurança:** dependendo das regras de negócio, pode ser desejável garantir que uma classe não seja herdada ou que um método não seja sobreposto.
  - Geralmente convém usar `final` em métodos **já sobrepostos**, pois sobreposições múltiplas podem ser uma porta de entrada para inconsistências.
- **Performance:** atributos de tipo de uma classe `final` são analisados de forma mais rápida em tempo de execução.
- Exemplo clássico: **`String`** é uma classe `final`.

---

## 6. Polimorfismo

**Pilares da POO:** Encapsulamento · Herança · **Polimorfismo**

> Polimorfismo é o recurso que permite que variáveis de um mesmo tipo mais genérico apontem para objetos de tipos específicos diferentes, tendo assim **comportamentos diferentes conforme cada tipo específico**.

```java
Account x = new Account(1020, "Alex", 1000.0);
Account y = new SavingsAccount(1023, "Maria", 1000.0, 0.01);

x.withdraw(50.0);   // Account.withdraw        → saldo 945.00
y.withdraw(50.0);   // SavingsAccount.withdraw → saldo 950.00
```

**Na memória:**

```
   Stack              Heap
  ┌─────┐       ┌──────────────────────────────┐
  │  x ─┼──────►│ Account: 1020 Alex 1000.0    │
  │  y ─┼──────►│ SavingsAccount: 1023 Maria   │
  └─────┘       │          1000.0 0.01         │
                └──────────────────────────────┘
```

**Importante entender:**
- A associação do tipo específico com o tipo genérico é feita **em tempo de execução** (upcasting).
- O compilador **não sabe** para qual tipo específico a chamada de `withdraw` está sendo feita — ele só sabe que `x` e `y` são do tipo `Account`. Quem decide qual versão executar é a JVM, olhando o objeto real (*ligação dinâmica*).

---

## 7. Classes abstratas

- São classes que **não podem ser instanciadas**.
- É uma forma de garantir **herança total**: só as subclasses não abstratas podem ser instanciadas, nunca a superclasse abstrata.
- Notação UML: nome em *itálico*.

**Exemplo:** num banco onde só existem conta poupança e conta empresarial (não existe conta comum), basta tornar `Account` abstrata:

```java
public abstract class Account { ... }

// Account acc = new Account(...);  // ❌ erro de compilação
```

**Questionamento:** se `Account` não pode ser instanciada, por que não criar só `SavingsAccount` e `BusinessAccount`?

**Resposta:**
- **Reuso** dos dados e comportamentos comuns;
- **Polimorfismo:** a superclasse genérica permite tratar todos os tipos de conta de forma fácil e uniforme — por exemplo, colocar todos em uma mesma coleção:

```java
List<Account> list = new ArrayList<>();
list.add(new SavingsAccount(1001, "Alex", 500.0, 0.01));
list.add(new BusinessAccount(1002, "Maria", 1000.0, 400.0));

// Totalizar o saldo de todas as contas
double sum = 0.0;
for (Account acc : list) sum += acc.getBalance();

// Depositar 10.00 em todas as contas
for (Account acc : list) acc.deposit(10.0);
```

> Neste projeto a classe `Account` do pacote `contas` **não** é abstrata, para que as demonstrações de upcasting e polimorfismo (que instanciam `Account`) funcionem. O conceito de classe abstrata é praticado nos pacotes `figuras` e `impostos`.

---

## 8. Métodos abstratos

- São métodos **sem implementação** (sem corpo).
- São necessários quando a classe é **genérica demais** para conter a implementação.
- Se uma classe tiver **pelo menos um método abstrato**, ela **também deve ser abstrata**.
- Toda subclasse concreta é **obrigada** a implementar os métodos abstratos herdados.
- Notação UML: *itálico*.

```java
public abstract class Shape {
    private Color color;
    public abstract double area();   // como calcular a área de uma "forma" genérica? Não dá!
}

public class Rectangle extends Shape {
    @Override
    public double area() { return width * height; }
}

public class Circle extends Shape {
    @Override
    public double area() { return Math.PI * radius * radius; }
}
```

---

## Exercícios

### Funcionários (exercício resolvido) — pacote `funcionarios`

Funcionários têm nome, horas trabalhadas e valor por hora. Terceirizados têm ainda uma despesa adicional e recebem bônus de **110%** dessa despesa.

```
Employee                      OutsourcedEmployee  (extends Employee)
- name, hours, valuePerHour   - additionalCharge
+ payment()                   + payment()  →  super.payment() + additionalCharge * 1.1
```

```
Enter the number of employees: 3
Employee #1 data:
Outsourced (y/n)? n
Name: Alex
Hours: 50
Value per hour: 20.00
Employee #2 data:
Outsourced (y/n)? y
Name: Bob
Hours: 100
Value per hour: 15.00
Additional charge: 200.00
Employee #3 data:
Outsourced (y/n)? n
Name: Maria
Hours: 60
Value per hour: 20.00

PAYMENTS:
Alex - $ 1000.00
Bob - $ 1720.00
Maria - $ 1200.00
```

### Produtos (exercício de fixação) — pacote `produtos`

Todo produto tem nome e preço. Importados têm taxa de alfândega (somada ao preço final); usados têm data de fabricação. Cada tipo monta sua própria etiqueta sobrescrevendo `priceTag()`.

```
Enter the number of products: 3
Product #1 data:
Common, used or imported (c/u/i)? i
Name: Tablet
Price: 260.00
Customs fee: 20.00
Product #2 data:
Common, used or imported (c/u/i)? c
Name: Notebook
Price: 1100.00
Product #3 data:
Common, used or imported (c/u/i)? u
Name: Iphone
Price: 400.00
Manufacture date (DD/MM/YYYY): 15/03/2017

PRICE TAGS:
Tablet $ 280.00 (Customs fee: $ 20.00)
Notebook $ 1100.00
Iphone (used) $ 400.00 (Manufacture date: 15/03/2017)
```

### Figuras (exercício resolvido) — pacote `figuras`

`Shape` é abstrata com o método abstrato `area()`; `Rectangle` e `Circle` o implementam.

```
Enter the number of shapes: 2
Shape #1 data:
Rectangle or Circle (r/c)? r
Color (BLACK/BLUE/RED): BLACK
Width: 4.0
Height: 5.0
Shape #2 data:
Rectangle or Circle (r/c)? c
Color (BLACK/BLUE/RED): RED
Radius: 3.0

SHAPE AREAS:
20.00
28.27
```

### Contribuintes (exercício de fixação) — pacote `impostos`

`TaxPayer` é abstrata com o método abstrato `tax()`.

| Tipo | Regra |
|---|---|
| **Pessoa física** (`Individual`) | Renda < 20000.00 → 15%; renda ≥ 20000.00 → 25%. Abate 50% dos gastos com saúde. Ex.: `(50000 × 25%) − (2000 × 50%) = 11500.00` |
| **Pessoa jurídica** (`Company`) | 16% de imposto; se tiver **mais de 10** funcionários → 14%. Ex.: `400000 × 14% = 56000.00` |

```
Enter the number of tax payers: 3
Tax payer #1 data:
Individual or company (i/c)? i
Name: Alex
Anual income: 50000.00
Health expenditures: 2000.00
Tax payer #2 data:
Individual or company (i/c)? c
Name: SoftTech
Anual income: 400000.00
Number of employees: 25
Tax payer #3 data:
Individual or company (i/c)? i
Name: Bob
Anual income: 120000.00
Health expenditures: 1000.00

TAXES PAID:
Alex: $ 11500.00
SoftTech: $ 56000.00
Bob: $ 29500.00

TOTAL TAXES: $ 97000.00
```

---

## Resumo rápido

| Conceito | Palavra-chave / recurso | Ideia central |
|---|---|---|
| Herança | `extends` | Subclasse herda dados e comportamento ("é-um") |
| Acesso para subclasses | `protected` | Subclasse acessa membros da superclasse |
| Upcasting | automático | Subclasse → superclasse |
| Downcasting | `(Tipo)` + `instanceof` | Superclasse → subclasse, com verificação |
| Sobreposição | `@Override` | Subclasse reimplementa método da superclasse |
| Chamar a superclasse | `super` / `super(...)` | Reaproveita método ou construtor da superclasse |
| Impedir herança/sobreposição | `final` | Segurança e performance |
| Polimorfismo | — | Mesmo tipo genérico, comportamentos diferentes em tempo de execução |
| Classe abstrata | `abstract class` | Não pode ser instanciada |
| Método abstrato | `abstract` (sem corpo) | Subclasses concretas são obrigadas a implementar |

---

### Repositórios originais do curso

- inheritance1-java · inheritance2-java · inheritance3-java · inheritance4-java
- inheritance5-java · inheritance6-java · inheritance7-java · inheritance8-java

em https://github.com/acenelio
