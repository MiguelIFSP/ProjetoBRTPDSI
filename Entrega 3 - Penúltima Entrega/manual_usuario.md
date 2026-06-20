# Manual do Usuário – Sistema de Gestão Orquidário

## 1. Tela de Login

A interface de autenticação garante a segurança do sistema, permitindo que apenas colaboradores registrados acessem as funcionalidades. A tela principal apresenta uma caixa centralizada com fundo escuro e bordas douradas, contendo o logotipo do "Orquidário" e o título "Sistema de Gestão" acompanhado do subtítulo "Controle de Sementes e Clientes".

![Tela de Login Inicial](Prints%20Orquidário/TelaLogin1.png)

### Procedimento de Acesso e Cenários de Interação

Nesta tela, o usuário possui áreas específicas onde a interação via clique do mouse ou teclado é possível e obrigatória para o acesso ao sistema. A seguir, detalhamos todos os cenários possíveis de uso:

#### Cenário 1: Preenchimento correto e Acesso bem-sucedido
Para entrar no sistema de forma bem-sucedida, o usuário deve realizar os seguintes passos exatos:
1. **Inserção do E-mail:** Posicione o cursor do mouse e clique com o botão esquerdo dentro da caixa retangular vazia com borda dourada, localizada imediatamente abaixo do texto indicativo **"E-mail"**. Com a caixa selecionada, utilize o teclado para digitar o endereço de e-mail institucional ou pessoal previamente cadastrado no sistema (ex: `user@user`).
2. **Inserção da Senha:** Posicione o cursor do mouse e clique com o botão esquerdo dentro da segunda caixa retangular vazia, localizada imediatamente abaixo do texto indicativo **"Senha"**. Digite a sua senha de acesso. *Nota: Por razões de segurança, os caracteres digitados neste campo serão ocultados visualmente por asteriscos (`****`)*.
3. **Confirmação de Acesso:** Após preencher ambos os campos, posicione o cursor do mouse sobre o botão retangular preenchido na cor amarela que contém a palavra **"Entrar"**. Este botão está localizado logo abaixo da caixa de senha. Clique uma vez com o botão esquerdo. 

![Tela de Login Preenchida](Prints%20Orquidário/TelaLogin2.png)
*Exemplo: Os campos preenchidos corretamente antes do clique no botão "Entrar".*

Se os dados estiverem corretos, o sistema autenticará o usuário e exibirá uma janela com o título "Mensagem". Esta janela contém um ícone azul de informação e o texto de saudação **"Bem-vindo(a),"** seguido do nome do usuário (ex: "Bem-vindo(a), Gustavo"). O usuário deve clicar no botão **"OK"** para fechar a mensagem e prosseguir para a "Página Inicial" do sistema.

![Mensagem de Boas-vindas](Prints%20Orquidário/TelaLogin5.png)

#### Cenário 2: Tentativa de acesso com campos vazios
Este cenário ocorre quando o usuário tenta prosseguir sem informar suas credenciais.
* **Ação:** O usuário deixa os campos de e-mail e senha em branco e clica com o botão esquerdo no botão amarelo **"Entrar"**.
* **Resultado:** O sistema bloqueará o acesso, exibindo uma janela sobreposta com o título "Erro de Login". A janela apresentará um ícone de exclamação vermelho e a mensagem: **"Por favor, preencha o usuário e a senha."**. O usuário deverá clicar no botão **"OK"** para fechar o aviso e preencher os dados corretamente.

![Erro - Campos Vazios](Prints%20Orquidário/TelaLogin6.png)

#### Cenário 3: Tentativa de acesso com usuário não encontrado
Este cenário ocorre quando o usuário preenche o campo de e-mail com uma informação que não consta no banco de dados.
* **Ação:** O usuário insere um e-mail não cadastrado, preenche uma senha qualquer e clica com o botão esquerdo no botão amarelo **"Entrar"**.
* **Resultado:** O sistema bloqueará o acesso. Uma janela de alerta (pop-up) com o título "Erro de Login" e um ícone de exclamação vermelho surgirá no centro da tela, exibindo a mensagem: **"Usuário não encontrado no sistema."**. Para tentar novamente, o usuário deve posicionar o cursor sobre o botão **"OK"** desta janela de erro e clicar com o botão esquerdo para fechá-la.

