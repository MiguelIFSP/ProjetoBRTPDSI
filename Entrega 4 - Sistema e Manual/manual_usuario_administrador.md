# Manual do Usuário – Sistema de Gestão Orquidário

## 1. Tela de Login

A interface de autenticação garante a segurança do sistema, permitindo que apenas colaboradores registrados acessem as funcionalidades. A tela principal apresenta uma caixa centralizada com fundo escuro e bordas douradas, contendo o logotipo do "Orquidário" e o título "Sistema de Gestão" acompanhado do subtítulo "Controle de Sementes e Clientes".

![Tela de Login Inicial](../Entrega%203%20-%20Penúltima%20Entrega/Prints%20Orquidário/TelaLogin1.png)

### Procedimento de Acesso e Cenários de Interação

Nesta tela, o usuário possui áreas específicas onde a interação via clique do mouse ou teclado é possível e obrigatória para o acesso ao sistema. A seguir, detalhamos todos os cenários possíveis de uso:

#### Cenário 1: Preenchimento correto e Acesso bem-sucedido
Para entrar no sistema de forma bem-sucedida, o usuário deve realizar os seguintes passos exatos:
1. **Inserção do E-mail:** Posicione o cursor do mouse e clique com o botão esquerdo dentro da caixa retangular vazia com borda dourada, localizada imediatamente abaixo do texto indicativo **"E-mail"**. Com a caixa selecionada, utilize o teclado para digitar o endereço de e-mail institucional ou pessoal previamente cadastrado no sistema (ex: `user@user`).
2. **Inserção da Senha:** Posicione o cursor do mouse e clique com o botão esquerdo dentro da segunda caixa retangular vazia, localizada imediatamente abaixo do texto indicativo **"Senha"**. Digite a sua senha de acesso. *Nota: Por razões de segurança, os caracteres digitados neste campo serão ocultados visualmente por asteriscos (`****`)*.
3. **Confirmação de Acesso:** Após preencher ambos os campos, posicione o cursor do mouse sobre o botão retangular preenchido na cor amarela que contém a palavra **"Entrar"**. Este botão está localizado logo abaixo da caixa de senha. Clique uma vez com o botão esquerdo. 

![Tela de Login Preenchida](../Entrega%203%20-%20Penúltima%20Entrega/Prints%20Orquidário/TelaLogin2.png)
*Exemplo: Os campos preenchidos corretamente antes do clique no botão "Entrar".*

Se os dados estiverem corretos, o sistema autenticará o usuário e exibirá uma janela com o título "Mensagem". Esta janela contém um ícone azul de informação e o texto de saudação **"Bem-vindo(a),"** seguido do nome do usuário (ex: "Bem-vindo(a), Gustavo"). O usuário deve clicar no botão **"OK"** para fechar a mensagem e prosseguir para a "Página Inicial" do sistema.

![Mensagem de Boas-vindas](../Entrega%203%20-%20Penúltima%20Entrega/Prints%20Orquidário/TelaLogin5.png)

#### Cenário 2: Tentativa de acesso com campos vazios
Este cenário ocorre quando o usuário tenta prosseguir sem informar suas credenciais.
* **Ação:** O usuário deixa os campos de e-mail e senha em branco e clica com o botão esquerdo no botão amarelo **"Entrar"**.
* **Resultado:** O sistema bloqueará o acesso, exibindo uma janela sobreposta com o título "Erro de Login". A janela apresentará um ícone de exclamação vermelho e a mensagem: **"Por favor, preencha o usuário e a senha."**. O usuário deverá clicar no botão **"OK"** para fechar o aviso e preencher os dados corretamente.

![Erro - Campos Vazios](../Entrega%203%20-%20Penúltima%20Entrega/Prints%20Orquidário/TelaLogin6.png)

#### Cenário 3: Tentativa de acesso com usuário não encontrado
Este cenário ocorre quando o usuário preenche o campo de e-mail com uma informação que não consta no banco de dados.
* **Ação:** O usuário insere um e-mail não cadastrado, preenche uma senha qualquer e clica com o botão esquerdo no botão amarelo **"Entrar"**.
* **Resultado:** O sistema bloqueará o acesso. Uma janela de alerta (pop-up) com o título "Erro de Login" e um ícone de exclamação vermelho surgirá no centro da tela, exibindo a mensagem: **"Usuário não encontrado no sistema."**. Para tentar novamente, o usuário deve posicionar o cursor sobre o botão **"OK"** desta janela de erro e clicar com o botão esquerdo para fechá-la.

![Erro - Usuário não encontrado](../Entrega%203%20-%20Penúltima%20Entrega/Prints%20Orquidário/TelaLogin3.png)

#### Cenário 4: Tentativa de acesso com senha incorreta
Este cenário ocorre quando o usuário insere um e-mail válido, mas erra a digitação da senha.
* **Ação:** O usuário preenche o e-mail corretamente, digita a senha errada na caixa inferior e clica com o botão esquerdo no botão amarelo **"Entrar"**.
* **Resultado:** O acesso será negado. O sistema exibirá uma janela de alerta (pop-up) com o título "Erro de Login", contendo a mensagem: **"Senha incorreta."**. O usuário deverá clicar no botão **"OK"** para fechar o aviso e digitar a senha novamente, verificando se a tecla *Caps Lock* está desativada.

![Erro - Senha incorreta](../Entrega%203%20-%20Penúltima%20Entrega/Prints%20Orquidário/TelaLogin4.png)

---

### 1.2. Recuperação e Alteração de Senha

A funcionalidade de alteração de senha permite que o usuário redefina seu acesso caso o tenha esquecido, utilizando um sistema de verificação de segurança em etapas (via e-mail).

