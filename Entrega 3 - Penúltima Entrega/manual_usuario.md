```markdown
# Manual do Usuário – Sistema de gestão - Orquidário

## Tela `Login.java`

A tela de autenticação é responsável por permitir o acesso ao sistema mediante validação das credenciais cadastradas. Nela, encontram-se os campos destinados ao preenchimento do usuário e senha, bem como os botões **“Entrar”** e **“Alterar Senha”**.

![Imagem da tela sem preenchimento](imagem-login-vazia.png)

Para fins de demonstração, será utilizado um usuário de teste com as seguintes credenciais:

- **Usuário:** `gustavo@orquidario.com`
- **Nível de acesso:** Administrador
- **Senha:** `senhaSegura123`

![Imagem da tela preenchida](imagem-login-preenchido.png)

Ao informar um endereço de e-mail inexistente ou uma senha incorreta, o sistema exibirá uma mensagem de erro indicando inconsistência nas credenciais fornecidas.

![Imagem da tela com informações incorretas](imagem-login-incorreto.png)

![Imagem da mensagem de erro](imagem-login-erro.png)

Após a autenticação ser realizada com sucesso, o sistema redirecionará automaticamente para a página inicial.

---

# Manual do Usuário – Sistema de Gestão Orquidário

## 1. Tela de Login

A interface de autenticação garante a segurança do sistema, permitindo que apenas colaboradores registrados acessem as funcionalidades.

![Imagem da tela de login vazia](imagem-login-vazia.png)

### Procedimento de Acesso:
Para realizar o acesso, preencha os campos de identificação conforme as instruções abaixo:

- **E-mail:** Insira aqui o seu e-mail cadastrado.
- **Senha:** Insira aqui a sua senha pessoal.

![Imagem da tela de login preenchida](imagem-login-preenchido.png)
*Exemplo: Os campos devem ser preenchidos com os dados de acesso individuais.*

### Validação e Erros
Se os dados informados não coincidirem com o registro no banco de dados, o sistema exibirá uma mensagem de erro. Verifique se o e-mail foi digitado corretamente e se não há espaços extras ou teclas como o Caps Lock ativadas.

![Imagem de erro no login](imagem-login-erro.png)

---

# Tela `PaginaInicial.java`

A página inicial constitui a interface principal do sistema, sendo responsável pela navegação entre os módulos disponíveis.

A tela apresenta os seguintes botões de acesso:

- Sementes / Plantas;
- Cultivos;
- Cruzamentos;
- Clientes;
- Relatórios;
- Usuários.

![Imagem da tela principal](imagem-pagina-inicial.png)

Cada botão redireciona para a respectiva funcionalidade do sistema.

---

# Tela `SementesPlantas.java`

A tela de sementes e plantas concentra as principais informações relacionadas aos registros cadastrados no sistema, incluindo:

- Nome da planta;
- Origem;
- Viabilidade;
- Quantidade disponível em estoque.

![Imagem da tela de sementes](imagem-sementes-1.png)

Na coluna **“Selecionar”**, é possível marcar um registro específico para habilitar as operações de edição ou exclusão.

## Edição de registros

Ao selecionar um registro e clicar no botão **“Editar”**, será exibida uma janela contendo os dados atualmente cadastrados da planta selecionada.

Os seguintes campos podem ser alterados:

- Nome;
- Espécie;
- Quantidade em estoque;
- Data da coleta;
- Origem;
- Viabilidade (Alta, Média ou Baixa).

![Imagem da tela de edição](imagem-sementes-2.png)

Após realizar as alterações desejadas, deve-se selecionar o botão **“Salvar”** para confirmar a atualização do cadastro.

Caso seja necessário cancelar a operação, o botão **“Cancelar”** poderá ser utilizado. O sistema exibirá uma janela de confirmação com o objetivo de evitar cancelamentos acidentais.

![Imagem da confirmação de cancelamento](imagem-sementes-3.png)

## Cadastro de nova semente

Para registrar uma nova semente, deve-se selecionar o botão **“Nova Semente”**. Em seguida, será apresentada uma janela semelhante à de edição.

![Imagem da criação de nova semente](imagem-sementes-4.png)

Após o preenchimento das informações e seleção do botão **“Salvar”**, o sistema exibirá uma mensagem confirmando o sucesso do cadastro realizado.

![Imagem da confirmação de cadastro](imagem-sementes-5.png)

## Exclusão de registros

Para excluir um registro, é necessário selecionar previamente a semente desejada e clicar no botão **“Excluir”**.

Após a exclusão, o sistema apresentará uma mensagem confirmando a remoção do cadastro.

![Imagem da confirmação de exclusão](imagem-sementes-7.png)

## Validação de seleção obrigatória

Ao tentar utilizar as funções **“Editar”** ou **“Excluir”** sem selecionar um registro, o sistema exibirá uma mensagem informando que uma semente deve ser selecionada antes da execução da ação.

![Imagem do aviso de seleção obrigatória](imagem-sementes-8.png)

---

# Tela `Usuarios.java`

![Imagem da tela de usuários](imagem-usuarios-1.png)

A tela de usuários possui estrutura visual semelhante à tela de sementes, sendo destinada ao gerenciamento dos usuários cadastrados no sistema.

Por meio desta interface, é possível visualizar, editar e excluir registros de usuários.

## Edição de usuários

Para editar um usuário, deve-se selecionar o respectivo registro na coluna **“Selecionar”** e clicar no botão **“Editar”**.

![Imagem da edição de usuário](imagem-usuarios-2.png)

Após a alteração dos dados desejados, ao selecionar o botão **“Salvar”**, o sistema exibirá uma mensagem confirmando que o cadastro foi atualizado com sucesso.

Caso as alterações não devam ser mantidas, o botão **“Cancelar”** poderá ser utilizado. Nesse caso, será apresentada uma janela de confirmação:

- Selecionando **“Sim”**, as alterações serão descartadas;
- Selecionando **“Não”**, a janela será fechada e a edição permanecerá aberta.

![Imagem da confirmação de cancelamento](imagem-usuarios-3.png)

## Exclusão de usuários

Para remover um usuário do sistema, é necessário selecionar previamente o registro desejado e clicar no botão **“Excluir”**.

O sistema apresentará uma mensagem de confirmação da exclusão.

- Selecionando **“Sim”**, o usuário será removido permanentemente;
- Selecionando **“Não”** ou **“Cancelar”**, a operação será interrompida.

![Imagem da exclusão de usuário](imagem-usuarios-6.png)

## Validação de seleção obrigatória

Caso as funções **“Editar”** ou **“Excluir”** sejam acionadas sem que um usuário esteja selecionado, o sistema exibirá uma mensagem informando a necessidade de selecionar um registro antes da execução da ação.

![Imagem do aviso de seleção obrigatória](imagem-usuarios-4.png)

---

> ### **Nota sobre integridade de dados**
> Se o usuário, por qualquer motivo, sair ou fechar as janelas de confirmação (edição, exclusão ou cancelamento) sem clicar expressamente nos botões de ação final, **o sistema não realizará nenhuma alteração nos dados**, garantindo que as informações originais permaneçam intactas.