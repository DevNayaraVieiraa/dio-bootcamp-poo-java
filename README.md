# Abstraindo um Bootcamp Usando Orientação a Objetos em Java

Desafio de projeto do bootcamp **PcD Tech Bradesco - Java & QA Developer** da [DIO](https://www.dio.me).

Modelagem do domínio de um bootcamp aplicando os pilares da Programação Orientada a Objetos:

- **Abstração:** `Conteudo` é uma classe abstrata com o método abstrato `calcularXp()`
- **Encapsulamento:** atributos `private` com acesso por getters/setters
- **Herança:** `Curso` e `Mentoria` estendem `Conteudo`
- **Polimorfismo:** cada conteúdo calcula seu XP de forma diferente

## Estrutura

```
src/
├── Main.java
└── br/com/dio/desafio/dominio/
    ├── Conteudo.java
    ├── Curso.java
    ├── Mentoria.java
    ├── Bootcamp.java
    └── Dev.java
```

## Funcionalidades

- Criar cursos, mentorias e bootcamps
- Inscrever devs em um bootcamp
- Progredir nos conteúdos (move de inscritos para concluídos)
- Calcular o XP total de cada dev

## Como executar

```bash
cd src
javac Main.java br/com/dio/desafio/dominio/*.java
java Main
```

## Autora

Nayara Vieira — [LinkedIn](https://www.linkedin.com/in/nayaravieira-pcd/) · [GitHub](https://github.com/DevNayaraVieiraa)
