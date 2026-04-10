```mermaid
flowchart LR
    %% Estilos para simular UML
    classDef actor fill:#e1f5fe,stroke:#0288d1,stroke-width:2px,color:#000
    classDef usecase fill:#fff9c4,stroke:#fbc02d,stroke-width:2px,color:#555

    %% Atores
    F["👤 Operador (Funcionário)"]:::actor
    A["👤 Administrador"]:::actor

    %% Herança (Administrador herda acessos do Operador)
    A -. "Herda de" .-> F

    %% Módulos e Casos de Uso
    subgraph Seguranca ["1. Segurança & 2. Navegação"]
        direction TB
        UC1(["Autenticar e Sair (RF01, RF05)"]):::usecase
        UC2(["Recuperar Senha (RF04)"]):::usecase
        UC_Dash(["Acessar Dashboard (RF06)"]):::usecase
    end

    subgraph Administracao ["Administração"]
        direction TB
        UC20(["Gerenciar Usuários e Acessos (RF02, RF03)"]):::usecase
        UC_ExcCli(["Excluir Clientes (RF09)"]):::usecase
        UC_ExcCul(["Excluir Cultivos (RF22)"]):::usecase
        UC_ExcSem(["Excluir Sementes/Plantas (RF13)"]):::usecase
        UC_ExcCru(["Excluir Cruzamentos (RF36)"]):::usecase
    end

    subgraph Clientes ["3. Clientes"]
        direction TB
        UC3(["Cadastrar Cliente (RF07)"]):::usecase
        UC4(["Editar e Listar Clientes (RF08, RF10)"]):::usecase
    end

    subgraph Sementes ["4. Sementes / Plantas"]
        direction TB
        UC7(["Cadastrar Semente/Planta (RF11)"]):::usecase
        UC8(["Editar Sementes/Plantas (RF12)"]):::usecase
    end

    subgraph Cultivo ["5. Cultivo"]
        direction TB
        UC11(["Registrar Cultivo (RF14)"]):::usecase
        UC12(["Registrar Retorno Lab (RF15)"]):::usecase
        UC13(["Registrar Perdas (RF16)"]):::usecase
        UC14(["Controle de Estoque e Listagem (RF17, RF18)"]):::usecase
        UC15(["Pesquisar e Visualizar Detalhes (RF19, RF20)"]):::usecase
        UC16(["Editar Cultivo (RF21)"]):::usecase
    end

    subgraph Relatorios ["6. Relatórios"]
        direction TB
        UC19(["Gerar Relatórios Gerenciais (RF23, RF24, RF25, RF26, RF27, RF28)"]):::usecase
    end

    subgraph Cruzamentos ["7. Cruzamentos Genéticos"]
        direction TB
        UC18(["Registrar Cruzamento e Híbrido (RF29, RF34, RF35)"]):::usecase
        UC21(["Selecionar Matriz e Doadora (RF30, RF31)"]):::usecase
        UC22(["Registrar Info Fenotípicas (RF32)"]):::usecase
    end

    %% Ligações do Funcionário (Operador)
    F --> UC1
    F --> UC2
    F --> UC_Dash
    F --> UC3
    F --> UC4
    F --> UC7
    F --> UC8
    F --> UC11
    F --> UC12
    F --> UC13
    F --> UC14
    F --> UC15
    F --> UC16
    F --> UC18
    F --> UC19
    F --> UC21
    F --> UC22

    %% Ligações do Administrador (Ações exclusivas)
    A --> UC20
    A --> UC_ExcCli
    A --> UC_ExcCul
    A --> UC_ExcSem
    A --> UC_ExcCru
