
# Documentação do Modelo de Dados - Sistema Orquidário

## 1. Diagrama de Classes

Abaixo está a representação estrutural das principais entidades do sistema, com a devida separação entre a genética (Cruzamento) e o manejo diário na estufa (Cultivo), permitindo tratos culturais tanto em plantas matrizes quanto em lotes de laboratório.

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

    class Planta {
        +int id
        +String codigoProduto
        +String nomeOuEspecie
        +String colecao
        +String caminhoFotoOrigem
    }

    class Cruzamento {
        +int id
        +int idPlantaMatriz
        +int idPlantaDoadora
        +String codigoAlfanumericoLab
        +String laboratorio
        +String nomeHibrido
        +String status
        +Date dataCruzamento
        +Date dataEnvioLab
        +Date dataRetornoFrascos
        +int qtdEnviada
        +int frascosRetornados
        +int perdas
        +int estoqueGeral
        +int estoqueVenda
        +String observacoes
    }

    class Cultivo {
        +int id
        +int idPlanta
        +int idCruzamento
        +Date dataAtividade
        +String tipoAtividade
        +String produtoAplicado
        +String observacoes
    }

    Usuario ..> NivelAcesso
    Planta "1" -- "0..*" Cruzamento : Matriz (Recebe Pólen)
    Planta "1" -- "0..*" Cruzamento : Doadora (Fornece Pólen)
    Planta "1" -- "0..*" Cultivo : Manutenção direta (Matriz)
    Cruzamento "1" -- "0..*" Cultivo : Manutenção do lote (Frascos/Mudas)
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

### Classe: Planta
* **+int id** -> Identificador único da planta no sistema (Ex: "Pedro", "Paula", "Ana Júlia").
* **+String codigoProduto** -> Código interno utilizado para a identificação rápida da planta matriz.
* **+String nomeOuEspecie** -> Nome da planta, espécie ou descrição popular.
* **+String colecao** -> Nome da coleção específica à qual a planta pertence.
* **+String caminhoFotoOrigem** -> Caminho do diretório ou link indicando onde a foto da planta está armazenada.

### Classe: Cruzamento (Genética e Laboratório)
* **+int id** -> Identificador único do registro do cruzamento.
* **+int idPlantaMatriz** -> Chave estrangeira para a Planta Matriz (a que recebe o pólen/gera a cápsula).
* **+int idPlantaDoadora** -> Chave estrangeira para a Planta Doadora (a que forneceu o pólen).
* **+String codigoAlfanumericoLab** -> Código gerado para identificação física do lote enviado ao laboratório.
* **+String laboratorio** -> Nome da instituição ou laboratório parceiro para onde o material foi enviado.
* **+String nomeHibrido** -> Nome gerado automaticamente pela concatenação do cruzamento (Ex: "Pedro x Paula").
* **+String status** -> Situação atual do cruzamento (Ex: Rascunho, Confirmado, Cancelado, No Laboratório).
* **+Date dataCruzamento** -> Data exata em que o cruzamento botânico foi realizado.
* **+Date dataEnvioLab** -> Data de envio das sementes/cápsulas para o laboratório.
* **+Date dataRetornoFrascos** -> Data de registro do retorno dos frascos vindos do laboratório.
* **+int qtdEnviada** -> Quantidade inicial de cápsulas, sementes ou volume enviado.
* **+int frascosRetornados** -> Quantidade total de frascos que retornaram com sucesso.
* **+int perdas** -> Quantidade de perdas registradas (contaminação, quebra de frascos, etc.).
* **+int estoqueGeral** -> Total geral de mudas ou frascos disponíveis referentes a este lote.
* **+int estoqueVenda** -> Quantidade separada e disponível especificamente para comercialização.
* **+String observacoes** -> Notas adicionais de texto livre sobre o processo de polinização, condições da cápsula ou detalhes do envio.

### Classe: Cultivo (Log de Manejo e Manutenção Física)
* **+int id** -> Identificador único do registro da atividade de manejo.
* **+int idPlanta** -> *(Opcional)* Chave estrangeira que vincula o manejo a uma Planta Matriz específica.
* **+int idCruzamento** -> *(Opcional)* Chave estrangeira que vincula o manejo a um lote inteiro gerado por um Cruzamento. *(Nota: O sistema deve exigir que pelo menos um dos IDs, Planta ou Cruzamento, seja preenchido).*
* **+Date dataAtividade** -> Data em que a manutenção ocorreu (Ex: Janeiro, Maio).
* **+String tipoAtividade** -> Categoria da atividade realizada (Ex: "Replante", "Adubação Foliar", "Aplicação de Defensivo").
* **+String produtoAplicado** -> Nome do defensivo, fertilizante ou produto utilizado na atividade.
* **+String observacoes** -> Notas adicionais de texto livre sobre detalhes do manejo ou reação da planta.
