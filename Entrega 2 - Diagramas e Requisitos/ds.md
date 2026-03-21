**RF01 – Login**

```mermaid
sequenceDiagram
    actor Usuario
    participant Frontend
    participant Backend
    participant BancoDeDados

    Usuario->>Frontend: Informar email e senha
    Frontend->>Backend: Enviar credenciais
    Backend->>BancoDeDados: Buscar usuário
    BancoDeDados-->>Backend: Retornar dados
    Backend->>Backend: Validar senha
    Backend-->>Frontend: Sucesso ou erro
```

---

**RF02 – Cadastro de Usuário**

```mermaid
sequenceDiagram
    actor Administrador
    participant Frontend
    participant Backend
    participant BancoDeDados

    Administrador->>Frontend: Inserir dados
    Frontend->>Backend: Enviar dados
    Backend->>BancoDeDados: Verificar email
    Backend->>BancoDeDados: Inserir usuário
```

---

**RF03 – Controle de Nível de Acesso**

```mermaid
sequenceDiagram
    actor Administrador
    participant Frontend
    participant Backend
    participant BancoDeDados

    Administrador->>Frontend: Definir nível
    Frontend->>Backend: Atualizar role
    Backend->>BancoDeDados: Update nível
```

---

**RF04 – Recuperação de Senha**

```mermaid
sequenceDiagram
    actor Usuario
    participant Frontend
    participant Backend
    participant BancoDeDados
    participant ServidorEmail

    Usuario->>Frontend: Informar email
    Frontend->>Backend: Solicitar recuperação
    Backend->>BancoDeDados: Verificar email
    Backend->>BancoDeDados: Salvar token
    Backend->>ServidorEmail: Enviar link
```

---

**RF05 – Logout do Sistema**

```mermaid
sequenceDiagram
    actor Usuario
    participant Frontend
    participant Backend

    Usuario->>Frontend: Clicar em sair
    Frontend->>Backend: Invalidar sessão
```

---

**RF06 – Dashboard do Sistema**

```mermaid
sequenceDiagram
    actor Usuario
    participant Frontend
    participant Backend

    Usuario->>Frontend: Acessar sistema
    Frontend->>Backend: Solicitar dashboard
    Backend-->>Frontend: Retornar menus conforme permissão
```

---

**RF07 – Cadastro de Clientes**

```mermaid
sequenceDiagram
    actor Usuario
    participant Frontend
    participant Backend
    participant BancoDeDados

    Usuario->>Frontend: Inserir dados cliente
    Frontend->>Backend: Enviar dados
    Backend->>BancoDeDados: Inserir cliente
```

---

**RF08 – Edição de Clientes**

```mermaid
sequenceDiagram
    actor Usuario
    participant Frontend
    participant Backend
    participant BancoDeDados

    Usuario->>Frontend: Editar cliente
    Frontend->>Backend: Atualizar dados
    Backend->>BancoDeDados: Update cliente
```

---

**RF09 – Exclusão de Clientes**

```mermaid
sequenceDiagram
    actor Usuario
    participant Frontend
    participant Backend
    participant BancoDeDados

    Usuario->>Frontend: Excluir cliente
    Frontend->>Backend: Solicitar exclusão
    Backend->>BancoDeDados: Delete/Inativar cliente
```

---

**RF10 – Listagem de Clientes**

```mermaid
sequenceDiagram
    actor Usuario
    participant Frontend
    participant Backend
    participant BancoDeDados

    Usuario->>Frontend: Abrir listagem
    Frontend->>Backend: Solicitar dados
    Backend->>BancoDeDados: Select clientes
```

---

**RF11 – Cadastro de Sementes ou Cápsulas**

```mermaid
sequenceDiagram
    actor Usuario
    participant Frontend
    participant Backend
    participant BancoDeDados
    participant ServidorArquivos

    Usuario->>Frontend: Inserir dados + foto
    Frontend->>Backend: Enviar
    Backend->>ServidorArquivos: Salvar imagem
    Backend->>BancoDeDados: Inserir registro
```

