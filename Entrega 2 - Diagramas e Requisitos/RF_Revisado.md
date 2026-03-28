# 1. Autenticação de Usuários

**RF01 – Autenticação de usuário**
-
* **Descrição:** O sistema deve permitir que usuários cadastrados acessem o sistema utilizando e-mail e senha.
* **Entradas:** E-mail e senha.
* **Origem:** Usuário.
* **Saída:** Liberação de acesso ou mensagem de erro.
* **Destino:** Sistema (Dashboard inicial).
* **Ação:** Validar credenciais no banco de dados.
* **Pré-condição:** O usuário deve estar previamente cadastrado e ativo.
* **Pós-condição:** Sessão do usuário é iniciada.
* **Efeitos colaterais:** Inicia seção do usuário com os dados necessários para uso do sistema durante a execução.

**RF02 – Cadastro de usuários**
-
* **Descrição:** O sistema deve permitir o cadastro de novos usuários informando nome, e-mail, senha, nível de acesso e CPF.
* **Entradas:** Nome, e-mail, senha, nível de acesso e CPF.
* **Origem:** Administrador.
* **Saída:** Mensagem de sucesso na criação.
* **Destino:** Banco de dados.
* **Ação:** Inserir novo registro de usuário.
* **Pré-condição:** Os dados informados não podem estar cadastrados.
* **Pós-condição:** Novo usuário disponível para login.
* **Efeitos colaterais:** Nenhum.
  
**RF03 – Controle de níveis de acesso**
-
* **Descrição:** O sistema deve permitir a definição de níveis de acesso (Administrador e Operador) para os usuários.
* **Entradas:** Seleção do nível de acesso.
* **Origem:** Administrador.
* **Saída:** Permissões de menu e ações atualizadas.
* **Destino:** Banco de dados (tabela de usuários).
* **Ação:** Associar o papel (role) ao usuário.
* **Pré-condição:** O usuário base deve existir.
* **Pós-condição:** Funcionalidades da interface são restritas com base no nível.
* **Efeitos colaterais:** Nenhum.

**RF04 – Recuperação de senha**
-
* **Descrição:** O sistema deve permitir que o usuário solicite a redefinição de senha através do e-mail cadastrado.
* **Entradas:** E-mail cadastrado.
* **Origem:** Usuário (não logado).
* **Saída:** Envio de link de redefinição para o e-mail.
* **Destino:** Servidor de e-mail e Banco de dados (token).
* **Ação:** Gerar token temporário e enviar por e-mail.
* **Pré-condição:** O e-mail deve existir na base de dados.
* **Pós-condição:** Senha do usuário é alterada após uso do link.
* **Efeitos colaterais:** A senha antiga é invalidada.

**RF05 – Logout do sistema**
-
* **Descrição:** O sistema deve permitir que o usuário encerre sua sessão de uso.
* **Entradas:** Comando de clique em "Sair".
* **Origem:** Usuário logado.
* **Saída:** Redirecionamento para a tela de login.
* **Destino:** Sistema (Frontend/Backend).
* **Ação:** Invalidar o token ou sessão atual.
* **Pré-condição:** O usuário deve estar logado.
* **Pós-condição:** O sistema passa a exigir nova autenticação.
* **Efeitos colaterais:** Nenhum.

---

# 2. Tela Inicial / Navegação

**RF06 – Dashboard do sistema**
-
* **Descrição:** O sistema deve apresentar uma tela inicial contendo o menu de navegação para Sementes, Clientes, Cultivo e Relatórios.
* **Entradas:** Requisição de acesso após login.
* **Origem:** Sistema.
* **Saída:** Tela renderizada com menus ativos.
* **Destino:** Interface do usuário.
* **Ação:** Carregar interface baseada no nível de acesso.
* **Pré-condição:** Usuário autenticado.
* **Pós-condição:** O usuário pode navegar entre os módulos.
* **Efeitos colaterais:** Nenhum.

---

# 3. Cadastro de Clientes