![Erro - Usuário não encontrado](Prints%20Orquidário/TelaLogin3.png)

#### Cenário 4: Tentativa de acesso com senha incorreta
Este cenário ocorre quando o usuário insere um e-mail válido, mas erra a digitação da senha.
* **Ação:** O usuário preenche o e-mail corretamente, digita a senha errada na caixa inferior e clica com o botão esquerdo no botão amarelo **"Entrar"**.
* **Resultado:** O acesso será negado. O sistema exibirá uma janela de alerta (pop-up) com o título "Erro de Login", contendo a mensagem: **"Senha incorreta."**. O usuário deverá clicar no botão **"OK"** para fechar o aviso e digitar a senha novamente, verificando se a tecla *Caps Lock* está desativada.

![Erro - Senha incorreta](Prints%20Orquidário/TelaLogin4.png)

---

### 1.2. Recuperação e Alteração de Senha

A funcionalidade de alteração de senha permite que o usuário redefina seu acesso caso o tenha esquecido, utilizando um sistema de verificação de segurança em etapas (via e-mail).

#### Cenário 1: Tentativa sem informar e-mail
* **Ação:** O usuário clica no botão cinza **"Alterar Senha"** deixando o campo "E-mail" da tela de login em branco.
* **Resultado:** O sistema alertará que o usuário precisa ser identificado primeiro. Um pop-up exibirá a mensagem: **"Digite um e-mail na tela de login para poder alterar a senha!"**. O usuário deve clicar em "OK" ou no 'X' para fechar e preencher o seu e-mail.

![Aviso - Informar e-mail](Prints%20Orquidário/TelaTrocaSenha1.png)

#### Cenário 2: Tentativa com e-mail inválido ou não cadastrado
* **Ação:** O usuário preenche o campo "E-mail" com um endereço incorreto ou inexistente no sistema e clica em **"Alterar Senha"**.
* **Resultado:** Um pop-up de erro surgirá com a mensagem: **"Não foi encontrado um usuário com esse e-mail no sistema! Por favor, corrija o e-mail inserido na tela de Login e caso o erro persista entre em contato com um usuário Administrador do Sistema!"**. O usuário deve clicar em "OK" para fechar a janela e corrigir a digitação.

![Erro - E-mail incorreto](Prints%20Orquidário/TelaTrocaSenha2.png)

#### Cenário 3: Solicitação válida e envio de código
* **Ação:** Com um e-mail válido devidamente preenchido na tela inicial, o usuário clica em **"Alterar Senha"**.
* **Resultado:** O sistema identificará o usuário e confirmará a ação com um pop-up informando: **"Enviando um código de verificação no e-mail..."**. Após alguns segundos o código será enviado pelo e-mail e o pop-up será fechado.   

![Aviso - Código enviado](Prints%20Orquidário/TelaTrocaSenha3.png)

#### Cenário 4: Validação do Código de Segurança
* Após a confirmação do envio, um email será enviado para o usuário e uma nova janela surgirá solicitando a digitação do código recebido.
  
![Tela de Inserção de Código](Prints%20Orquidário/TelaTrocaSenha4.png)
![Erro - Código Vazio](Prints%20Orquidário/TelaTrocaSenha6.png)

* **Código Inválido ou em branco:** Se o PIN digitado estiver incorreto, a validação falhará e a mensagem exibida será: **"Código inválido! Por favor, insira o PIN correto!"**.

![Erro - Código Inválido](Prints%20Orquidário/TelaTrocaSenha7.png)

* **Cancelamento:** Se, em qualquer momento desta etapa, o usuário clicar no botão **"Cancelar"**, o sistema pedirá uma confirmação: **"Atenção: Deseja cancelar a alteração de senha?"**. Clicar em "Sim" encerra o processo de recuperação e anula o código enviado por email, retorna imediatamente à tela de login, clicar em **"Não"** ou **X**, retorna para o pop-up anterior.

![Aviso - Cancelar Alteração](Prints%20Orquidário/TelaTrocaSenha5.png)