#### Cenário 1: Tentativa sem informar e-mail
* **Ação:** O usuário clica no botão cinza **"Alterar Senha"** deixando o campo "E-mail" da tela de login em branco.
* **Resultado:** O sistema alertará que o usuário precisa ser identificado primeiro. Um pop-up exibirá a mensagem: **"Digite um e-mail na tela de login para poder alterar a senha!"**. O usuário deve clicar em "OK" ou no 'X' para fechar e preencher o seu e-mail.

![Aviso - Informar e-mail](../Entrega%203%20-%20Penúltima%20Entrega/Prints%20Orquidário/TelaTrocaSenha1.png)

#### Cenário 2: Tentativa com e-mail inválido ou não cadastrado
* **Ação:** O usuário preenche o campo "E-mail" com um endereço incorreto ou inexistente no sistema e clica em **"Alterar Senha"**.
* **Resultado:** Um pop-up de erro surgirá com a mensagem: **"Não foi encontrado um usuário com esse e-mail no sistema! Por favor, corrija o e-mail inserido na tela de Login e caso o erro persista entre em contato com um usuário Administrador do Sistema!"**. O usuário deve clicar em "OK" para fechar a janela e corrigir a digitação.

![Erro - E-mail incorreto](../Entrega%203%20-%20Penúltima%20Entrega/Prints%20Orquidário/TelaTrocaSenha2.png)

#### Cenário 3: Solicitação válida e envio de código
* **Ação:** Com um e-mail válido devidamente preenchido na tela inicial, o usuário clica em **"Alterar Senha"**.
* **Resultado:** O sistema identificará o usuário e confirmará a ação com um pop-up informando: **"Enviando um código de verificação no e-mail..."**. Após alguns segundos o código será enviado pelo e-mail e o pop-up será fechado.   

![Aviso - Código enviado](../Entrega%203%20-%20Penúltima%20Entrega/Prints%20Orquidário/TelaTrocaSenha3.png)

#### Cenário 4: Validação do Código de Segurança
* Após a confirmação do envio, um e-mail será enviado para o usuário e uma nova janela surgirá solicitando a digitação do código recebido.
  
![Tela de Inserção de Código](../Entrega%203%20-%20Penúltima%20Entrega/Prints%20Orquidário/TelaTrocaSenha4.png)
![Erro - Código Vazio](../Entrega%203%20-%20Penúltima%20Entrega/Prints%20Orquidário/TelaTrocaSenha6.png)

* **Código Inválido ou em branco:** Se o PIN digitado estiver incorreto, a validação falhará e a mensagem exibida será: **"Código inválido! Por favor, insira o PIN correto!"**.

![Erro - Código Inválido](../Entrega%203%20-%20Penúltima%20Entrega/Prints%20Orquidário/TelaTrocaSenha7.png)

* **Cancelamento:** Se, em qualquer momento desta etapa, o usuário clicar no botão **"Cancelar"**, o sistema pedirá uma confirmação: **"Atenção: Deseja cancelar a alteração de senha?"**. Clicar em "Sim" encerra o processo de recuperação e anula o código enviado por e-mail, retorna imediatamente à tela de login; clicar em **"Não"** ou **X**, retorna para o pop-up anterior.

![Aviso - Cancelar Alteração](../Entrega%203%20-%20Penúltima%20Entrega/Prints%20Orquidário/TelaTrocaSenha5.png)

#### Cenário 5: Redefinição da Senha
* Ao inserir o código corretamente e confirmar, o usuário terá acesso à tela final de redefinição.
* **Preenchimento:** O usuário deve digitar a sua nova credencial no campo **"Nova Senha"** e repeti-la de forma idêntica no campo **"Confirmar Senha"**.
* **Senhas Divergentes:** Se as senhas digitadas nos dois campos não forem rigorosamente iguais ao clicar no botão "Alterar", o sistema não realizará a troca até que as senhas estejam condizentes.

![Tela de Nova Senha](../Entrega%203%20-%20Penúltima%20Entrega/Prints%20Orquidário/TelaTrocaSenha8.png)

* **Cancelamento:** Se, em qualquer momento desta etapa, o usuário clicar no botão **"Cancelar"**, o sistema pedirá uma confirmação: **"Deseja realmente cancelar?"**. Caso o usuário cancele clicando em "Sim", encerra o processo de recuperação e retorna imediatamente à tela de login anulando o código enviado por e-mail; clicar em **"Não"** ou **X**, retorna para o pop-up anterior.

![Aviso - Cancelar nova senha](../Entrega%203%20-%20Penúltima%20Entrega/Prints%20Orquidário/TelaTrocaSenha9.png)

* **Sucesso na Redefinição:** Com as senhas idênticas, ao clicar em **"Alterar"**, o sistema processará a mudança no banco de dados e exibirá o pop-up de êxito: **"Senha alterada com sucesso! Você já pode usar a nova senha para acessar o sistema."**. O processo é finalizado e o usuário é redirecionado para realizar o login com sua nova senha.

![Sucesso - Senha alterada](../Entrega%203%20-%20Penúltima%20Entrega/Prints%20Orquidário/TelaTrocaSenha10.png)

---

## 2. Página Inicial

A página inicial constitui a interface principal do sistema, sendo o ponto de partida central para a navegação em todos os módulos disponíveis. 

![Tela Inicial Principal](../Entrega%203%20-%20Penúltima%20Entrega/Prints%20Orquidário/PaginaInicial1.png)

### Cenários de Interação
No centro da tela, sob o título "Controle de Sementes e Clientes", o sistema apresenta grandes botões quadrados compostos por ícones ilustrativos dourados e textos indicativos. O usuário deve interagir com eles da seguinte forma:

1. **Acesso ao Módulo de Sementes:** Posicione o cursor do mouse sobre o botão com o ícone de um pacote de sementes e o texto **"Sementes"**. Clique uma vez com o botão esquerdo. O sistema carregará a tela de gestão do inventário de sementes.
2. **Acesso ao Módulo de Plantas:** Posicione o cursor do mouse sobre o botão com o ícone de uma planta e o texto **"Plantas"**. Clique uma vez com o botão esquerdo. O sistema acessará a tela de gestão de inventário botânico de plantas.
3. **Acesso ao Módulo de Cruzamentos:** Posicione o cursor do mouse sobre o botão com o ícone de mãos segurando uma muda e o texto **"Cruzamentos"**. Clique uma vez com o botão esquerdo para acessar a área de registro de hibridizações.
4. **Acesso ao Módulo de Usuários:** Posicione o cursor do mouse sobre o botão com o ícone de três pessoas e o texto **"Usuários"**. Clique com o botão esquerdo para abrir a tela de gerenciamento da equipe e controle de acessos.
5. **Acesso ao Módulo de Clientes:** Posicione o cursor do mouse sobre o botão com o ícone de um perfil de pessoa e o texto **"Clientes"**. Clique uma vez com o botão esquerdo para abrir a interface de cadastro e gestão da base de clientes do orquidário.

---

## 3. Tela de Sementes

Esta área é dedicada exclusivamente ao controle de estoque e arquivamento dos lotes de sementes armazenados no orquidário. A interface disponibiliza um menu de navegação no topo, um campo de busca para localização rápida, uma tabela centralizada que lista os registros e botões de comando no rodapé.

![Tela de Controle de Sementes Inicial](../Entrega%203%20-%20Penúltima%20Entrega/Prints%20Orquidário/TelaSementes1.png)

### Cenários de Interação

#### Cenário 1: Navegação e Filtragem de Dados
* **Menu Superior:** Permite o direcionamento imediato para os módulos de "Usuários", "Plantas", "Cruzamentos", "Clientes" ou retornar à "Página Inicial" através dos botões situados no canto superior direito.
* **Busca Dinâmica:** O operador pode digitar termos específicos no campo **"Pesquise por nome ou espécie"**; a tabela filtrará e exibirá os lotes correspondentes em tempo real.

#### Cenário 2: Inclusão de Nova Semente (Fluxo de Sucesso)
* **Abertura do Formulário:** O processo se inicia ao clicar no botão amarelo **"Nova Semente"**, localizado no rodapé da interface. Uma janela modal centralizada será aberta com os campos limpos.

![Formulário de Nova Semente Vazio](../Entrega%203%20-%20Penúltima%20Entrega/Prints%20Orquidário/TelaSementes2.png)

* **Inserção de Imagem:** No quadro superior do formulário com a instrução *"Clique no campo acima para adicionar ou alterar a foto"*, o usuário deve dar um clique com o botão esquerdo. O explorador de arquivos do computador será aberto para a busca e seleção da fotografia do lote.
* **Preenchimento dos Dados:** O operador digita as especificações nos campos textuais: **Nome**, **Espécie**, **Quantidade**, **Data de Coleta** (obedecendo ao formato `DD/MM/AAAA`) e **Origem**.

![Formulário Preenchido com Imagem e Textos](../Entrega%203%20-%20Penúltima%20Entrega/Prints%20Orquidário/TelaSementes4.png)

![Seleção do Grau de Viabilidade](../Entrega%203%20-%20Penúltima%20Entrega/Prints%20Orquidário/TelaSementes5.png)

* **Definição da Viabilidade:** No campo **Viabilidade**, aciona-se a lista suspensa (*dropdown*) para classificar o potencial de germinação do lote, escolhendo entre **Alta**, **Média** ou **Baixa**.

![Pop-up de Sucesso no Cadastro](../Entrega%203%20-%20Penúltima%20Entrega/Prints%20Orquidário/TelaSementes5,5.png)

* **Salvamento:** O usuário clica no botão amarelo **"Salvar"**. O sistema validará a transação e exibirá a caixa de confirmação com a mensagem: **"Semente cadastrada com sucesso no estoque!"**.

![Estoque Atualizado com a Nova Semente](../Entrega%203%20-%20Penúltima%20Entrega/Prints%20Orquidário/TelaSementes6.png)

* **Conclusão:** Ao clicar em **"OK"**, a janela modal é encerrada automaticamente e a tabela de estoque recarrega, passando a exibir o novo lote listado.


#### Cenário 3: Validações e Bloqueios de Preenchimento
* **Campos Obrigatórios Pendentes:** Se o operador clicar em "Salvar" deixando caixas de texto em branco ou sem anexar a fotografia, o sistema impedirá o envio e emitirá o alerta: **"Por favor, preencha todos os dados corretamente."**. Pressione "OK" para retornar ao formulário e concluir a digitação.

![Alerta de Preenchimento Obrigatório Incompleto](../Entrega%203%20-%20Penúltima%20Entrega/Prints%20Orquidário/TelaSementes8.png)

* **Erro de Formatação de Data:** Caso a "Data de Coleta" seja inserida fora do padrão cronológico aceito, o sistema disparará a advertência: **"Data inválida! Use o formato DD/MM/AAAA"**.

![Alerta de Formato de Data Inválido](../Entrega%203%20-%20Penúltima%20Entrega/Prints%20Orquidário/TelaSementes9.png)

#### Cenário 4: Interrupção e Descarte de Cadastro
* **Comando de Desistência:** Durante a criação de um lote, o operador decide abortar a tarefa clicando no botão cinza **"Cancelar"**.
* **Trava de Proteção:** O sistema interceptará a ação abrindo a caixa de diálogo: **"Deseja realmente cancelar o cadastro? Obs.: Os dados inseridos nesta tela serão perdidos!"**.
  * O clique em **"Sim"** descarta as edições e fecha a janela modal.
  * O clique em **"Não"**, **"Cancelar"** ou no **'X'** ignora o alerta e mantém o formulário aberto para a continuação do trabalho.