**RF07 – Cadastro de clientes**
-
* **Descrição:** O sistema deve permitir o cadastro de clientes informando Nome/Razão Social, CPF/CNPJ, Telefone, E-mail, Cidade, Estado, Data de cadastro e Status.
* **Entradas:** Dados pessoais e de contato do cliente.
* **Origem:** Operador ou Administrador.
* **Saída:** Confirmação de cadastro.
* **Destino:** Banco de dados.
* **Ação:** Gravar as informações do novo cliente.
* **Pré-condição:** Os dados não deve estar previamente cadastrado.
* **Pós-condição:** Cliente disponível para consultas e relatórios.
* **Efeitos colaterais:** Nenhum.

**RF08 – Edição de clientes**
-
* **Descrição:** O sistema deve permitir a edição das informações de clientes cadastrados.
* **Entradas:** Novos dados nos campos de cadastro.
* **Origem:** Operador ou Administrador.
* **Saída:** Confirmação de atualização.
* **Destino:** Banco de dados.
* **Ação:** Executar rotina de UPDATE nos dados do cliente.
* **Pré-condição:** O cliente deve existir no sistema.
* **Pós-condição:** Os dados do cliente são atualizados na base.
* **Efeitos colaterais:** Nenhum.

**RF09 – Exclusão de clientes**
-
* **Descrição:** O sistema deve permitir a exclusão de clientes cadastrados.
* **Entradas:** Comando de exclusão e ID do cliente.
* **Origem:** Administrador.
* **Saída:** Mensagem de confirmação de exclusão.
* **Destino:** Banco de dados.
* **Ação:** Remover o registro (ou aplicar exclusão lógica/inativação).
* **Pré-condição:** O cliente deve existir e, opcionalmente, não possuir histórico financeiro pendente.
* **Pós-condição:** O cliente não aparecerá mais nas listagens ativas.
* **Efeitos colaterais:** Cascatas de exclusão em registros dependentes, se configurado.

**RF10 – Listagem de clientes**
-  
* **Descrição:** O sistema deve exibir uma lista com todos os clientes cadastrados.
* **Entradas:** Requisição da tela de clientes.
* **Origem:** Usuário.
* **Saída:** Tabela contendo os registros.
* **Destino:** Interface do usuário.
* **Ação:** Realizar consulta (SELECT) no banco de dados.
* **Pré-condição:** O usuário ter permissão para acessar o módulo.
* **Pós-condição:** Os dados são exibidos na tela.
* **Efeitos colaterais:** Nenhum.

---

# 4. Cadastro de Sementes / Plantas

**RF11 – Cadastro de Sementes ou Plantas**
-
* **Descrição:** O sistema deve permitir o cadastro informando Código, Espécie, Descrição, Coleção e Fotos.
* **Entradas:** Dados do item e upload de imagem.
* **Origem:** Operador ou Administrador.
* **Saída:** Confirmação de item salvo.
* **Destino:** Banco de dados e Servidor de arquivos (para fotos).
* **Ação:** Salvar metadados no banco e armazenar arquivos de imagem.
* **Pré-condição:** Código identificador deve ser único.
* **Pós-condição:** Semente/Cápsula fica disponível para vinculação a cultivos.
* **Efeitos colaterais:** Consumo de espaço de armazenamento (fotos).

**RF12 – Edição de Sementes ou Plantas**
-
* **Descrição:** O sistema deve permitir a edição dos dados cadastrados.
* **Entradas:** Dados atualizados ou novas fotos.
* **Origem:** Operador ou Administrador.
* **Saída:** Confirmação de edição.
* **Destino:** Banco de dados / Servidor de arquivos.
* **Ação:** Atualizar registro correspondente.
* **Pré-condição:** Item deve estar previamente cadastrado.
* **Pós-condição:** Registro modificado no sistema.
* **Efeitos colaterais:** Nenhum.

**RF13 – Exclusão de Sementes ou Plantas**
-
* **Descrição:** O sistema deve permitir a exclusão de registros.
* **Entradas:** ID do registro a ser excluído.
* **Origem:** Operador ou Administrador.
* **Saída:** Confirmação de exclusão.
* **Destino:** Banco de dados.
* **Ação:** Remover registro e as fotos vinculadas.
* **Pré-condição:** O item não deve estar em uso num processo ativo de cultivo.
* **Pós-condição:** Semente/Cápsula removida da base.
* **Efeitos colaterais:** Apagamento dos arquivos de imagem do servidor.