#### Cenário 5: Redefinição da Senha
* Ao inserir o código corretamente e confirmar, o usuário terá acesso à tela final de redefinição.
* **Preenchimento:** O usuário deve digitar a sua nova credencial no campo **"Nova Senha"** e repeti-la de forma idêntica no campo **"Confirmar Senha"**.
* **Senhas Divergentes:** Se as senhas digitadas nos dois campos não forem rigorosamente iguais ao clicar no botão "Alterar", o sistema bloqueará a ação até que as senhas estejam condizentes.

![Tela de Nova Senha](Prints%20Orquidário/TelaTrocaSenha8.png)

* **Cancelamento:** Se, em qualquer momento desta etapa, o usuário clicar no botão **"Cancelar"**, o sistema pedirá uma confirmação: **"Deseja realmente cancelar?"**. Caso o usuário cancele clicando em "Sim" encerra o processo de recuperação e retorna imediatamente à tela de login anulando o código enviado por email, clicar em **"Não"** ou **X**, retorna para o pop-up anterior.

![Aviso - Cancelar nova senha](Prints%20Orquidário/TelaTrocaSenha9.png)

* **Sucesso na Redefinição:** Com as senhas idênticas, ao clicar em **"Alterar"**, o sistema processará a mudança no banco de dados e exibirá o pop-up de êxito: **"Senha alterada com sucesso! Você já pode usar a nova senha para acessar o sistema."**. O processo é finalizado e o usuário é redirecionado para realizar o login com sua nova senha.

![Sucesso - Senha alterada](Prints%20Orquidário/TelaTrocaSenha10.png)

---

## 2. Página Inicial

A página inicial constitui a interface principal do sistema, sendo o ponto de partida central para a navegação. 

![Tela Inicial Principal](Prints%20Orquidário/TelaInicial.png)

### Cenários de Interação
No centro da tela, sob o título "Controle de Sementes e Clientes", existem três grandes botões quadrados dispostos lado a lado, compostos por ícones ilustrativos dourados e textos indicativos. O usuário deve interagir com eles da seguinte forma:

1. **Acesso ao Módulo de Sementes:** Posicione o cursor do mouse sobre o primeiro quadrado à esquerda, que contém o ícone de um pacote de sementes e o texto **"Sementes / Plantas"**. Clique uma vez com o botão esquerdo. O sistema carregará a tela de gestão de inventário botânico.
2. **Acesso ao Módulo de Cruzamentos:** Posicione o cursor do mouse sobre o quadrado central, que contém o ícone de mãos plantando e o texto **"Cruzamentos"**. Clique uma vez com o botão esquerdo para acessar a área de hibridizações.
3. **Acesso ao Módulo de Usuários:** Posicione o cursor do mouse sobre o terceiro quadrado à direita, com o ícone de três pessoas e o texto **"Usuarios"**. Clique com o botão esquerdo para abrir a tela de gerenciamento da equipe.

---

## 3. Tela de Sementes

Esta área é dedicada exclusivamente ao controle de estoque e arquivamento dos lotes de sementes armazenados no orquidário. A interface disponibiliza um menu de navegação no topo, um campo de busca para localização rápida, uma tabela centralizada que lista os registros e botões de controle no rodapé.

### Cenários de Interação

#### 1. Navegação e Filtragem de Dados
* **Menu Superior:** Permite o direcionamento imediato para os módulos de "Usuarios", "Cruzamentos" ou retornar para a "Pagina Inicial" por meio de cliques nos botões do canto superior direito.
* **Listagem Central:** Exibe as informações das sementes guardadas. O operador pode digitar termos específicos no campo "Pesquise por nome ou espécie" para reduzir os resultados da tabela em tempo real.

#### 2. Inclusão de Nova Semente
* **Abertura do Formulário:** O processo se inicia ao clicar no botão amarelo **"Nova Semente"** localizado na parte inferior da tela.
* **Inserção de Imagem:** Na janela que se abre, há um quadro com a instrução *"Clique no campo acima para adicionar ou alterar a foto"*. Ao clicar nesta área com o botão esquerdo, o sistema abrirá o explorador de arquivos do computador. Navegue até a pasta correta, escolha a foto da semente (ou do lote) e clique em "Abrir". A imagem será carregada e exibida na parte superior do formulário.
* **Preenchimento do Registro:** O usuário deve inserir as informações textuais nos campos correspondentes: **Nome**, **Espécie**, **Quantidade**, **Data de Coleta** e **Origem**. No item **"Viabilidade"**, deve-se acionar o menu de seleção (dropdown) para definir o status do lote entre *Alta*, *Média* ou *Baixa*.
* **Conclusão do Cadastro:** Após preencher os campos e conferir a imagem, clica-se no botão **"Salvar"**. O sistema confirmará o sucesso da operação exibindo o pop-up: **"Semente cadastrada com sucesso no estoque!"**. Basta clicar em "OK" para fechar a janela e atualizar a listagem principal.

