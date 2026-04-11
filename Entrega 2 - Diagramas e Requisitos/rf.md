# 1. Autenticação de Usuários

## RF01 – Autenticação de usuário
- **Descrição:** O sistema deve permitir que usuários cadastrados acessem o sistema utilizando e-mail e senha.
- **Entradas:** E-mail e senha.
- **Origem:** Usuário.
- **Saída:** Liberação de acesso ou mensagem de erro.
- **Destino:** Dashboard inicial.
- **Ação:** Validar credenciais.
- **Pré-condição:** Usuário cadastrado e ativo.
- **Pós-condição:** Sessão iniciada.
- **Efeitos colaterais:** Armazenamento de sessão ativa.

---

## RF02 – Cadastro de usuários
- **Descrição:** O sistema deve permitir o cadastro de novos usuários com nome, e-mail, senha, nível de acesso e CPF.
- **Entradas:** Nome, e-mail, senha, nível de acesso e CPF.
- **Origem:** Administrador.
- **Saída:** Confirmação de cadastro.
- **Destino:** Banco de dados.
- **Ação:** Registrar novo usuário.
- **Pré-condição:** E-mail e CPF não podem estar duplicados.
- **Pós-condição:** Usuário apto a acessar o sistema.
- **Efeitos colaterais:** Nenhum.

---

## RF03 – Controle de níveis de acesso
- **Descrição:** O sistema deve restringir funcionalidades com base no nível de acesso (Administrador e Operador).
- **Entradas:** Definição do nível no cadastro.
- **Origem:** Administrador.
- **Saída:** Permissões aplicadas na interface.
- **Destino:** Sistema.
- **Ação:** Aplicar regras de permissão.
- **Pré-condição:** Usuário existente.
- **Pós-condição:** Acesso controlado conforme perfil.
- **Efeitos colaterais:** Nenhum.

---

## RF04 – Recuperação de senha
- **Descrição:** O sistema deve permitir a redefinição de senha via e-mail.
- **Entradas:** E-mail.
- **Origem:** Usuário.
- **Saída:** Envio de link de redefinição.
- **Destino:** E-mail do usuário.
- **Ação:** Gerar token temporário.
- **Pré-condição:** E-mail cadastrado.
- **Pós-condição:** Senha redefinida após validação.
- **Efeitos colaterais:** Invalidação da senha anterior.

---

## RF05 – Logout do sistema
- **Descrição:** O sistema deve permitir o encerramento da sessão do usuário.
- **Entradas:** Ação de logout.
- **Origem:** Usuário.
- **Saída:** Redirecionamento para login.
- **Destino:** Sistema.
- **Ação:** Encerrar sessão.
- **Pré-condição:** Usuário autenticado.
- **Pós-condição:** Sessão encerrada.
- **Efeitos colaterais:** Nenhum.

---

# 2. Navegação do Sistema

## RF06 – Dashboard
- **Descrição:** O sistema deve apresentar uma tela inicial com acesso aos módulos: Plantas, Clientes, Cultivo, Cruzamentos e Relatórios.
- **Entradas:** Acesso após login.
- **Origem:** Sistema.
- **Saída:** Interface com menus disponíveis.
- **Destino:** Usuário.
- **Ação:** Carregar interface conforme permissões.
- **Pré-condição:** Usuário autenticado.
- **Pós-condição:** Navegação disponível.
- **Efeitos colaterais:** Nenhum.

---

# 3. Gerenciamento de Clientes

## RF07 – Gerenciamento de clientes
- **Descrição:** O sistema deve permitir cadastrar, editar, visualizar, listar e inativar clientes.
- **Entradas:** Nome/Razão Social, CPF/CNPJ, telefone, e-mail, cidade, estado e status.
- **Origem:** Operador ou Administrador.
- **Saída:** Confirmação das operações realizadas.
- **Destino:** Banco de dados e interface.
- **Ação:** Gerenciar dados de clientes.
- **Pré-condição:** CPF/CNPJ não pode estar duplicado.
- **Pós-condição:** Clientes disponíveis para uso no sistema.
- **Efeitos colaterais:** Clientes inativados não aparecem como ativos nas listagens.

---

# 4. Gerenciamento de Plantas

## RF08 – Gerenciamento de plantas
- **Descrição:** O sistema deve permitir cadastrar, editar, visualizar, listar e excluir plantas.
- **Entradas:** Código único, espécie, descrição, coleção e imagens.
- **Origem:** Operador ou Administrador.
- **Saída:** Confirmação das operações.
- **Destino:** Banco de dados e armazenamento de arquivos.
- **Ação:** Gerenciar cadastro de plantas.
- **Pré-condição:** Código deve ser único.
- **Pós-condição:** Plantas disponíveis para cultivo e cruzamentos.
- **Efeitos colaterais:** Exclusão de plantas é permitida apenas para Administrador e remove imagens associadas.

---

# 5. Controle de Cultivo

## RF09 – Registro de cultivo
- **Descrição:** O sistema deve permitir registrar um cultivo com código, planta associada, quantidade e data de envio ao laboratório.
- **Entradas:** Dados do cultivo.
- **Origem:** Operador ou Administrador.
- **Saída:** Confirmação de registro.
- **Destino:** Banco de dados.
- **Ação:** Criar novo cultivo.
- **Pré-condição:** Planta cadastrada.
- **Pós-condição:** Cultivo registrado com status inicial "Enviado".
- **Efeitos colaterais:** Nenhum.