![Confirmação de Cancelamento de Operação](../Entrega%203%20-%20Penúltima%20Entrega/Prints%20Orquidário/TelaSementes7.png)

#### Cenário 5: Alteração de Lote Existente (Edição)
* **Tentativa sem Item Selecionado:** Se o usuário clicar no botão **"Editar"** sem marcar nenhuma checkbox na tabela, o sistema impede o avanço e exibe a mensagem de aviso: **"Selecione uma semente para editar."**.
* **Formulário de Edição Carregado:** Ao selecionar devidamente o registro desejado na tabela e clicar em **"Editar"**, a janela modal **"Editar Semente"** é exibida, trazendo todos os dados previamente cadastrados e a imagem atual do lote para modificação.

![TelaSementes11.png](../Entrega%203%20-%20Penúltima%20Entrega/Prints%20Orquidário/TelaSementes11.png)

* **Cancelamento na Edição:** Se o operador clicar em **"Cancelar"** após ter alterado alguma informação na janela de edição, o sistema exibe a mesma caixa de diálogo protetiva para confirmar se ele deseja descartar as novas alterações.

![TelaSementes15.png](../Entrega%203%20-%20Penúltima%20Entrega/Prints%20Orquidário/TelaSementes15.png)

* **Sucesso na Atualização:** Ao concluir as modificações e clicar em **"Salvar"**, a modal exibe a notificação de êxito: **"Semente atualizada com sucesso no estoque!"**. O usuário clica em **"OK"** para retornar à tabela atualizada.

![TelaSementes16.png](../Entrega%203%20-%20Penúltima%20Entrega/Prints%20Orquidário/TelaSementes16.png)

#### Cenário 6: Exclusão de Lote do Estoque
* **Tentativa sem Item Selecionado:** Se o botão **"Excluir"** for acionado sem que haja algum registro marcado na tabela, o sistema bloqueia a ação exibindo o alerta: **"Selecione pelo menos uma semente na caixa para excluir."**.

![TelaSementes12.png](../Entrega%203%20-%20Penúltima%20Entrega/Prints%20Orquidário/TelaSementes12.png)

* **Confirmação de Deleção:** Quando um item está selecionado e o botão **"Excluir"** é clicado, uma caixa de texto é aberta exibindo o aviso de segurança nominal: **"Deseja realmente excluir o cadastro com nome [Nome da Semente]?"**.

![TelaSementes17.png](../Entrega%203%20-%20Penúltima%20Entrega/Prints%20Orquidário/TelaSementes17.png)

* **Sucesso na Exclusão:** Se o operador confirmar a exclusão clicando em **"Sim"**, o registro é apagado do banco de dados e a mensagem de confirmação final é apresentada: **"Semente(s) excluída(s) com sucesso do estoque!"**.

![TelaSementes18.png](../Entrega%203%20-%20Penúltima%20Entrega/Prints%20Orquidário/TelaSementes18.png)

---

## 4. Tela de Plantas

Esta interface concentra o banco de dados e o gerenciamento das plantas do orquidário. A tela exibe uma barra de navegação superior, uma barra de pesquisa para filtragem rápida, uma tabela central listando os itens e botões de ação na parte inferior.

![Tela Principal de Plantas Inicial](../Entrega%203%20-%20Penúltima%20Entrega/Prints%20Orquidário/TelaPlantas1.png)

### Cenários de Interação

#### Cenário 1: Visualização e Navegação
* **Barra Superior:** Permite alternar rapidamente entre as telas de "Usuários", "Sementes", "Cruzamentos", "Clientes" ou retornar à "Página Inicial" através de cliques nos botões localizados no canto superior direito.
* **Tabela de Dados:** Exibe a lista de plantas cadastradas. O usuário pode utilizar a caixa **"Pesquise por nome ou espécie"** para filtrar os resultados em tempo real.

#### Cenário 2: Cadastro de Nova Planta (Fluxo de Sucesso)
* **Início do Cadastro:** Clique no botão amarelo **"Nova Planta"** na parte inferior da tela para abrir a janela de cadastro. A modal surgirá centralizada com os campos limpos.

![Formulário de Nova Planta Vazio](../Entrega%203%20-%20Penúltima%20Entrega/Prints%20Orquidário/TelaPlantas2.png)

* **Upload de Foto:** Na janela "Nova Planta", há um quadrado grande com a instrução *"Clique no campo acima para adicionar ou alterar a foto"*. Ao clicar com o botão esquerdo nele, o sistema abre a janela do explorador de arquivos do sistema operacional.

![Explorador de Arquivos para Upload de Imagem](../Entrega%203%20-%20Penúltima%20Entrega/Prints%20Orquidário/TelaPlantas4.png)

* **Preenchimento de Dados:** O usuário seleciona a imagem da orquídea desejada e preenche os campos de texto estruturados: **Nome**, **Espécie**, **Saúde**, **Data de Aquisição** e **Origem**. No campo **"Estágio"**, utiliza-se o menu suspenso (*dropdown*) para selecionar a maturação da planta (*Muda*, *Jovem*, *Pré-florações* ou *Adulta*).

![Formulário Preenchido com Menu Suspenso Ativo](../Entrega%203%20-%20Penúltima%20Entrega/Prints%20Orquidário/TelaPlantas5.png)

![Formulário Finalizado com Dados Preenchidos](../Entrega%203%20-%20Penúltima%20Entrega/Prints%20Orquidário/TelaPlantas5,5.png)

* **Confirmação:** Após preencher os dados e revisar a foto, clique no botão **"Salvar"**. O sistema exibirá uma janela de mensagem pop-up confirmando o sucesso da operação.

![Pop-up de Sucesso no Cadastro](../Entrega%203%20-%20Penúltima%20Entrega/Prints%20Orquidário/TelaPlantas7.png)