---

# 5. Controle de Cultivo / Cruzamento

**RF14 – Registro de Cultivo / Cruzamento**
-
* **Descrição:** O sistema deve permitir o registro com Código, Espécie, Quantidade de cápsulas e Data de envio ao laboratório.
* **Entradas:** Dados do lote de cultivo.
* **Origem:** Operador ou Administrador.
* **Saída:** Confirmação de registro de cultivo.
* **Destino:** Banco de dados.
* **Ação:** Inserir registro na tabela de cultivos.
* **Pré-condição:** A espécie deve estar cadastrada (caso busque de uma lista).
* **Pós-condição:** Lote de cultivo entra com status "Enviado ao laboratório".
* **Efeitos colaterais:** Nenhum.

**RF15 – Registro de retorno do laboratório**
-
* **Descrição:** O sistema deve permitir registrar o retorno de frascos para cada cultivo.
* **Entradas:** Quantidade de frascos recebidos e data.
* **Origem:** Usuário.
* **Saída:** Atualização do status do cultivo.
* **Destino:** Banco de dados.
* **Ação:** Atualizar o estoque geral do cultivo e registrar a movimentação.
* **Pré-condição:** O cultivo deve ter sido enviado ao laboratório previamente.
* **Pós-condição:** Frascos são somados ao estoque disponível.
* **Efeitos colaterais:** Mudança de status do lote de "Enviado" para "Em estoque".

**RF16 – Registro de perdas**
-
* **Descrição:** O sistema deve permitir registrar a quantidade de perdas ocorridas.
* **Entradas:** Quantidade perdida e motivo.
* **Origem:** Usuário.
* **Saída:** Confirmação do registro da perda.
* **Destino:** Banco de dados.
* **Ação:** Subtrair a quantidade do estoque geral e registrar log de perdas.
* **Pré-condição:** Deve haver saldo positivo no estoque para a baixa.
* **Pós-condição:** Estoque é recalculado.
* **Efeitos colaterais:** Impacto nos relatórios de rendimento.

**RF17 – Controle de estoque do cultivo**
-
* **Descrição:** O sistema deve manter controle informando Estoque geral e Estoque disponível para venda.
* **Entradas:** Movimentações de entrada e saídas/perdas.
* **Origem:** Sistema (calculado automaticamente).
* **Saída:** Exibição dos saldos atualizados.
* **Destino:** Interface do usuário (Dashboard e listagens).
* **Ação:** Calcular (Entradas - Perdas - Vendas).
* **Pré-condição:** Existência de lotes retornados do laboratório.
* **Pós-condição:** Os números refletem a realidade física do orquidário.
* **Efeitos colaterais:** Nenhum.

**RF18 – Listagem de cultivos**
-
* **Descrição:** O sistema deve apresentar uma listagem contendo os registros de cultivo com opção para ver os detalhes.
* **Entradas:** Requisição da tela.
* **Origem:** Usuário.
* **Saída:** Tabela com Código, Espécie, Envios, Retornos, Perdas e Estoques.
* **Destino:** Interface do usuário.
* **Ação:** Consultar e consolidar dados.
* **Pré-condição:** Acesso ao módulo.
* **Pós-condição:** Dados visualizados com sucesso.
* **Efeitos colaterais:** Nenhum.

**RF19 – Pesquisa de cultivos**
-
* **Descrição:** O sistema deve permitir pesquisar cultivos por Código, Espécie e Local.
* **Entradas:** Termo de busca e filtro selecionado.
* **Origem:** Usuário.
* **Saída:** Lista filtrada na tela.
* **Destino:** Sistema (Frontend/Backend).
* **Ação:** Aplicar filtros na consulta SQL.
* **Pré-condição:** Existência de registros na base.
* **Pós-condição:** Interface apresenta resultados relevantes à busca.
* **Efeitos colaterais:** Nenhum.