#### 3. Desistência e Descarte de Dados
* **Ação:** Se o operador decidir interromper o preenchimento e clicar no botão **"Cancelar"** antes de salvar o registro.
* **Segurança:** O sistema interceptará a ação gerando um alerta na tela: **"Deseja realmente cancelar o cadastro? Obs.: Os dados inseridos nesta tela serão perdidos!"**.
    * Selecionar **"Sim"** fecha o formulário e descarta a imagem e os textos digitados.
    * Selecionar **"Não"** ou **"Cancelar"** fecha o aviso e mantém a janela de cadastro aberta para continuação do trabalho.

#### 4. Alteração de Registro (Edição)
* **Marcação:** Para modificar um lote existente, localiza-se a semente na tabela e marca-se o quadrinho de seleção (checkbox) situado na coluna **"Selecionar"** à esquerda. 
* **Modificação:** Com a linha destacada em azul, clica-se no botão **"Editar"** no rodapé da página. O formulário abrirá carregando a foto atual e o histórico da semente, permitindo a substituição da imagem ou a correção de qualquer dado em texto.

---

## 4. Tela de Plantas

Esta interface concentra o banco de dados e o gerenciamento das plantas do orquidário. A tela exibe uma barra de navegação superior, uma barra de pesquisa para filtragem rápida, uma tabela central listando os itens e botões de ação na parte inferior.

### Cenários de Interação

#### 1. Visualização e Navegação
* **Barra Superior:** Permite alternar rapidamente entre as telas de "Usuarios", "Cruzamentos" e "Pagina Inicial" através de cliques nos botões localizados no canto superior direito.
* **Tabela de Dados:** Exibe a lista de plantas cadastradas. O usuário pode utilizar a caixa "Pesquise por nome ou espécie" para filtrar os resultados em tempo real.

#### 2. Cadastro de Nova Planta
* **Início do Cadastro:** Clique no botão amarelo **"Nova Planta"** na parte inferior da tela para abrir a janela de cadastro.
* **Upload de Foto:** Na janela "Nova Planta", há um quadrado grande com a instrução *"Clique no campo acima para adicionar ou alterar a foto"*. Ao clicar com o botão esquerdo nele, o sistema abre uma janela do explorador de arquivos do sistema operacional. O usuário deve navegar até a pasta correspondente, selecionar a imagem da orquídea desejada e clicar em "Abrir". Após a seleção, a imagem será renderizada perfeitamente dentro do campo superior da janela.
* **Preenchimento de Dados:** O usuário deve clicar e preencher os campos de texto estruturados: **Nome**, **Espécie**, **Quantidade**, **Data de Coleta** e **Origem**. No campo **"Viabilidade"**, utiliza-se o menu suspenso (dropdown) para selecionar entre as opções estáveis: *Alta*, *Média* ou *Baixa*.
* **Confirmação:** Após preencher os dados e revisar a foto, clique no botão **"Salvar"**. O sistema exibirá uma janela de mensagem pop-up confirmando: **"Planta cadastrada com sucesso no estoque!"**. O usuário clica em "OK", a janela fecha e o novo registro aparece na tabela principal.

#### 3. Cancelamento de Processo
* **Ação:** Caso o usuário decida interromper o cadastro e clique no botão **"Cancelar"** no meio do processo, o sistema interceptará a ação por segurança.
* **Resultado:** Uma janela de confirmação surgirá na tela questionando: **"Deseja realmente cancelar o cadastro? Obs.: Os dados inseridos nesta tela serão perdidos!"**.
    * Clicando em **"Sim"**, a janela de cadastro fecha e as informações/fotos são descartadas.
    * Clicando em **"Não"** ou **"Cancelar"**, o pop-up fecha e o usuário pode continuar editando a planta de onde parou.

