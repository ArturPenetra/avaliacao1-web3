# Avaliação #1 – PRW3 – Cadastro de Alunos com JPA

Programa em Java (Maven), usando **JPA (Hibernate)** com banco **H2** para
persistência de dados de alunos, conforme o enunciado da Avaliação #1.

## Tecnologias

- Java 25
- Maven
- JPA / Hibernate ORM 7.2.3.Final
- H2 Database 2.3.232 (banco em arquivo, criado automaticamente na pasta `data/`)

## Estrutura do projeto

```
avaliacao1-jpa/
├── pom.xml
├── src/main/java/br/edu/ifsp/avaliacao1/
│   ├── Main.java                # menu principal (console)
│   ├── modelo/Aluno.java        # entidade JPA (classe obrigatória)
│   ├── dao/AlunoDao.java        # operações de persistência (CRUD)
│   └── util/JPAUtil.java        # cria o EntityManager
└── src/main/resources/META-INF/
    └── persistence.xml          # configuração da JPA (persistence-unit "avaliacao1")
```

## Como rodar

### Pela IDE (IntelliJ / Eclipse)

1. Abra a pasta `avaliacao1-jpa` como projeto Maven.
2. Deixe o Maven baixar as dependências (H2 e Hibernate).
3. Rode a classe `br.edu.ifsp.avaliacao1.Main`.

### Pela linha de comando

```bash
mvn clean compile exec:java
```

ou gerar o `.jar` executável e rodar:

```bash
mvn clean package
java -jar target/avaliacao1-jpa.jar
```

O banco de dados é criado automaticamente (arquivo `data/avaliacao1.mv.db`)
na primeira execução — não é necessário instalar nem configurar nenhum
banco de dados externo.

## Menu do programa

```
** CADASTRO DE ALUNOS **

1 - Cadastrar aluno
2 - Excluir aluno
3 - Alterar aluno
4 - Buscar aluno pelo nome
5 - Listar alunos (com status aprovação)
6 - FIM
```

Na opção **5**, cada aluno é exibido com a média das 3 notas e a situação,
seguindo a regra do enunciado:

- média abaixo de 4 → **Reprovado**
- média de 4 (inclusive) até 6 (exclusive) → **Recuperação**
- média 6 ou acima → **Aprovado**

## Sobre a entrega (conforme o slide da Avaliação #1)

- Pode ser feito em dupla (no máximo).
- Prazo: até 23:55 do dia 13/agosto.
- Envio por e-mail para `discprw3ifspcarlao@gmail.com`, com o **link do
  GitHub obrigatoriamente**. Se for dupla, colocar o nome dos dois no e-mail.
- **O projeto precisa rodar** — projetos com erro de compilação/execução
  recebem nota zero, então teste bem antes de subir para o GitHub.

### Passos sugeridos para subir ao GitHub

```bash
cd avaliacao1-jpa
git init
git add .
git commit -m "Avaliacao 1 - Cadastro de Alunos com JPA"
git branch -M main
git remote add origin <URL_DO_SEU_REPOSITORIO>
git push -u origin main
```