**RF20 – Visualização de detalhes**
-
* **Descrição:** O sistema deve permitir visualizar os detalhes completos de um cultivo cadastrado.
* **Entradas:** Clique sobre um registro específico.
* **Origem:** Usuário.
* **Saída:** Tela com informações detalhadas e histórico.
* **Destino:** Interface do usuário.
* **Ação:** Buscar todas as relações daquele ID de cultivo.
* **Pré-condição:** O cultivo deve existir.
* **Pós-condição:** Histórico completo em exibição.
* **Efeitos colaterais:** Nenhum.

**RF21 – Edição de cultivo**
-
* **Descrição:** O sistema deve permitir editar as informações de cultivos cadastrados.
* **Entradas:** Dados textuais, datas ou quantidades corrigidas.
* **Origem:** Usuário.
* **Saída:** Confirmação da alteração.
* **Destino:** Banco de dados.
* **Ação:** Atualizar o registro.
* **Pré-condição:** Registro não pode estar finalizado/fechado (dependendo da regra de negócio).
* **Pós-condição:** Informações atualizadas.
* **Efeitos colaterais:** Recálculo automático de estoque se as quantidades forem alteradas.

**RF22 – Exclusão de cultivo**
-
* **Descrição:** O sistema deve permitir excluir registros de cultivos.
* **Entradas:** Comando de exclusão e confirmação.
* **Origem:** Administrador.
* **Saída:** Remoção da tela.
* **Destino:** Banco de dados.
* **Ação:** Deletar cultivo e movimentações filhas (Cascade).
* **Pré-condição:** O usuário deve ter permissões altas de exclusão.
* **Pós-condição:** Cultivo removido permanentemente.
* **Efeitos colaterais:** O estoque global daquela espécie será impactado.

---

# 6. Relatórios

**RF23 – Relatório de envio ao laboratório**
-
* **Descrição:** O sistema deve permitir gerar relatórios de envios filtrados por período.
* **Entradas:** Data de Início e Data de Fim.
* **Origem:** Usuário.
* **Saída:** Documento gerado (PDF, Excel ou Tela) com a lista de envios.
* **Destino:** Sistema (Visualização/Download).
* **Ação:** Compilar dados que se enquadram no período.
* **Pré-condição:** Existência de dados no período selecionado.
* **Pós-condição:** O relatório é disponibilizado ao usuário.
* **Efeitos colaterais:** Nenhum.

**RF24 – Relatório de estoque**
-
* **Descrição:** O sistema deve permitir gerar relatórios contendo a quantidade atual de estoque.
* **Entradas:** Filtros opcionais de espécie (opcional).
* **Origem:** Usuário.
* **Saída:** Tabela contendo a consolidação atual de estoques.
* **Destino:** Sistema (Visualização/Download).
* **Ação:** Executar rotina de soma total de saldos de frascos e mudas.
* **Pré-condição:** Nenhuma.
* **Pós-condição:** Visão geral do volume financeiro/material em estoque gerada.
* **Efeitos colaterais:** Nenhum.

**RF25 – Relatório de clientes**
-
* **Descrição:** O sistema deve permitir gerar relatórios com a listagem de clientes cadastrados.
* **Entradas:** .
* **Origem:** Usuário.
* **Saída:** Listagem consolidada de dados de contato.
* **Destino:** Sistema (Visualização/Download).
* **Ação:** Coletar base de clientes.
* **Pré-condição:** Existência de clientes cadastrados.
* **Pós-condição:** Relatório gerado com sucesso.
* **Efeitos colaterais:** Nenhum.

---

# 7. Registro de Cruzamentos Genéticos

**RF26 – Registro de cruzamento entre plantas**
-
* **Descrição:** O sistema deve permitir registrar cruzamentos genéticos definindo planta matriz e doadora de pólen.
* **Entradas:** Comando para iniciar novo cruzamento.
* **Origem:** Usuário.
* **Saída:** Formulário de registro aberto.
* **Destino:** Interface.
* **Ação:** Preparar a tela para inserção de dados.
* **Pré-condição:** Plantas devem existir no banco.
* **Pós-condição:** Processo de cruzamento iniciado.
* **Efeitos colaterais:** Nenhum.