* **Conclusão:** O usuário clica em **"OK"**, a janela fecha e o novo registro aparece destacado na tabela principal.

![Tabela Atualizada com o Novo Registro](../Entrega%203%20-%20Penúltima%20Entrega/Prints%20Orquidário/TelaPlantas8.png)

#### Cenário 3: Validações e Mensagens de Erro de Data
* **Erro de Formatação:** Caso a data de aquisição seja digitada fora do padrão aceito pelo sistema ou de forma descritiva por extenso durante o cadastro, o sistema impedirá o salvamento exibindo o alerta: **"Data inválida! Use o formato DD/MM/AAAA"**.

![Alerta de Formato de Data Inválido](../Entrega%203%20-%20Penúltima%20Entrega/Prints%20Orquidário/TelaPlantas3.png)

#### Cenário 4: Cancelamento de Cadastro
* **Ação:** Caso o usuário decida interromper o cadastro e clique no botão **"Cancelar"** no meio do processo, o sistema interceptará a ação por segurança.
* **Resultado:** Uma janela de confirmação surgirá na tela questionando a intenção do operador. Clicando em **"Sim"**, a janela fecha e os dados são descartados.

![Confirmação de Cancelamento de Cadastro](../Entrega%203%20-%20Penúltima%20Entrega/Prints%20Orquidário/TelaPlantas6.png)

#### Cenário 5: Atualização de Planta Existente (Edição)
* **Tentativa sem Seleção:** Se o usuário clicar no botão **"Editar"** sem marcar a caixa de seleção de nenhuma planta na tabela, o sistema impede o avanço através do aviso: **"Selecione uma planta para editar."**.

![Alerta de Necessidade de Seleção para Edição](../Entrega%203%20-%20Penúltima%20Entrega/Prints%20Orquidário/TelaPlantas9.png)

* **Abertura da Edição:** Com o registro devidamente marcado na coluna "Selecionar", o usuário clica em **"Editar"** para abrir o formulário com os dados e a foto atual da planta carregados.

![Formulário de Edição Carregado com Dados da Planta](../Entrega%203%20-%20Penúltima%20Entrega/Prints%20Orquidário/TelaPlantas11.png)

* **Cancelamento na Edição:** Se o operador clicar em **"Cancelar"** após ter realizado alguma alteração na janela de edição, o sistema exibe a caixa de diálogo protetiva para confirmar se deseja descartar as modificações.

![Confirmação de Cancelamento de Edição](../Entrega%203%20-%20Penúltima%20Entrega/Prints%20Orquidário/TelaPlantas12.png)

* **Sucesso na Atualização:** Ao concluir as edições e clicar em **"Salvar"**, a modal exibe a notificação de êxito: **"Planta atualizada com sucesso no estoque!"**.

![Pop-up de Sucesso na Atualização da Planta](../Entrega%203%20-%20Penúltima%20Entrega/Prints%20Orquidário/TelaPlantas13.png)

#### Cenário 6: Remoção de Registro (Exclusão)
* **Tentativa sem Seleção:** Se o botão **"Excluir"** for acionado sem que haja algum registro marcado com a *checkbox* na tabela, o sistema bloqueia a ação exibindo o alerta: **"Selecione pelo menos uma planta na caixa para excluir."**.

![Alerta de Necessidade de Seleção para Exclusão](../Entrega%203%20-%20Penúltima%20Entrega/Prints%20Orquidário/TelaPlantas10.png)

* **Confirmação e Deleção:** Quando um item está selecionado e o botão **"Excluir"** é clicado, uma caixa de diálogo é aberta exibindo o aviso de segurança nominal. Ao confirmar a transação no botão "Sim", o registro é permanentemente removido e o sistema notifica a conclusão: **"Planta(s) excluída(s) com sucesso do estoque!"**.

![Pop-up Final de Sucesso na Exclusão](../Entrega%203%20-%20Penúltima%20Entrega/Prints%20Orquidário/TelaPlantas14.png)

---

## 5. Tela de Controle de Cruzamentos

Este módulo destina-se ao registro minucioso das hibridizações realizadas no orquidário. É importante destacar uma regra de negócio fundamental do sistema: **só é possível realizar o registro de um novo cruzamento se houver, no mínimo, 1 (uma) planta cadastrada previamente no estoque**.

A tela principal exibe uma tabela de controle contendo as colunas: **Selecionar, Código, Matriz, Doadora, Obs. Matriz, Obs. Doadora** e **Data de Cadastro**, além dos botões de comando situados no rodapé.

![Tela de Controle de Cruzamentos Inicial](../Entrega%203%20-%20Penúltima%20Entrega/Prints%20Orquidário/TelaCruzamento1.png)

### Cenários de Interação

#### Cenário 1: Cadastro de Novo Cruzamento
* **Ação de Abertura:** Clique com o botão esquerdo no botão amarelo **"Novo Cruzamento"**, localizado na parte inferior da tela. Uma janela modal sobreposta será aberta com os campos de entrada limpos.

![Formulário de Novo Cruzamento Vazio](../Entrega%203%20-%20Penúltima%20Entrega/Prints%20Orquidário/TelaCruzamento2.png)

* **Seleção de Plantas e Preenchimento Automático:** A interface é dividida em duas seções idênticas para a definição da planta **Matriz** e da planta **Doadora**. Ao clicar no menu suspenso **"Nome"** e selecionar uma orquídea, **o sistema puxa e preenche automaticamente a sua respectiva Espécie e Viabilidade**, consultando o banco de dados em tempo real.

![Seleção de Plantas e Carregamento Automático](../Entrega%203%20-%20Penúltima%20Entrega/Prints%20Orquidário/TelaCruzamento3.png)