---

## RF10 – Movimentações de cultivo
- **Descrição:** O sistema deve registrar movimentações de entrada (retorno do laboratório) e saída (perdas).
- **Entradas:** Quantidade, tipo de movimentação e data.
- **Origem:** Operador ou Administrador.
- **Saída:** Atualização do cultivo.
- **Destino:** Banco de dados.
- **Ação:** Registrar movimentação.
- **Pré-condição:** Cultivo existente.
- **Pós-condição:** Estoque atualizado.
- **Efeitos colaterais:** Alteração de status do cultivo quando aplicável.

---

## RF11 – Controle de estoque
- **Descrição:** O sistema deve calcular automaticamente o estoque geral e disponível.
- **Entradas:** Movimentações de entrada e saída.
- **Origem:** Sistema.
- **Saída:** Valores atualizados de estoque.
- **Destino:** Interface.
- **Ação:** Calcular saldo (Entradas - Saídas).
- **Pré-condição:** Existência de movimentações registradas.
- **Pós-condição:** Estoque consistente.
- **Efeitos colaterais:** Impacto em relatórios.

---

## RF12 – Consulta de cultivos
- **Descrição:** O sistema deve permitir listar, visualizar detalhes e pesquisar cultivos por código ou espécie.
- **Entradas:** Filtros de busca.
- **Origem:** Operador ou Administrador.
- **Saída:** Lista ou detalhe do cultivo.
- **Destino:** Interface.
- **Ação:** Consultar dados.
- **Pré-condição:** Acesso ao módulo.
- **Pós-condição:** Dados exibidos.
- **Efeitos colaterais:** Nenhum.

---

## RF13 – Manutenção de cultivo
- **Descrição:** O sistema deve permitir editar ou inativar cultivos.
- **Entradas:** Dados atualizados ou ação de inativação.
- **Origem:** Operador ou Administrador.
- **Saída:** Confirmação da operação.
- **Destino:** Banco de dados.
- **Ação:** Atualizar ou inativar cultivo.
- **Pré-condição:** Cultivo não finalizado.
- **Pós-condição:** Dados atualizados ou cultivo inativo.
- **Efeitos colaterais:** Recalculo de estoque, se aplicável.

---

# 6. Relatórios

## RF14 – Geração de relatórios
- **Descrição:** O sistema deve permitir gerar relatórios com filtros por período, espécie, cliente ou status.
- **Entradas:** Parâmetros de filtro.
- **Origem:** Operador ou Administrador.
- **Saída:** Dados exibidos ou exportados.
- **Destino:** Interface ou arquivo.
- **Ação:** Gerar relatórios.
- **Pré-condição:** Permissão de acesso.
- **Pós-condição:** Relatório disponível.
- **Efeitos colaterais:** Nenhum.

---

## RF15 – Tipos de relatórios
- **Descrição:** O sistema deve disponibilizar relatórios de cultivos, estoque, envios ao laboratório e clientes.
- **Entradas:** Seleção do tipo.
- **Origem:** Operador ou Administrador.
- **Saída:** Relatório correspondente.
- **Destino:** Interface.
- **Ação:** Selecionar fonte de dados.
- **Pré-condição:** Nenhuma.
- **Pós-condição:** Relatório exibido.
- **Efeitos colaterais:** Nenhum.

---

# 7. Cruzamentos Genéticos

## RF16 – Registro de cruzamentos
- **Descrição:** O sistema deve permitir registrar cruzamentos entre plantas, definindo planta matriz e doadora, além de informações complementares.
- **Entradas:** Seleção das plantas e dados adicionais.
- **Origem:** Operador ou Administrador.
- **Saída:** Confirmação do registro.
- **Destino:** Banco de dados.
- **Ação:** Criar cruzamento.
- **Pré-condição:** Plantas cadastradas.
- **Pós-condição:** Cruzamento registrado.
- **Efeitos colaterais:** Geração de identificador único.

---

## RF17 – Identificação automática de híbrido
- **Descrição:** O sistema deve gerar automaticamente o nome do híbrido com base nas plantas selecionadas.
- **Entradas:** Espécies das plantas.
- **Origem:** Sistema.
- **Saída:** Nome do híbrido (A x B).
- **Destino:** Banco de dados e interface.
- **Ação:** Concatenar nomes.
- **Pré-condição:** Plantas definidas.
- **Pós-condição:** Nome padronizado.
- **Efeitos colaterais:** Redução de erros de nomenclatura.

---

## RF18 – Gerenciamento de cruzamentos
- **Descrição:** O sistema deve permitir visualizar e excluir registros de cruzamentos.
- **Entradas:** Ação do usuário.
- **Origem:** Operador ou Administrador.
- **Saída:** Lista atualizada.
- **Destino:** Banco de dados.
- **Ação:** Consultar ou remover registro.
- **Pré-condição:** Cruzamento existente.
- **Pós-condição:** Dados atualizados.
- **Efeitos colaterais:** Exclusão de cruzamentos é permitida apenas para Administrador e pode afetar rastreabilidade histórica.
```