#### 4. Seleção para Edição
* **Ação de Seleção:** Para realizar alterações em uma planta já existente, o usuário deve identificar a linha correspondente na tabela central e marcar a caixa de seleção (checkbox) localizada na coluna **"Selecionar"** à esquerda.
* **Abertura da Edição:** Com o registro devidamente marcado (a linha ficará destacada em azul), o usuário deve clicar no botão **"Editar"** na parte inferior da tela para abrir o formulário com os dados e a foto atual da planta carregados para modificação.

---

## 5. Tela de Controle de Cruzamentos

Este módulo destina-se ao registro minucioso das hibridizações realizadas no orquidário. A tela principal exibe uma tabela detalhada com as colunas: **Selecionar, Código, Matriz, Doadora, Obs. Matriz, Obs. Doadora** e **Data de Cadastro**.

### Cenários de Interação

#### Cenário 1: Cadastro de Novo Cruzamento
* **Ação de Abertura:** O usuário posiciona o cursor e clica com o botão esquerdo no botão amarelo **"Novo Cruzamento"**, localizado na parte inferior da tela.
* **Seleção das Plantas:** A janela "Novo Cruzamento" será exibida, dividida em duas seções idênticas para a escolha das matrizes. O usuário deve clicar no menu suspenso **"Nome"** de cada lado para escolher as plantas envolvidas. 
* **Preenchimento Automático e Observações:** Ao selecionar as plantas (ex: "Planta 1" e "Planta 2"), o sistema preenche automaticamente os campos **Espécie** (ex: *Plantus unos* e *Plantos segundhus*) e a **Viabilidade** (ex: *Alta*). O usuário deve então clicar dentro da grande caixa de **"Observação"** de cada planta para inserir dados de cultivo, como "Roxa, necessita regar diariamente" ou "Manter em um ambiente frio".
* **Salvamento:** O usuário clica no botão amarelo **"Salvar"**.
* **Confirmação:** Uma janela com um ícone azul de informação surgirá no centro da tela com a mensagem **"Cruzamento registrado!"**. O usuário deve clicar no botão **"OK"** para finalizar o processo e retornar à tabela principal.

#### Cenário 2: Exclusão de Cruzamento
* **Ação de Seleção:** Na tela principal de Controle de Cruzamentos, o usuário localiza o cruzamento que deseja remover e clica na caixa de marcação da coluna **"Selecionar"** (a linha ficará destacada em azul).
* **Comando de Exclusão:** Com o item selecionado, o usuário clica no botão cinza **"Excluir"** na parte inferior da tela.
* **Confirmação de Segurança:** O sistema interceptará a ação abrindo uma janela de confirmação com a pergunta: **"Deseja realmente cancelar e excluir este cruzamento?"**.
    * O clique em **"Sim"** apagará o registro permanentemente do banco de dados.
    * O clique em **"Não"** ou **"Cancelar"** abortará a operação, mantendo o registro intacto.

---

## 6. Tela de Controle de Usuários

A interface de controle de usuários permite o gerenciamento da equipe que opera o sistema. A tela apresenta uma barra de pesquisa superior, uma tabela central listando os registros e os botões de ação "Novo Usuário", "Editar" e "Excluir" na parte inferior.

### Cenários de Interação e Tratamento de Erros

#### Cenário 1: Tentativa de Edição sem Seleção
* **Ação:** O operador posiciona o cursor sobre o botão cinza **"Editar"** e clica com o botão esquerdo sem antes ter marcado a caixa de seleção de um usuário na tabela.
* **Resultado:** O sistema bloqueará a ação para evitar erros sistêmicos. Uma janela de "Aviso" com cabeçalho roxo e um ícone de triângulo amarelo de alerta aparecerá no centro da tela com a mensagem: **"Selecione um usuário na caixa para editar."**. O usuário deve clicar no botão **"OK"** para fechar o aviso e, em seguida, selecionar um registro válido.