* **Datas e Observações:** O operador preenche as datas de acompanhamento e utiliza as caixas de **"Observação"** de cada planta para registrar particularidades do cultivo (ex: *"Roxa, necessita regar diariamente"* ou *"Manter em ambiente frio"*).
* **Salvamento:** Com os dados definidos, clique no botão amarelo **"Salvar"**. O sistema validará as informações e emitirá o pop-up de confirmação: **"Cruzamento registrado!"**.

![Cruzamento Registrado com Sucesso](../Entrega%203%20-%20Penúltima%20Entrega/Prints%20Orquidário/TelaCruzamento4.png)

* **Finalização:** Clique em **"OK"** na mensagem de sucesso. A janela modal será fechada e a tabela principal recarregará imediatamente, exibindo o novo cruzamento na lista.

![Novo Cruzamento Listado na Tabela](../Entrega%203%20-%20Penúltima%20Entrega/Prints%20Orquidário/TelaCruzamento5.png)

#### Cenário 2: Abandono e Cancelamento do Cadastro
* **Ação de Cancelamento:** Se durante a criação de um cruzamento o operador decidir desistir do processo, basta clicar no botão cinza **"Cancelar"**.
* **Trava de Segurança:** Um alerta de confirmação surgirá no centro da interface: **"Deseja realmente cancelar o cadastro? Obs.: Os dados inseridos nesta tela serão perdidos!"**.
  * Clicar em **"Sim"** descarta as informações preenchidas e fecha a modal.
  * Clicar em **"Não"**, **"Cancelar"** ou no **'X'** oculta o aviso e mantém o formulário aberto para a continuação da digitação.

![Confirmação de Cancelamento de Cadastro](../Entrega%203%20-%20Penúltima%20Entrega/Prints%20Orquidário/TelaCruzamento7.png)

#### Cenário 3: Edição de Cruzamento Existente
* **Tentativa sem Seleção Prévia:** Caso o usuário clique no botão cinza **"Editar"** sem ter assinalado nenhum item na tabela, o sistema impedirá a ação e exibirá a advertência: **"Selecione um cruzamento na caixa para editar."**. Pressione "OK" para fechar.

![Aviso - Editar sem Selecionar Item](../Entrega%203%20-%20Penúltima%20Entrega/Prints%20Orquidário/TelaCruzamento9.png)

* **Edição Concluída:** Marque a *checkbox* da linha correspondente ao cruzamento que deseja alterar e clique em **"Editar"**. O formulário reabrirá carregando as observações e datas atuais. Faça as modificações e acione **"Salvar"**, disparando a notificação: **"Edição do cruzamento salva com sucesso!"**.

![Sucesso na Edição do Registro](../Entrega%203%20-%20Penúltima%20Entrega/Prints%20Orquidário/TelaCruzamento8.png)

* **Cancelamento da Edição:** Se o usuário abrir a tela de edição de um registro e clicar em **"Cancelar"**, a mesma trava de segurança será acionada: **"Deseja realmente cancelar o cadastro? Obs.: Os dados inseridos nesta tela serão perdidos!"**. Optar por "Sim" ignora as edições em andamento e devolve o usuário à tabela principal.

![Confirmação de Cancelamento de Edição](../Entrega%203%20-%20Penúltima%20Entrega/Prints%20Orquidário/TelaCruzamento6.png)

#### Cenário 4: Exclusão de Cruzamento
* **Tentativa de Exclusão sem Seleção:** Acionar o botão cinza **"Excluir"** com a tabela inteiramente desmarcada gerará o alerta impeditivo: **"Selecione pelo menos um cruzamento na caixa para excluir."**. Dê "OK" para fechar.

![Aviso - Excluir sem Selecionar Item](../Entrega%203%20-%20Penúltima%20Entrega/Prints%20Orquidário/TelaCruzamento10.png)

* **Comando de Exclusão:** Marque a caixa de seleção da linha que deverá ser removida e clique em **"Excluir"**. 
* **Confirmação de Segurança:** O sistema exigirá a validação da transação através da pergunta: **"Deseja realmente cancelar e excluir este cruzamento?"**.
  * Escolher **"Não"** ou fechar no **'X'** aborta a ordem e mantém o registro intacto no banco.
  * Confirmar clicando em **"Sim"** prossegue com a deleção.

![Pop-up de Confirmação de Exclusão](../Entrega%203%20-%20Penúltima%20Entrega/Prints%20Orquidário/TelaCruzamento11.png)

* **Confirmação de Êxito:** Imediatamente após o "Sim", o sistema exibirá a notificação final confirmando a exclusão definitiva do cruzamento.

![Cruzamento Excluído com Sucesso](../Entrega%203%20-%20Penúltima%20Entrega/Prints%20Orquidário/TelaCruzamento12.png)

---

## 6. Tela de Controle de Clientes

Esta interface é responsável por listar todos os clientes cadastrados no sistema, exibindo informações essenciais na tabela central, como Nome, E-mail e CPF.

![Tela de Gestão de Clientes](../Entrega%203%20-%20Penúltima%20Entrega/Prints%20Orquidário/TelaGestaoClientes1.png)

### Cenários de Interação

#### Cenário 1: Cadastro de Novo Cliente
* **Abertura do Formulário:** Para adicionar um cliente ao sistema, posicione o cursor e clique com o botão esquerdo no botão amarelo **"Novo Cliente"**, localizado na parte inferior da tela. Um pop-up será aberto para o registro das informações.

![Formulário de Novo Cliente Vazio](../Entrega%203%20-%20Penúltima%20Entrega/Prints%20Orquidário/TelaGestaoClientes2.png)

* **Preenchimento de Dados:** O usuário deve clicar nas caixas de texto e preencher as informações solicitadas. 
* **Validação Obrigatória:** Os campos **Nome** e **CPF** são estritamente obrigatórios e devem ser preenchidos para que o sistema permita o prosseguimento.

