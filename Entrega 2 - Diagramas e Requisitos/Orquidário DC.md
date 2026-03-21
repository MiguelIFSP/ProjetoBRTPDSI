# Documentação do Modelo de Dados - Sistema Orquidário

## 1. Diagrama de Classes

Abaixo está a representação estrutural das principais entidades do sistema de Gestão do Orquidário.

```mermaid
classDiagram
    class NivelAcesso {
        <<enumeration>>
        ADMINISTRADOR
        OPERADOR
    }

    class Usuario {
        +int id
        +String nome
        +String login
        +String senhaHash
        +NivelAcesso nivelAcesso
    }

    class Cliente {
        +int id
        +String nomeRazaoSocial
        +String cpfCnpj
        +String telefone
        +String email
        +String endereco
    }

    class MudaCapsula {
        +int id
        +String codigoProduto
        +String descricao
        +String colecao
        +String caminhoFotoOrigem
    }

    class Cultivo {
        +int id
        +int idMudaCapsula
        +String codigoAlfanumerico
        +Date dataEnvioLab
        +Date dataRetornoFrascos
        +int qtdEnviada
        +int frascosRetornados
        +int perdas
        +int estoqueGeral
        +int estoqueVenda
    }

    Usuario ..> NivelAcesso
    MudaCapsula "1" -- "0..*" Cultivo : gera >

```
## 2. Dicionário de Dados (Glossário de Classes)

### Classe: Usuario
* **+int id** -> Identificador único do usuário no sistema.
* **+String nome** -> Nome completo do usuário.
* **+String login** -> Nome de usuário utilizado para a autenticação no sistema.
* **+String senhaHash** -> Senha do usuário armazenada de forma criptografada (padrão SHA-256).
* **+NivelAcesso nivelAcesso** -> Define o perfil de permissões do usuário (Administrador ou Operador).

### Classe: Cliente
* **+int id** -> Identificador único do cliente no sistema.
* **+String nomeRazaoSocial** -> Nome da pessoa física ou Razão Social da empresa cliente.
* **+String cpfCnpj** -> Documento de identificação (CPF ou CNPJ) do cliente.
* **+String telefone** -> Número de telefone principal para contato com o cliente.
* **+String email** -> Endereço de e-mail do cliente.
* **+String endereco** -> Endereço completo (rua, número, bairro, cidade, CEP) do cliente.

### Classe: MudaCapsula
* **+int id** -> Identificador único da matriz/planta de origem no sistema.
* **+String codigoProduto** -> Código interno utilizado para a identificação rápida da planta.
* **+String descricao** -> Descrição detalhada sobre a planta, sua espécie ou cruzamento.
* **+String colecao** -> Nome da coleção específica à qual a planta de origem pertence.
* **+String caminhoFotoOrigem** -> Caminho do diretório ou link indicando onde a foto da planta está armazenada.

### Classe: Cultivo
* **+int id** -> Identificador único do registro do lote de cultivo no sistema.
* **+int idMudaCapsula** -> Identificador que vincula este lote de cultivo à sua planta de origem (matriz).
* **+String codigoAlfanumerico** -> Código gerado para identificação física do lote no laboratório ou na estufa.
* **+Date dataEnvioLab** -> Data de registro do envio das sementes ou cápsulas para o laboratório.
* **+Date dataRetornoFrascos** -> Data de registro do retorno dos frascos vindos do laboratório para o orquidário.
* **+int qtdEnviada** -> Quantidade inicial de cápsulas, sementes ou volume enviado ao laboratório.
* **+int frascosRetornados** -> Quantidade total de frascos que retornaram com sucesso do laboratório.
* **+int perdas** -> Quantidade de itens perdidos durante o processo (por contaminação, quebra, etc.).
* **+int estoqueGeral** -> Total geral de mudas ou frascos disponíveis na estufa referentes a este lote específico.
* **+int estoqueVenda** -> Quantidade de mudas ou frascos deste lote que está separada e disponível especificamente para venda.