**RF27 – Seleção da planta matriz**
-
* **Descrição:** O sistema deve permitir selecionar uma planta como planta matriz (recebedora).
* **Entradas:** Busca/Seleção da planta no sistema.
* **Origem:** Usuário.
* **Saída:** Planta vinculada ao campo 'Matriz'.
* **Destino:** Formulário de Cruzamento.
* **Ação:** Associar a planta selecionada ao papel de Matriz.
* **Pré-condição:** A planta deve estar em estado reprodutivo.
* **Pós-condição:** Formulário preenchido com a origem matriz.
* **Efeitos colaterais:** Nenhum.

**RF28 – Seleção da planta doadora**
-
* **Descrição:** O sistema deve permitir selecionar uma planta como planta doadora (pólen).
* **Entradas:** Busca/Seleção da planta no sistema.
* **Origem:** Usuário.
* **Saída:** Planta vinculada ao campo 'Doadora'.
* **Destino:** Formulário de Cruzamento.
* **Ação:** Associar a planta ao papel de Doadora.
* **Pré-condição:** A planta matriz já deve ter sido escolhida (para evitar auto-cruzamento acidental).
* **Pós-condição:** Ambas as partes do cruzamento estão definidas.
* **Efeitos colaterais:** Nenhum.

**RF29 – Registro de informações da planta**
-
* **Descrição:** O sistema deve permitir registrar ID, Espécie, Data de floração e Observações fenotípicas de cada planta.
* **Entradas:** Dados contextuais do momento da floração.
* **Origem:** Usuário.
* **Saída:** Dados associados ao registro da planta.
* **Destino:** Banco de dados.
* **Ação:** Salvar metadados biológicos da planta matriz/doadora.
* **Pré-condição:** A planta deve estar cadastrada no sistema.
* **Pós-condição:** Histórico genético enriquecido.
* **Efeitos colaterais:** Nenhum.

**RF30 – Registro de observações fenotípicas**
-
* **Descrição:** O sistema deve permitir registrar características fenotípicas (Tamanho, coloração, perfume, etc.).
* **Entradas:** Textos descritivos e medidas das características.
* **Origem:** Usuário.
* **Saída:** Descritivo associado ao cruzamento.
* **Destino:** Banco de dados.
* **Ação:** Registrar tags/textos qualitativos.
* **Pré-condição:** Nenhuma.
* **Pós-condição:** Registro fenotípico finalizado.
* **Efeitos colaterais:** Facilita filtros futuros de linhagem.

**RF31 – Identificação do híbrido**
-
* **Descrição:** O sistema deve gerar automaticamente a identificação do híbrido (Planta Matriz x Planta Doadora).
* **Entradas:** Nomes científicos das plantas selecionadas (RF27 e RF28).
* **Origem:** Sistema.
* **Saída:** String concatenada "Espécie A x Espécie B".
* **Destino:** Campo de Nome do Híbrido no formulário e Banco de dados.
* **Ação:** Concatenar automaticamente as strings seguindo o padrão botânico.
* **Pré-condição:** Matriz e Doadora devem ter suas espécies preenchidas.
* **Pós-condição:** Nome padronizado é garantido no banco.
* **Efeitos colaterais:** Evita erros de digitação na nomenclatura.

**RF32 – Registro do cruzamento**
-
* **Descrição:** O sistema deve permitir registrar e armazenar todas as informações do cruzamento realizado.
* **Entradas:** Comando de submissão do formulário.
* **Origem:** Usuário.
* **Saída:** Confirmação de cruzamento salvo.
* **Destino:** Banco de dados.
* **Ação:** Validar dados e inserir na tabela de cruzamentos.
* **Pré-condição:** Todos os campos obrigatórios devem estar preenchidos.
* **Pós-condição:** Novo projeto genético cadastrado.
* **Efeitos colaterais:** Geração de um ID único para o cruzamento.

**RF33 – Status do cruzamento**
-
* **Descrição:** O sistema deve permitir definir o status como Rascunho, Confirmado ou Cancelado.
* **Entradas:** Seleção do status via dropdown ou botão.
* **Origem:** Usuário.
* **Saída:** Status atualizado na visualização.
* **Destino:** Banco de dados.
* **Ação:** Atualizar a coluna de status.
* **Pré-condição:** O cruzamento deve existir.
* **Pós-condição:** O fluxo de trabalho daquele cruzamento muda conforme o status.
* **Efeitos colaterais:** Cruzamentos cancelados não avançam para envio ao laboratório.

