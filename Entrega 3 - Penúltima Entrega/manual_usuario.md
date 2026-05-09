# Manual do Usuário – Sistema de Gestão Orquidário

## 1. Tela de Login

A interface de autenticação garante a segurança do sistema, permitindo que apenas colaboradores registrados acessem as funcionalidades.

![Imagem da tela de login vazia](Prints%20Orquidário/TelaLogin1.png)

### Procedimento de Acesso:
Para realizar o acesso, preencha os campos de identificação conforme as instruções abaixo:

* **E-mail:** Insira aqui o seu e-mail cadastrado.
* **Senha:** Insira aqui a sua senha pessoal.

![Imagem da tela de login preenchida](Prints%20Orquidário/TelaLogin2.png)
*Exemplo: Os campos devem ser preenchidos com os dados de acesso individuais.*

### Validação e Erros
Se os dados informados não coincidirem com o registro no banco de dados ou um dos campos ficarem vazios, o sistema exibirá uma mensagem de erro. Verifique se o e-mail foi digitado corretamente e se não há espaços extras ou teclas como o Caps Lock ativadas.

![Imagem de erro no login](Prints%20Orquidário/TelaLogin3.png)

![Imagem de erro no login](Prints%20Orquidário/TelaLogin4.png)
---

## 2. Tela PaginaInicial.java

A página inicial constitui a interface principal do sistema, sendo responsável pela navegação entre os módulos disponíveis.

A tela apresenta os seguintes botões de acesso:
* Sementes / Plantas;
* Cultivos;
* Cruzamentos;
* Clientes;
* Relatórios;
* Usuários.

![Imagem da tela principal](Prints%20Orquidário/PaginaInicial.png)

Cada botão redireciona para a respectiva funcionalidade do sistema.

---

## 3. Tela SementesPlantas.java

A tela de sementes e plantas concentra as principais informações relacionadas aos registros cadastrados no sistema, incluindo:
* Nome da planta;
* Origem;
* Viabilidade;
* Quantidade disponível em estoque.

![Imagem da tela de sementes](Prints%20Orquidário/TelaSementes.png)

Na coluna **“Selecionar”**, é possível marcar um registro específico para habilitar as operações de edição ou exclusão.

### Edição de registros
Ao selecionar um registro e clicar no botão **“Editar”**, será exibida uma janela contendo os dados atualmente cadastrados da planta selecionada.

Os seguintes campos podem ser alterados:
* Nome;
* Espécie;
* Quantidade em estoque;
* Data da coleta;
* Origem;
* Viabilidade (Alta, Média ou Baixa).

![Imagem da tela de edição](Prints%20Orquidário/TelaSementes2.png)

Após realizar as alterações desejadas, deve-se selecionar o botão **“Salvar”** para confirmar a atualização do cadastro. Caso seja necessário cancelar a operação, o botão **“Cancelar”** poderá ser utilizado. O sistema exibirá uma janela de confirmação.

![Imagem da confirmação de cancelamento](Prints%20Orquidário/TelaSementes3.png)

### Cadastro de nova semente
Para registrar uma nova semente, deve-se selecionar o botão **“Nova Semente”**. Em seguida, será apresentada uma janela semelhante à de edição.

![Imagem da criação de nova semente](Prints%20Orquidário/TelaSementes4.png)

### Exclusão de registros
Para excluir um registro, é necessário selecionar previamente a semente desejada e clicar no botão **“Excluir”**. O sistema apresentará uma mensagem confirmando a remoção do cadastro.

---

## 4. Tela Usuarios.java

![Imagem da tela de usuários](Prints%20Orquidário/TelaUsuarios1.png)

A tela de usuários é destinada ao gerenciamento dos usuários cadastrados no sistema. Por meio desta interface, é possível visualizar, editar e excluir registros.

### Edição de usuários
Para editar um usuário, selecione o registro na coluna **“Selecionar”** e clique em **“Editar”**.

![Imagem da edição de usuário](Prints%20Orquidário/TelaUsuarios2.png)

Ao selecionar o botão **“Salvar”**, o sistema confirmará a atualização. Caso o botão **“Cancelar”** seja acionado, uma janela de confirmação será exibida:
* **Sim:** as alterações serão descartadas;
* **Não:** a janela será fechada e a edição permanecerá aberta.

![Imagem da confirmação de cancelamento](Prints%20Orquidário/TelaUsuarios3.png)

### Exclusão de usuários
Para remover um usuário, selecione o registro e clique em **“Excluir”**. O sistema apresentará uma confirmação:
* **Sim:** o usuário será removido permanentemente;
* **Não ou Cancelar:** a operação será interrompida.

![Imagem da exclusão de usuário](Prints%20Orquidário/TelaUsuarios5.png)

---

## 5. Tela Cruzamentos.java

A interface destinada ao gerenciamento de cruzamentos mantém a homogeneidade estética e funcional das demais telas do sistema. Este módulo destina-se primordialmente à consulta, análise e registro das hibridizações realizadas entre os espécimes botânicos previamente cadastrados.

![Consulta de Cruzamentos](Prints%20Orquidário/TelaCruzamento1.png)

### Cadastro de Novo Cruzamento
Ao acionar o comando **"Novo Cruzamento"**, o sistema exibirá um formulário dedicado à seleção das duas matrizes (planta doadora e planta receptora) originárias do banco de dados de sementes.

![Seleção de Matrizes](Prints%20OrquidárioTelaCruzamento2.png)

Durante a escolha das plantas, o sistema realiza uma busca interna e preenche, de maneira automatizada e imutável (modo somente leitura), os campos relativos ao **Nome** e à **Viabilidade** de cada exemplar selecionado. Isso visa mitigar inconsistências e erros manuais de digitação. 

Adicionalmente, disponibiliza-se um campo opcional para que o operador insira **Observações** pertinentes sobre o estado físico ou genético de cada indivíduo envolvido no processo de polinização.

![Inserção de Informações Adicionais](Prints%20Orquidário/TelaCruzamento3.png)

### Confirmação e Salvamento
Após validar as informações e clicar em **"Salvar"**, o sistema processará os dados e exibirá uma caixa de diálogo informativa (pop-up) confirmando o sucesso da persistência do registro no banco de dados do sistema.

![Confirmação de PopUp](Prints%20Orquidário/TelaCruzamento6.png)
![Confirmação de Cadastro de Cruzamento](Prints%20Orquidário/TelaCruzamento4.png)

### Exclusão de Cruzamentos
Para remover um registro do histórico de hibridizações, o operador deve assinalar a caixa de seleção presente na coluna **“Selecionar”** correspondente ao registro indesejado e clicar no botão **“Excluir”**.

![Exclusão de Registro de Cruzamento](Prints%20Orquidário/TelaCruzamento5.png)

---

> ### **Nota sobre integridade de dados**
> Se o usuário, por qualquer motivo, sair ou fechar as janelas de confirmação (sejam elas de edição, exclusão ou cancelamento) sem clicar expressamente nos botões de ação final, **o sistema não realizará nenhuma alteração nos dados**, garantindo que as informações originais permaneçam intactas na base de dados de segurança.