#### Cenário 2: Edição de Registro Existente
* **Ação de Seleção:** Na tabela central, o usuário clica na caixa de marcação (checkbox) na coluna "Selecionar" correspondente ao usuário alvo (ex: "User2"). Em seguida, clica no botão cinza **"Editar"**.
* **Ação de Preenchimento:** Uma janela sobreposta intitulada "Editar usuário" será aberta. O operador pode clicar nas caixas de texto correspondentes para atualizar os seguintes dados: **Nome**, **CPF**, **E-mail**, **Nome de Login** e **Senha**. O campo **Nível de acesso** possui um menu suspenso (dropdown) para definir os privilégios da conta (ex: Administrador). 
* **Finalização:** Após as alterações, clica-se no botão amarelo **"Salvar"**.

#### Cenário 3: Cancelamento de Alterações
* **Ação:** Se o usuário clicar no botão cinza **"Cancelar"** enquanto a janela "Editar usuário" estiver aberta.
* **Resultado:** O sistema exibirá uma janela de confirmação de segurança com um ícone de interrogação, questionando: **"Deseja realmente cancelar a alteração do cadastro? Obs.: Os dados inseridos nesta tela serão perdidos!"**. 
    * O clique no botão **"Sim"** descarta as alterações e fecha a janela.
    * O clique em **"Não"** ou **"Cancelar"** retorna o usuário à tela de edição para continuar o trabalho.

---

> ### **Nota sobre integridade de dados**
> Se o usuário, durante qualquer operação (Cadastro, Edição ou Exclusão), fechar as janelas (clicando no 'X' superior) sem clicar expressamente nos botões de ação final (como "Salvar" ou "Sim"), **o sistema abortará a operação**. Nenhuma alteração será gravada, mantendo as informações originais intactas no banco de dados.

---

## 7. Tela de Controle de Clientes

Esta interface é responsável por listar todos os clientes cadastrados no sistema, exibindo informações essenciais na tabela central, como Nome, E-mail e CPF.

![Tela de Gestão de Clientes](Prints%20Orquidário/TelaGestaoClientes1.png)

### Cenários de Interação

#### Cenário 1: Cadastro de Novo Cliente
* **Abertura do Formulário:** Para adicionar um cliente ao sistema, posicione o cursor e clique com o botão esquerdo no botão amarelo **"Novo Cliente"**, localizado na parte inferior da tela. Um pop-up será aberto para o registro das informações.
![Formulário de Novo Cliente Vazio](Prints%20Orquidário/TelaGestaoClientes2.png)
* **Preenchimento de Dados:** O usuário deve clicar nas caixas de texto e preencher as informações solicitadas. 
* **Validação Obrigatória:** Os campos **Nome** e **CPF** são estritamente obrigatórios e devem ser preenchidos para que o sistema permita o prosseguimento.
![Formulário de Novo Cliente Preenchido](Prints%20Orquidário/TelaGestaoClientes3.png)
* **Finalização:** Após o preenchimento, o usuário deve selecionar o botão amarelo **"Salvar"**. O sistema validará a ação e exibirá uma mensagem de confirmação: **"Cliente cadastrado com sucesso no sistema!"**. Ao clicar em "OK", o usuário retorna à tela inicial, onde o cliente recém-criado já constará na tabela.
![Mensagem de Sucesso](Prints%20Orquidário/TelaGestaoClientes4.png)
![Cliente Adicionado na Lista](Prints%20Orquidário/TelaGestaoClientes5.png)

#### Cenário 2: Erro ao Não Preencher Campos Obrigatórios
* **Ação:** Caso o usuário deixe de preencher os campos obrigatórios (Nome e CPF) e tente clicar no botão **"Salvar"**.
* **Resultado:** O sistema interceptará a ação e subirá um pop-up de erro com a mensagem: **"Por favor, preencha os campos obrigatórios (Nome e CPF) com dados reais."**. Não será possível realizar o cadastro até que a pendência seja resolvida. O usuário deve clicar em "OK" para fechar o aviso e completar os dados.
![Erro - Campos Obrigatórios Vazios](Prints%20Orquidário/TelaGestaoClientes7.png)

