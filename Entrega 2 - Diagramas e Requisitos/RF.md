# Sistema de Gestão de Orquidário

## Requisitos Funcionais do Sistema

### 1. Autenticação de Usuários

**RF01 – Autenticação de usuário**  
O sistema deve permitir que usuários autenticados acessem o sistema utilizando e-mail e senha.

**RF02 – Cadastro de usuários**  
O sistema deve permitir o cadastro de novos usuários informando nome, e-mail, senha e nível de acesso.

**RF03 – Controle de níveis de acesso**  
O sistema deve permitir a definição de níveis de acesso para os usuários, sendo eles:
- Administrador
- Operador

**RF04 – Recuperação de senha**  
O sistema deve permitir que o usuário solicite a redefinição de senha através do e-mail cadastrado.

**RF05 – Logout do sistema**  
O sistema deve permitir que o usuário encerre sua sessão de uso.

---

# 2. Tela Inicial / Navegação

**RF06 – Dashboard do sistema**  
O sistema deve apresentar uma tela inicial contendo o menu de navegação para os módulos:

- Sementes
- Clientes
- Cultivo
- Relatórios

---

# 3. Cadastro de Clientes

**RF07 – Cadastro de clientes**  
O sistema deve permitir o cadastro de clientes informando:

- Nome ou Razão Social  
- CPF ou CNPJ  
- Telefone  
- E-mail  
- Cidade  
- Estado  
- Data de cadastro  
- Status (Ativo ou Inativo)

**RF08 – Edição de clientes**  
O sistema deve permitir a edição das informações de clientes cadastrados.

**RF09 – Exclusão de clientes**  
O sistema deve permitir a exclusão de clientes cadastrados.

**RF10 – Listagem de clientes**  
O sistema deve exibir uma lista com todos os clientes cadastrados.

---

# 4. Cadastro de Sementes / Cápsulas

**RF11 – Cadastro de sementes ou cápsulas**  
O sistema deve permitir o cadastro de sementes ou cápsulas informando:

- Código identificador  
- Espécie  
- Descrição  
- Coleção  
- Fotos da planta de origem

**RF12 – Edição de sementes ou cápsulas**  
O sistema deve permitir a edição dos dados cadastrados.

**RF13 – Exclusão de sementes ou cápsulas**  
O sistema deve permitir a exclusão de registros.

---

# 5. Controle de Cultivo

**RF14 – Cadastro de cultivo**  
O sistema deve permitir o cadastro de novos cultivos contendo:

- Código identificador do cultivo  
- Espécie da planta  
- Quantidade de cápsulas enviadas  
- Data de envio ao laboratório  

**RF15 – Registro de retorno do laboratório**  
O sistema deve permitir registrar o retorno de frascos provenientes do laboratório para cada cultivo cadastrado.

**RF16 – Registro de perdas**  
O sistema deve permitir registrar a quantidade de perdas ocorridas durante o processo de cultivo.

**RF17 – Controle de estoque do cultivo**  
O sistema deve manter o controle de estoque relacionado ao cultivo, contendo:

- Quantidade total em estoque (estoque geral)
- Quantidade disponível para venda

**RF18 – Listagem de cultivos**  
O sistema deve apresentar uma listagem de cultivos contendo:

- Código do cultivo  
- Espécie  
- Quantidade de cápsulas enviadas  
- Data de envio ao laboratório  
- Quantidade de frascos retornados  
- Quantidade de perdas  
- Estoque geral  
- Estoque para venda  

**RF19 – Pesquisa de cultivos**  
O sistema deve permitir pesquisar cultivos utilizando:

- Código alfanumérico
- Espécie
- Local de cultivo

**RF20 – Visualização de detalhes**  
O sistema deve permitir visualizar os detalhes completos de um cultivo cadastrado.

**RF21 – Edição de cultivo**  
O sistema deve permitir editar as informações de cultivos cadastrados.

**RF22 – Exclusão de cultivo**  
O sistema deve permitir excluir registros de cultivos cadastrados.

---

# 6. Relatórios

**RF23 – Relatório de envio ao laboratório**  
O sistema deve permitir gerar relatórios de envios para laboratório filtrados por período.

**RF24 – Relatório de estoque**  
O sistema deve permitir gerar relatórios contendo a quantidade atual de estoque.

**RF25 – Relatório de clientes**  
O sistema deve permitir gerar relatórios com a listagem de clientes cadastrados.

---

# 7. Registro de Cruzamentos Genéticos

**RF26 – Registro de cruzamento entre plantas**

O sistema deve permitir registrar cruzamentos genéticos entre duas plantas do orquidário, definindo uma planta matriz e uma planta doadora de pólen.

---

**RF27 – Seleção da planta matriz**

O sistema deve permitir selecionar uma planta cadastrada no sistema como **planta matriz**, responsável por receber o pólen e produzir a cápsula.

---

**RF28 – Seleção da planta doadora**

O sistema deve permitir selecionar uma planta cadastrada no sistema como **planta doadora**, responsável por fornecer o pólen para o cruzamento.

---

**RF29 – Registro de informações da planta**

O sistema deve permitir registrar para cada planta envolvida no cruzamento as seguintes informações:

- ID da planta
- Espécie
- Data de floração
- Observações fenotípicas (características desejadas)

---

**RF30 – Registro de observações fenotípicas**

O sistema deve permitir registrar observações sobre características fenotípicas desejadas nas plantas envolvidas no cruzamento, como:

- Tamanho das flores
- Coloração
- Intensidade de perfume
- Outras características relevantes

---

**RF31 – Identificação do híbrido**

O sistema deve gerar automaticamente a identificação do híbrido resultante do cruzamento utilizando o padrão: 
Planta Matriz x Planta Doadora
Exemplo: Cattleya purpurata x Cattleya labiata

---

**RF32 – Registro do cruzamento**

O sistema deve permitir registrar o cruzamento realizado, armazenando todas as informações relacionadas às plantas envolvidas.

---

**RF33 – Status do cruzamento**

O sistema deve permitir definir o status do registro de cruzamento, podendo ser:

- Rascunho
- Confirmado
- Cancelado

---

# 8. Relatórios

**RF34 – Tela de relatórios**

O sistema deve apresentar uma tela específica para geração e visualização de relatórios gerenciais.

---

**RF35 – Filtro por período**

O sistema deve permitir que os relatórios sejam filtrados por período utilizando data inicial e data final.

---

**RF36 – Relatório de envios ao laboratório**

O sistema deve permitir gerar relatórios contendo registros de envio de cápsulas ao laboratório.

---

**RF37 – Relatório de estoque**

O sistema deve permitir gerar relatórios contendo a quantidade atual de frascos e mudas disponíveis em estoque.

---

**RF38 – Relatório de cultivos**

O sistema deve permitir gerar relatórios contendo informações sobre os cultivos registrados no sistema.

---

**RF39 – Relatório de clientes**

O sistema deve permitir gerar relatórios contendo os clientes cadastrados no sistema.

---

**RF40 – Filtros avançados**

O sistema deve permitir aplicar filtros específicos nos relatórios, como:

- Espécie
- Código de cultivo
- Período
- Status do cultivo

