## **RF01 – Autenticação de usuário**

```mermaid
sequenceDiagram
    actor Usuario
    participant Frontend
    participant Backend
    participant BancoDeDados

    Usuario->>Frontend: Informar email e senha
    Frontend->>Backend: Enviar credenciais
    Backend->>BancoDeDados: Buscar usuário por email
    BancoDeDados-->>Backend: Retorna usuário
    Backend->>Backend: Validar senha
    Backend-->>Frontend: Token de acesso ou erro
```

---

## **RF02 – Cadastro de usuários**

```mermaid
sequenceDiagram
    actor Administrador
    participant Frontend
    participant Backend
    participant BancoDeDados

    Administrador->>Frontend: Inserir dados do usuário
    Frontend->>Backend: Enviar cadastro
    Backend->>BancoDeDados: Verificar duplicidade (email/CPF)
    Backend->>BancoDeDados: Inserir usuário
```

---

## **RF03 – Controle de níveis de acesso**

```mermaid
sequenceDiagram
    actor Administrador
    participant Frontend
    participant Backend
    participant BancoDeDados

    Administrador->>Frontend: Definir nível de acesso
    Frontend->>Backend: Atualizar perfil
    Backend->>BancoDeDados: Atualizar role do usuário
```

---

## **RF04 – Recuperação de senha**

```mermaid
sequenceDiagram
    actor Usuario
    participant Frontend
    participant Backend
    participant BancoDeDados
    participant EmailService

    Usuario->>Frontend: Solicitar recuperação
    Frontend->>Backend: Enviar email
    Backend->>BancoDeDados: Validar email
    Backend->>BancoDeDados: Gerar token
    Backend->>EmailService: Enviar link de redefinição
```

---

## **RF05 – Logout do sistema**

```mermaid
sequenceDiagram
    actor Usuario
    participant Frontend
    participant Backend

    Usuario->>Frontend: Solicitar logout
    Frontend->>Backend: Encerrar sessão
    Backend-->>Frontend: Confirmar logout
```

---

## **RF06 – Dashboard**

```mermaid
sequenceDiagram
    actor Usuario
    participant Frontend
    participant Backend

    Usuario->>Frontend: Acessar sistema
    Frontend->>Backend: Solicitar dashboard
    Backend-->>Frontend: Retorna módulos conforme permissão
```

---

## **RF07 – Gerenciamento de clientes**

```mermaid
sequenceDiagram
    actor Usuario
    participant Frontend
    participant Backend
    participant BancoDeDados

    Usuario->>Frontend: Cadastrar/editar cliente
    Frontend->>Backend: Enviar dados
    Backend->>BancoDeDados: Inserir ou atualizar cliente
```

---

## **RF08 – Gerenciamento de plantas**

```mermaid
sequenceDiagram
    actor Usuario
    participant Frontend
    participant Backend
    participant Storage
    participant BancoDeDados

    Usuario->>Frontend: Enviar dados da planta
    Frontend->>Backend: Criar/editar planta
    Backend->>Storage: Salvar imagens
    Backend->>BancoDeDados: Persistir dados da planta
```

---

## **RF09 – Registro de cultivo**

```mermaid
sequenceDiagram
    actor Usuario
    participant Frontend
    participant Backend
    participant BancoDeDados

    Usuario->>Frontend: Registrar cultivo
    Frontend->>Backend: Enviar dados do cultivo
    Backend->>BancoDeDados: Inserir cultivo (status: Enviado)
```

---

## **RF10 – Movimentações de cultivo**

```mermaid
sequenceDiagram
    actor Usuario
    participant Frontend
    participant Backend
    participant BancoDeDados

    Usuario->>Frontend: Registrar movimentação
    Frontend->>Backend: Enviar tipo e quantidade
    Backend->>BancoDeDados: Atualizar estoque do cultivo
```

---

## **RF11 – Controle de estoque**

```mermaid
sequenceDiagram
    participant Backend
    participant BancoDeDados

    Backend->>BancoDeDados: Consultar entradas e saídas
    BancoDeDados-->>Backend: Retorna dados
    Backend->>Backend: Calcular estoque disponível
```

---

## **RF12 – Consulta de cultivos**

```mermaid
sequenceDiagram
    actor Usuario
    participant Frontend
    participant Backend
    participant BancoDeDados

    Usuario->>Frontend: Pesquisar cultivos
    Frontend->>Backend: Enviar filtros
    Backend->>BancoDeDados: Consultar cultivos
    BancoDeDados-->>Backend: Retorna resultados
    Backend-->>Frontend: Lista de cultivos
```

---

## **RF13 – Manutenção de cultivo**

```mermaid
sequenceDiagram
    actor Usuario
    participant Frontend
    participant Backend
    participant BancoDeDados

    Usuario->>Frontend: Editar/Inativar cultivo
    Frontend->>Backend: Enviar alteração
    Backend->>BancoDeDados: Atualizar ou inativar cultivo
```

---

## **RF14 – Geração de relatórios**

```mermaid
sequenceDiagram
    actor Usuario
    participant Frontend
    participant Backend
    participant BancoDeDados

    Usuario->>Frontend: Solicitar relatório
    Frontend->>Backend: Enviar filtros
    Backend->>BancoDeDados: Consultar dados
    BancoDeDados-->>Backend: Retorna dados
    Backend-->>Frontend: Relatório gerado
```

---

## **RF15 – Tipos de relatórios**

```mermaid
sequenceDiagram
    actor Usuario
    participant Frontend
    participant Backend

    Usuario->>Frontend: Selecionar tipo de relatório
    Frontend->>Backend: Solicitar estrutura
    Backend-->>Frontend: Retornar modelo de relatório
```

---

## **RF16 – Registro de cruzamentos**

```mermaid
sequenceDiagram
    actor Usuario
    participant Frontend
    participant Backend
    participant BancoDeDados

    Usuario->>Frontend: Selecionar plantas (cruzamento)
    Frontend->>Backend: Enviar dados do cruzamento
    Backend->>Backend: Gerar híbrido automaticamente
    Backend->>BancoDeDados: Salvar cruzamento
```

---

## **RF17 – Identificação automática de híbrido**

```mermaid
sequenceDiagram
    participant Backend

    Backend->>Backend: Ler espécie A e espécie B
    Backend->>Backend: Gerar nome "A x B"
```

---

## **RF18 – Gerenciamento de cruzamentos**

```mermaid
sequenceDiagram
    actor Usuario
    participant Frontend
    participant Backend
    participant BancoDeDados

    Usuario->>Frontend: Visualizar ou excluir cruzamento
    Frontend->>Backend: Solicitar ação
    Backend->>BancoDeDados: Consultar ou remover registro
```