---

**RF12 – Edição de Sementes ou Cápsulas**

```mermaid
sequenceDiagram
    actor Usuario
    participant Frontend
    participant Backend
    participant BancoDeDados

    Usuario->>Frontend: Editar registro
    Frontend->>Backend: Atualizar
    Backend->>BancoDeDados: Update item
```

---

**RF13 – Exclusão de Sementes ou Cápsulas**

```mermaid
sequenceDiagram
    actor Usuario
    participant Frontend
    participant Backend
    participant BancoDeDados
    participant ServidorArquivos

    Usuario->>Frontend: Excluir item
    Frontend->>Backend: Solicitar exclusão
    Backend->>ServidorArquivos: Remover imagens
    Backend->>BancoDeDados: Delete registro
```

---

**RF14 – Cadastro de Cultivo**

```mermaid
sequenceDiagram
    actor Usuario
    participant Frontend
    participant Backend
    participant BancoDeDados

    Usuario->>Frontend: Inserir cultivo
    Frontend->>Backend: Enviar
    Backend->>BancoDeDados: Insert cultivo
```

---

**RF15 – Registro de Retorno do Laboratório**

```mermaid
sequenceDiagram
    actor Usuario
    participant Frontend
    participant Backend
    participant BancoDeDados

    Usuario->>Frontend: Informar retorno
    Frontend->>Backend: Atualizar cultivo
    Backend->>BancoDeDados: Update estoque
```

---

**RF16 – Registro de Perdas**

```mermaid
sequenceDiagram
    actor Usuario
    participant Frontend
    participant Backend
    participant BancoDeDados

    Usuario->>Frontend: Informar perdas
    Frontend->>Backend: Enviar
    Backend->>BancoDeDados: Subtrair estoque
```

---

**RF17 – Controle de Estoque do Cultivo**

```mermaid
sequenceDiagram
    participant Backend
    participant BancoDeDados

    Backend->>BancoDeDados: Calcular entradas - perdas - vendas
```

---

**RF18 – Listagem de Cultivos**

```mermaid
sequenceDiagram
    actor Usuario
    participant Backend
    participant BancoDeDados

    Usuario->>Backend: Solicitar cultivos
    Backend->>BancoDeDados: Select cultivos
```

---

**RF19 – Pesquisa de Cultivos**

```mermaid
sequenceDiagram
    actor Usuario
    participant Backend
    participant BancoDeDados

    Usuario->>Backend: Aplicar filtros
    Backend->>BancoDeDados: Select com WHERE
```

---

**RF20 – Visualização de Detalhes**

```mermaid
sequenceDiagram
    actor Usuario
    participant Backend
    participant BancoDeDados

    Usuario->>Backend: Solicitar detalhes por ID
    Backend->>BancoDeDados: Select completo
```

---

**RF21 – Edição de Cultivo**

```mermaid
sequenceDiagram
    actor Usuario
    participant Backend
    participant BancoDeDados

    Usuario->>Backend: Atualizar cultivo
    Backend->>BancoDeDados: Update cultivo
```

---

**RF22 – Exclusão de Cultivo**

```mermaid
sequenceDiagram
    actor Administrador
    participant Backend
    participant BancoDeDados

    Administrador->>Backend: Excluir cultivo
    Backend->>BancoDeDados: Delete cascade
```

---

**RF23 – Relatório de Envio ao Laboratório**

```mermaid
sequenceDiagram
    actor Usuario
    participant Backend
    participant BancoDeDados

    Usuario->>Backend: Informar período
    Backend->>BancoDeDados: Select envios BETWEEN datas
```

---

**RF24 – Relatório de Estoque**

```mermaid
sequenceDiagram
    actor Usuario
    participant Backend
    participant BancoDeDados

    Usuario->>Backend: Solicitar estoque
    Backend->>BancoDeDados: SUM quantidades
```