![Formulário de Novo Cliente Preenchido](../Entrega%203%20-%20Penúltima%20Entrega/Prints%20Orquidário/TelaGestaoClientes3.png)

* **Finalização:** Após o preenchimento, o usuário deve selecionar o botão amarelo **"Salvar"**. O sistema validará a ação e exibirá uma mensagem de confirmação: **"Cliente cadastrado com sucesso no sistema!"**. Ao clicar em "OK", o usuário retorna à tela inicial, onde o cliente recém-criado já constará na tabela.

![Mensagem de Sucesso](../Entrega%203%20-%20Penúltima%20Entrega/Prints%20Orquidário/TelaGestaoClientes4.png)
![Cliente Adicionado na Lista](../Entrega%203%20-%20Penúltima%20Entrega/Prints%20Orquidário/TelaGestaoClientes5.png)

#### Cenário 2: Erro ao Não Preencher Campos Obrigatórios
* **Ação:** Caso o usuário deixe de preencher os campos obrigatórios (Nome e CPF) e tente clicar no botão **"Salvar"**.
* **Resultado:** O sistema interceptará a ação e subirá um pop-up de erro com a mensagem: **"Por favor, preencha os campos obrigatórios (Nome e CPF) com dados reais."**. Não será possível realizar o cadastro até que a pendência seja resolvida. O usuário deve clicar em "OK" para fechar o aviso e completar os dados.

![Erro - Campos Obrigatórios Vazios](../Entrega%203%20-%20Penúltima%20Entrega/Prints%20Orquidário/TelaGestaoClientes7.png)

#### Cenário 3: Cancelamento e Descarte de Dados
* **Ação:** Caso o usuário decida abortar o processo de cadastro de um cliente, ele deve clicar no botão cinza **"Cancelar"** no rodapé do formulário.
* **Segurança:** Para evitar a perda acidental de dados, o sistema exibirá um pop-up de confirmação alertando: **"Deseja realmente cancelar o cadastro? Obs.: Os dados inseridos nesta tela serão perdidos!"**.
    * Ao clicar em **"Sim"**, o formulário é fechado e todas as informações digitadas são apagadas.
    * Ao clicar em **"Não"**, **"Cancelar"** ou no **'X'** da janela, o aviso se fecha e o usuário retorna exatamente de onde parou no formulário.

![Confirmação de Cancelamento](../Entrega%203%20-%20Penúltima%20Entrega/Prints%20Orquidário/TelaGestaoClientes6.png)

#### Cenário 4: Edição de Registro Existente
* **Ação de Seleção:** Para atualizar os dados de um cliente já cadastrado, localize-o na tabela e marque a caixa de seleção (*checkbox*) na coluna **"Selecionar"** à esquerda.

![Selecionar Cliente](../Entrega%203%20-%20Penúltima%20Entrega/Prints%20Orquidário/TelaGestaoClientes8.png)

* **Modificação:** Com a linha devidamente destacada, clique no botão cinza **"Editar"** na parte inferior da tela. O formulário será reaberto com todas as informações atuais do cliente. Basta alterar os campos de texto desejados e clicar em **"Salvar"** para registrar a mudança. Aparecerá um pop-up mostrando que as alterações foram realizadas com sucesso.

![Editando Informações do Cliente](../Entrega%203%20-%20Penúltima%20Entrega/Prints%20Orquidário/TelaGestaoClientes9.png)
![Pop-up Alteração realizada com sucesso](../Entrega%203%20-%20Penúltima%20Entrega/Prints%20Orquidário/TelaGestaoClientes10.png)
![Cliente alterado dentro do sistema](../Entrega%203%20-%20Penúltima%20Entrega/Prints%20Orquidário/TelaGestaoClientes11.png)

* **Tentativa sem Seleção:** Clicar no botão **"Editar"** sem selecionar um cliente resultará em um pop-up alertando ao usuário para assinalar o cliente desejado antes de tentar alterar.

![Editar sem Selecionar Cliente](../Entrega%203%20-%20Penúltima%20Entrega/Prints%20Orquidário/TelaGestaoClientes14.png)

#### Cenário 5: Exclusão de Registro
* **Ação de Seleção:** Marque a caixa de seleção ao lado do cliente que deseja remover do banco de dados.
* **Comando de Exclusão:** Clique no botão cinza **"Excluir"** na parte inferior da interface. O sistema emitirá um pop-up de segurança para confirmar a exclusão. Selecionando **"Não"** ou **'X'**, o processo será abortado. Confirmando a ação no botão **"Sim"**, o cadastro do cliente será permanentemente deletado e um pop-up confirmando a transação aparecerá.

![Pop-up de confirmação de exclusão](../Entrega%203%20-%20Penúltima%20Entrega/Prints%20Orquidário/TelaGestaoClientes12.png)
![Pop-up de exclusão realizada](../Entrega%203%20-%20Penúltima%20Entrega/Prints%20Orquidário/TelaGestaoClientes13.png)

---

## 7. Tela de Controle de Usuários

Este módulo é dedicado exclusivamente ao gerenciamento da equipe que possui acesso ao sistema. A tela principal apresenta uma listagem completa dos colaboradores, destacando dados fundamentais e sigilosos na tabela central, tais como E-mail, Nível de Acesso e CPF.

![Tela de Gestão de Usuários](../Entrega%203%20-%20Penúltima%20Entrega/Prints%20Orquidário/TelaGestaoUsuario1.png)

### Cenários de Interação

#### Cenário 1: Inclusão de Novo Colaborador (Cadastro)
* **Abertura do Formulário:** Para conceder acesso a um novo membro da equipe, clique no botão amarelo **"Novo Usuário"**, situado na área inferior da tela. Uma janela sobreposta surgirá para a inserção dos dados cadastrais.