#### Cenário 3: Cancelamento e Descarte de Dados
* **Ação:** Caso o usuário decida abortar o processo de cadastro de um cliente, ele deve clicar no botão cinza **"Cancelar"** no rodapé do formulário.
* **Segurança:** Para evitar a perda acidental de dados, o sistema exibirá um pop-up de confirmação alertando: **"Deseja realmente cancelar o cadastro? Obs.: Os dados inseridos nesta tela serão perdidos!"**.
    * Ao clicar em **"Sim"**, o formulário é fechado e todas as informações digitadas são apagadas.
    * Ao clicar em **"Não"**, **"Cancelar"** ou no **'X'** da janela, o aviso se fecha e o usuário retorna exatamente de onde parou no formulário.
![Confirmação de Cancelamento](Prints%20Orquidário/TelaGestaoClientes6.png)

#### Cenário 4: Edição de Registro Existente
* **Ação de Seleção:** Para atualizar os dados de um cliente já cadastrado, localize-o na tabela e marque a caixa de seleção (checkbox) na coluna **"Selecionar"** à esquerda.

![Selecionar Cliente](Prints%20Orquidário/TelaGestaoClientes8.png)

* **Modificação:** Com a linha devidamente destacada, clique no botão cinza **"Editar"** na parte inferior da tela. O formulário será reaberto com todas as informações atuais do cliente. Basta alterar os campos de texto desejados e clicar em **"Salvar"** para registrar a mudança. Aparecera um pop up mostrando que as alterações foram realizadas com sucesso.

![Editando Informações do Cliente](Prints%20Orquidário/TelaGestaoClientes9.png)
![Pop Up Alteração realizda com sucesso](Prints%20Orquidário/TelaGestaoClientes10.png)
![Cliente alterado dentro do sistema](Prints%20Orquidário/TelaGestaoClientes11.png)

* **Seleção vazia:** Clicando no botão **'Editar'** sem selecionar um cliente resultará em um pop up informando ao usuário para selecionar o cliente desejado antes de tentar editar.

![Editar sem Selecionar Cliente](Prints%20Orquidário/TelaGestaoClientes14.png)


#### Cenário 5: Exclusão de Registro
* **Ação de Seleção:** Marque a caixa de seleção ao lado do cliente que deseja remover do banco de dados.
* **Comando de Exclusão:** Clique no botão cinza **"Excluir"** na parte inferior da interface. O sistema emitirá um pop-up de segurança para confirmar a exclusão. Selecionando **"Não"** ou **"X"** o processo será abortado. Confirmando a ação no botão **"Sim"**, o cadastro do cliente será permanentemente deletado e um pop up confirmando a ação aparecerá.

![Pop up de confirmação de exclusão](Prints%20Orquidário/TelaGestaoClientes12.png)
![Pop up de exclusão realizada](Prints%20Orquidário/TelaGestaoClientes13.png)

(Essa parte só vai estar disponivel em um manual separado para o usuário administrador)

--

## 8. Tela de Controle de Usuários

Este módulo é dedicado exclusivamente ao gerenciamento da equipe que possui acesso ao sistema. A tela principal apresenta uma listagem completa dos colaboradores, destacando dados fundamentais e sigilosos na tabela central, tais como E-mail, Nível de Acesso e CPF.

![Tela de Gestão de Usuários](Prints%20Orquidário/TelaGestaoUsuario1.png)

### Cenários de Interação

#### Cenário 1: Inclusão de Novo Colaborador (Cadastro)
*   **Abertura do Formulário:** Para conceder acesso a um novo membro da equipe, clique no botão amarelo **"Novo Usuário"**, situado na área inferior da tela. Uma janela sobreposta surgirá para a inserção dos dados cadastrais.
![Formulário de Novo Usuário Vazio](Prints%20Orquidário/TelaGestaoUsuario2.png)
*   **Preenchimento de Dados:** O administrador deve interagir com os campos de texto, fornecendo as credenciais e informações pessoais do colaborador. 
*   **Validação Obrigatória e Nível de Acesso:** Note que todos os campos apresentados são de preenchimento obrigatório. Além disso, é imprescindível definir os privilégios da conta através do menu suspenso **"Nível de acesso"**, escolhendo entre as funções de **"Administrador"** ou **"Operador"**.
![Formulário de Novo Usuário Preenchido](Prints%20Orquidário/TelaGestaoUsuario3.png)
![Seleção do nível de acesso](Prints%20Orquidário/TelaGestaoUsuario3,5.png)
*   **Finalização:** Com o formulário devidamente completado, clique no botão amarelo **"Salvar"**. O sistema fará a validação e emitirá a mensagem: **"Usuário cadastrado com sucesso no sistema!"**. Pressione "OK" para retornar à listagem, onde o novo colaborador já estará visível e apto a fazer login.
![Mensagem de Sucesso](Prints%20Orquidário/TelaGestaoUsuario4.png)
![Usuário Adicionado na Lista](Prints%20Orquidário/TelaGestaoUsuario5.png)