---

# 8. Relatórios

**RF34 – Tela de relatórios**
-
* **Descrição:** O sistema deve apresentar uma tela específica para geração e visualização de relatórios gerenciais.
* **Entradas:** Acesso ao módulo.
* **Origem:** Usuário.
* **Saída:** Painel de opções de relatórios.
* **Destino:** Interface.
* **Ação:** Carregar tela principal de BI/Reports.
* **Pré-condição:** Permissão de acesso a relatórios.
* **Pós-condição:** O usuário visualiza as categorias de relatórios disponíveis.
* **Efeitos colaterais:** Nenhum.

**RF35 – Filtro por período**
-
* **Descrição:** O sistema deve permitir que os relatórios sejam filtrados utilizando data inicial e data final.
* **Entradas:** Duas datas num componente de calendário.
* **Origem:** Usuário.
* **Saída:** Dados restritos ao escopo de tempo fornecido.
* **Destino:** Query do Banco de Dados.
* **Ação:** Adicionar cláusula temporal (BETWEEN) na consulta SQL.
* **Pré-condição:** As datas devem ser válidas (inicial <= final).
* **Pós-condição:** O relatório é refinado com precisão.
* **Efeitos colaterais:** Nenhum.

**RF36 – Relatório de envios ao laboratório**
-
* **Descrição:** O sistema deve permitir gerar relatórios contendo registros de envio de cápsulas ao laboratório.
* **Entradas:** Período ou laboratório (opcional).
* **Origem:** Usuário.
* **Saída:** Lista de lotes externos.
* **Destino:** Tela ou arquivo exportável.
* **Ação:** Consultar tabela de cultivos com status correspondente.
* **Pré-condição:** Nenhuma.
* **Pós-condição:** Relatório gerado.
* **Efeitos colaterais:** Nenhum.

**RF37 – Relatório de estoque**
-
* **Descrição:** O sistema deve permitir gerar relatórios contendo a quantidade atual de frascos e mudas disponíveis.
* **Entradas:** Filtro por espécie ou geral.
* **Origem:** Usuário.
* **Saída:** Tabela de inventário.
* **Destino:** Interface ou impressão.
* **Ação:** Agregar quantidades por produto.
* **Pré-condição:** Nenhuma.
* **Pós-condição:** Relatório gerado.
* **Efeitos colaterais:** Nenhum.

**RF38 – Relatório de cultivos**
-
* **Descrição:** O sistema deve permitir gerar relatórios contendo informações sobre os cultivos registrados.
* **Entradas:** Filtros de status de cultivo.
* **Origem:** Usuário.
* **Saída:** Dados analíticos sobre os processos de cultivo em andamento.
* **Destino:** Visualização.
* **Ação:** Compilar dados da área de produção.
* **Pré-condição:** Nenhuma.
* **Pós-condição:** Relatório gerado.
* **Efeitos colaterais:** Nenhum.

**RF39 – Relatório de clientes**
-
* **Descrição:** O sistema deve permitir gerar relatórios contendo os clientes cadastrados no sistema.
* **Entradas:** Nenhum / Estado / Cidade.
* **Origem:** Usuário.
* **Saída:** Diretório de clientes.
* **Destino:** Tela.
* **Ação:** Extrair base de contatos.
* **Pré-condição:** Nenhuma.
* **Pós-condição:** Relatório gerado.
* **Efeitos colaterais:** Nenhum.

**RF40 – Filtros avançados**
-
* **Descrição:** O sistema deve permitir aplicar filtros específicos nos relatórios, como Espécie, Código, Período e Status.
* **Entradas:** Múltiplas combinações de critérios.
* **Origem:** Usuário.
* **Saída:** Dataset altamente customizado.
* **Destino:** Lógica de negócio / Banco de dados.
* **Ação:** Montar consultas SQL dinâmicas com base nas opções selecionadas.
* **Pré-condição:** O usuário selecionou pelo menos um filtro avançado.
* **Pós-condição:** A visualização de dados reflete o cruzamento de múltiplos critérios.
* **Efeitos colaterais:** Aumento momentâneo no uso de processamento do banco de dados (se a busca for complexa).