![Formulário de Novo Usuário Vazio](../Entrega%203%20-%20Penúltima%20Entrega/Prints%20Orquidário/TelaGestaoUsuario2.png)

* **Preenchimento de Dados e Nível de Acesso:** O administrador deve interagir com os campos de texto, fornecendo as credenciais e informações pessoais do colaborador. Note que todos os campos apresentados são de preenchimento obrigatório. Além disso, é imprescindível definir os privilégios da conta através do menu suspenso **"Nível de acesso"**, escolhendo entre as funções de **"Administrador"** ou **"Operador"**.

![Formulário de Novo Usuário Preenchido](../Entrega%203%20-%20Penúltima%20Entrega/Prints%20Orquidário/TelaGestaoUsuario3.png)
![Seleção do nível de acesso](../Entrega%203%20-%20Penúltima%20Entrega/Prints%20Orquidário/TelaGestaoUsuario3,5.png)

* **Finalização:** Com o formulário devidamente completado, clique no botão amarelo **"Salvar"**. O sistema fará a validação e emitirá a mensagem: **"Usuário cadastrado com sucesso no sistema!"**. Pressione "OK" para retornar à listagem, onde o novo colaborador já estará visível e apto a fazer login.

![Mensagem de Sucesso](../Entrega%203%20-%20Penúltima%20Entrega/Prints%20Orquidário/TelaGestaoUsuario4.png)
![Usuário Adicionado na Lista](../Entrega%203%20-%20Penúltima%20Entrega/Prints%20Orquidário/TelaGestaoUsuario5.png)

#### Cenário 2: Bloqueio por Campos Incompletos
* **Ação:** Ocorre se o administrador tentar finalizar o cadastro (clicando em **"Salvar"**) omitindo qualquer uma das informações exigidas no formulário ou sem definir o cargo.
* **Resultado:** O sistema impedirá a gravação e alertará o operador através de um pop-up de erro com o texto: **"Por favor, preencha todos os campos com os dados reais do novo usuário."** (ou solicitando a escolha do nível de acesso). O processo não avançará até que a pendência seja resolvida. Clique em "OK" para ocultar o aviso e corrigir os dados.

![Erro - Campos Obrigatórios Vazios](../Entrega%203%20-%20Penúltima%20Entrega/Prints%20Orquidário/TelaGestaoUsuario6.png)

#### Cenário 3: Interrupção e Abandono do Cadastro
* **Ação:** Se houver a necessidade de interromper a criação da credencial de um usuário, basta clicar no botão cinza **"Cancelar"**, localizado no rodapé do formulário.
* **Segurança:** Uma janela de advertência aparecerá para prevenir perdas acidentais, perguntando: **"Deseja realmente cancelar o cadastro? Obs.: Os dados inseridos nesta tela serão perdidos!"**.
    * Escolher **"Sim"** encerrará o formulário e limpará tudo o que foi digitado.
    * Escolher **"Não"**, **"Cancelar"** ou fechar no **'X'** fará com que o alerta desapareça, mantendo a janela aberta para a retomada do trabalho.

![Confirmação de Cancelamento](../Entrega%203%20-%20Penúltima%20Entrega/Prints%20Orquidário/TelaGestaoUsuario7.png)

#### Cenário 4: Modificação de Dados Cadastrais (Edição)
* **Ação de Seleção:** Para corrigir ou atualizar as informações de um membro da equipe já cadastrado, primeiro encontre-o na tabela e marque o quadrinho de seleção (*checkbox*) na coluna **"Selecionar"** à esquerda.
  
![Selecionar Usuário](../Entrega%203%20-%20Penúltima%20Entrega/Prints%20Orquidário/TelaGestaoUsuario8.png)

* **Atualização de Dados:** Com o registro devidamente marcado e a linha destacada em azul, clique no botão cinza **"Editar"** na parte inferior da tela. A janela de formulário reabrirá trazendo os dados atuais do colaborador. Faça as substituições necessárias nos campos desejados e acione **"Salvar"**. Um pop-up surgirá confirmando que a atualização foi bem-sucedida.

![Editando Informações do Usuário](../Entrega%203%20-%20Penúltima%20Entrega/Prints%20Orquidário/TelaGestaoUsuario9.png)
![Pop-up Alteração realizada com sucesso](../Entrega%203%20-%20Penúltima%20Entrega/Prints%20Orquidário/TelaGestaoUsuario10.png)
![Usuário alterado dentro do sistema](../Entrega%203%20-%20Penúltima%20Entrega/Prints%20Orquidário/TelaGestaoUsuario11.png)

* **Tentativa sem Seleção:** Se o operador clicar no botão **"Editar"** sem antes marcar um colaborador específico na lista, o sistema exibirá um pop-up de advertência instruindo que a seleção seja feita primeiramente.

![Editar sem Selecionar Usuário](../Entrega%203%20-%20Penúltima%20Entrega/Prints%20Orquidário/TelaGestaoUsuario12.png)

#### Cenário 5: Remoção Definitiva de Usuário
* **Ação de Seleção:** Assinale a caixa de marcação correspondente ao colaborador que terá seu acesso revogado e seu registro excluído.
* **Comando de Exclusão:** Pressione o botão cinza **"Excluir"** no rodapé da página. O sistema pedirá uma confirmação de segurança através de um pop-up. 
    * Optar por **"Não"** ou clicar no **'X'** da janela abortará o processo. 
    * Confirmar a ação clicando em **"Sim"** apagará permanentemente o usuário do banco de dados, seguido por um pop-up indicando o êxito da exclusão.

![Pop-up de confirmação de exclusão](../Entrega%203%20-%20Penúltima%20Entrega/Prints%20Orquidário/TelaGestaoUsuario13.png)
![Pop-up de exclusão realizada](../Entrega%203%20-%20Penúltima%20Entrega/Prints%20Orquidário/TelaGestaoUsuario14.png)