#### Cenário 2: Bloqueio por Campos Incompletos
*   **Ação:** Se o administrador tentar finalizar o cadastro (clicando em **"Salvar"**) omitindo qualquer uma das informações exigidas no formulário.
*   **Resultado:** O sistema impedirá a gravação e alertará o operador através de um pop-up de erro com o texto: **"Por favor, preencha todos os campos com os dados reais do novo usuário."**. O processo não avançará até que a pendência seja resolvida. Clique em "OK" para ocultar o aviso e corrigir os dados.
![Erro - Campos Obrigatórios Vazios](Prints%20Orquidário/TelaGestaoUsuario6.png)

#### Cenário 3: Interrupção e Abandono do Cadastro
*   **Ação:** Se houver a necessidade de interromper a criação da credencial de um usuário, basta clicar no botão cinza **"Cancelar"**, localizado no rodapé do formulário.
*   **Segurança:** Uma janela de advertência aparecerá para prevenir exclusões acidentais, perguntando: **"Deseja realmente cancelar o cadastro? Obs.: Os dados inseridos nesta tela serão perdidos!"**.
    *   Escolher **"Sim"** encerrará o formulário e limpará tudo o que foi digitado.
    *   Escolher **"Não"**, **"Cancelar"** ou fechar no **'X'** fará com que o alerta desapareça, mantendo a janela aberta para a retomada do trabalho.
![Confirmação de Cancelamento](Prints%20Orquidário/TelaGestaoUsuario7.png)

#### Cenário 4: Modificação de Dados Cadastrais (Edição)
*   **Ação de Seleção:** Para corrigir ou atualizar as informações de um membro da equipe já cadastrado, primeiro encontre-o na tabela e marque o quadrinho de seleção (checkbox) na coluna **"Selecionar"** à esquerda.
![Selecionar Usuário](Prints%20Orquidário/TelaGestaoUsuario8.png)
*   **Atualização de Dados:** Com o registro devidamente marcado e a linha destacada em azul, clique no botão cinza **"Editar"** na parte inferior da tela. A janela de formulário reabrirá trazendo os dados atuais do colaborador. Faça as substituições necessárias nos campos desejados e acione **"Salvar"**. Um pop-up surgirá confirmando que a atualização foi bem-sucedida.
![Editando Informações do Usuário](Prints%20Orquidário/TelaGestaoUsuario9.png)
![Pop-up Alteração realizada com sucesso](Prints%20Orquidário/TelaGestaoUsuario10.png)
![Usuário alterado dentro do sistema](Prints%20Orquidário/TelaGestaoUsuario11.png)
*   **Tentativa sem Seleção:** Se o operador clicar no botão **"Editar"** sem antes marcar um colaborador específico na lista, o sistema exibirá um pop-up de advertência instruindo que a seleção seja feita primeiramente.
![Editar sem Selecionar Usuário](Prints%20Orquidário/TelaGestaoUsuario12.png)

#### Cenário 5: Remoção Definitiva de Usuário
*   **Ação de Seleção:** Assinale a caixa de marcação correspondente ao colaborador que terá seu acesso revogado e seu registro excluído.
*   **Comando de Exclusão:** Pressione o botão cinza **"Excluir"** no rodapé da página. O sistema pedirá uma confirmação de segurança através de um pop-up. 
    *   Optar por **"Não"** ou clicar no **'X'** da janela abortará o processo. 
    *   Confirmar a ação clicando em **"Sim"** apagará permanentemente o usuário do banco de dados, seguido por um pop-up indicando o êxito da exclusão.
![Pop-up de confirmação de exclusão](Prints%20Orquidário/TelaGestaoUsuario13.png)
![Pop-up de exclusão realizada](Prints%20Orquidário/TelaGestaoUsuario14.png)


