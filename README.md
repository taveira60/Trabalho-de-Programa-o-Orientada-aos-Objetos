# Trabalho-de-Programa-o-Orientada-aos-Objetos

# 🎵 Music Management System (POO)

Este projeto é uma aplicação de gestão de streaming de música desenvolvida em **Java**, focada em conceitos de Programação Orientada a Objetos. [cite_start]O sistema permite gerir um ecossistema completo de utilizadores, planos de subscrição, álbuns e um catálogo musical dinâmico[cite: 1].

## 🚀 Funcionalidades Principais

### Gestão de Catálogo e Conteúdo
* [cite_start]**Álbuns e Músicas**: Suporte para metadados detalhados como nome, artista, ano, género e contagem de reproduções[cite: 1].
* **Sistema de Letras e Notas**: Capacidade de armazenar letras de músicas e notas adicionais para cada faixa.
* **Deteção de Conteúdo Explícito**: Módulo que verifica palavras proibidas em letras de músicas através de um ficheiro externo (`explicit.txt`).

### Utilizadores e Subscrições
* **Perfis de Utilizador**: Gestão de dados pessoais (nome, email, morada) e bibliotecas privadas de playlists.
* **Planos de Subscrição**: Suporte para diferentes níveis (Free, Premium Base e Premium Top) que definem permissões específicas no sistema.
* **Histórico de Reprodução**: Registo de músicas ouvidas por tempo e frequência para gerar estatísticas de utilização.

### Motor de Playlists (`CriaPlaylists`)
O sistema oferece algoritmos inteligentes para a criação automática de listas de reprodução:
* **Random**: Seleção aleatória de músicas do catálogo geral.
* **Favoritos**: Baseada nas músicas mais reproduzidas pelo utilizador.
* **Por Género**: Filtra músicas de um estilo específico conciliando o gosto do utilizador e o catálogo.
* **Timed (Por Tempo)**: Cria uma playlist que preenche um limite de duração definido em segundos.
* **Explicit**: Focada exclusivamente em músicas identificadas com conteúdo explícito.

---

## 🏗️ Arquitetura do Sistema

O projeto utiliza uma estrutura desacoplada para garantir a robustez dos dados:

* **`Controller.java`**: O núcleo da aplicação que gere as coleções de utilizadores, músicas e álbuns, além de executar a lógica de negócio.
* **`User.java` & `Music.java`**: Classes de domínio que permitem a persistência do estado da aplicação através de `Serializable`.
* **`DataGenerator.java`**: Utilitário que popula automaticamente o sistema com 100 utilizadores e 200 álbuns para fins de teste.
* **`CheckExplicit.java`**: Classe utilitária para filtragem de letras e identificação de conteúdo sensível.

---

## 🛠️ Tecnologias e Técnicas Utilizadas

* **Java Collections & Streams**: Uso de `HashMap` para acesso rápido e `Streams/Lambdas` para processamento eficiente de dados.
* [cite_start]**Encapsulamento**: Implementação de métodos `clone()` e construtores de cópia para evitar a mutabilidade indesejada[cite: 1].
* [cite_start]**Persistência**: Uso da interface `Serializable` para guardar o estado do programa[cite: 1].

---

## 🚦 Como Executar e Inicializar Dados

Para colocar a aplicação a funcionar com os dados de teste gerados automaticamente, segue estes passos:

1. **Configuração**: Certifica-te de que o ficheiro `explicit.txt` está no diretório raiz para o funcionamento do filtro de letras.
2. **Compilação**:
   ```bash
   javac *.java
   ```
3. **Inicialização no código**:
Cria uma classe Main e utiliza o DataGenerator para popular o seu Controller
```java
public static void main(String[] args) {
    // 1. Criar o controlador central
    Controller controller = new Controller();

    // 2. Gerar 100 utilizadores, 200 álbuns e músicas automaticamente
    DataGenerator.main(controller); 

    // 3. Exemplo de utilização: Verificar estatísticas após a geração
    System.out.println("Utilizadores gerados: " + controller.getUsersList().size());
    System.out.println("Música mais ouvida: " + controller.verificaMusicaMaisOuvida());

    // Listar todos os álbuns criados
    controller.listAlbuns();
}
```

---
Este projeto foi desenvolvido no âmbito da unidade curricular de Programação Orientada aos Objetos.