---

**RF25 – Relatório de Clientes**

```mermaid
sequenceDiagram
    actor Usuario
    participant Backend
    participant BancoDeDados

    Usuario->>Backend: Solicitar clientes
    Backend->>BancoDeDados: Select clientes
```

---

**RF26 – Registro de Cruzamento entre Plantas**

```mermaid
sequenceDiagram
    actor Usuario
    participant Backend

    Usuario->>Backend: Iniciar cruzamento
```

---

**RF27 – Seleção da Planta Matriz**

```mermaid
sequenceDiagram
    actor Usuario
    participant Backend

    Usuario->>Backend: Selecionar matriz
```

---

**RF28 – Seleção da Planta Doadora**

```mermaid
sequenceDiagram
    actor Usuario
    participant Backend

    Usuario->>Backend: Selecionar doadora
```

---

**RF29 – Registro de Informações da Planta**

```mermaid
sequenceDiagram
    actor Usuario
    participant Backend
    participant BancoDeDados

    Usuario->>Backend: Inserir dados planta
    Backend->>BancoDeDados: Salvar informações
```

---

**RF30 – Registro de Observações Fenotípicas**

```mermaid
sequenceDiagram
    actor Usuario
    participant Backend
    participant BancoDeDados

    Usuario->>Backend: Inserir características
    Backend->>BancoDeDados: Salvar fenótipo
```

---

**RF31 – Identificação do Híbrido**

```mermaid
sequenceDiagram
    participant Backend

    Backend->>Backend: Gerar "Espécie A x Espécie B"
```

---

**RF32 – Registro do Cruzamento**

```mermaid
sequenceDiagram
    actor Usuario
    participant Backend
    participant BancoDeDados

    Usuario->>Backend: Salvar cruzamento
    Backend->>BancoDeDados: Insert cruzamento
```

---

**RF33 – Status do Cruzamento**

```mermaid
sequenceDiagram
    actor Usuario
    participant Backend
    participant BancoDeDados

    Usuario->>Backend: Alterar status
    Backend->>BancoDeDados: Update status
```

---

**RF34 – Tela de Relatórios**

```mermaid
sequenceDiagram
    actor Usuario
    participant Backend

    Usuario->>Backend: Acessar módulo relatórios
```

---

**RF35 – Filtro por Período**

```mermaid
sequenceDiagram
    actor Usuario
    participant Backend
    participant BancoDeDados

    Usuario->>Backend: Informar datas
    Backend->>BancoDeDados: Select BETWEEN
```

---

**RF36 – Relatório de Envios ao Laboratório**

```mermaid
sequenceDiagram
    actor Usuario
    participant Backend
    participant BancoDeDados

    Usuario->>Backend: Solicitar relatório envios
    Backend->>BancoDeDados: Select cultivos enviados
```

---

**RF37 – Relatório de Estoque**

```mermaid
sequenceDiagram
    actor Usuario
    participant Backend
    participant BancoDeDados

    Usuario->>Backend: Solicitar inventário
    Backend->>BancoDeDados: Agregar quantidades
```

---

**RF38 – Relatório de Cultivos**

```mermaid
sequenceDiagram
    actor Usuario
    participant Backend
    participant BancoDeDados

    Usuario->>Backend: Solicitar cultivos
    Backend->>BancoDeDados: Select produção
```

---

**RF39 – Relatório de Clientes**

```mermaid
sequenceDiagram
    actor Usuario
    participant Backend
    participant BancoDeDados

    Usuario->>Backend: Solicitar diretório
    Backend->>BancoDeDados: Select clientes
```

---

**RF40 – Filtros Avançados**

```mermaid
sequenceDiagram
    actor Usuario
    participant Backend
    participant BancoDeDados

    Usuario->>Backend: Aplicar múltiplos filtros
    Backend->>BancoDeDados: Montar SQL dinâmica
```
