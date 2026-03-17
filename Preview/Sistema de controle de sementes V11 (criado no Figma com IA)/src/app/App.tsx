import logoOrquidario from "figma:asset/10fbb740dadea554b2b37a88b39aaf08e174535e.png";
import { useState } from "react";
import { Flower2, Users, Package, BarChart3 } from "lucide-react";
import { Button } from "./components/ui/button";
import { Card } from "./components/ui/card";
import { LoginScreen } from "./components/LoginScreen";
import { SeedsScreen } from "./components/SeedsScreen";
import { ClientsScreen } from "./components/ClientsScreen";

export default function App() {
  const [isLoggedIn, setIsLoggedIn] = useState(false);
  const [currentScreen, setCurrentScreen] = useState("dashboard");

  // Se não estiver logado, mostra a tela de login
  if (!isLoggedIn) {
    return <LoginScreen onLoginSuccess={() => setIsLoggedIn(true)} />;
  }

  // Se estiver na tela de sementes
  if (currentScreen === "seeds") {
    return <SeedsScreen onNavigate={setCurrentScreen} />;
  }

  // Se estiver na tela de clientes
  if (currentScreen === "clients") {
    return <ClientsScreen onNavigate={setCurrentScreen} />;
  }

  // Se estiver logado, mostra o dashboard
  return (
    <div className="min-h-screen flex flex-col" style={{ fontFamily: 'Montserrat, sans-serif' }}>
      {/* Header com Logo */}
      <header className="border-b border-border py-8">
        <div className="container mx-auto px-6 flex justify-center">
          <img 
            src={logoOrquidario} 
            alt="Orquidário" 
            className="h-32 object-contain"
          />
        </div>
      </header>

      {/* Conteúdo Principal */}
      <main className="flex-1 container mx-auto px-6 py-16">
        {/* Título de Boas-vindas */}
        <div className="text-center mb-16">
          <h1 className="text-5xl mb-4" style={{ fontFamily: 'Playfair Display, serif' }}>
            Sistema de Gestão
          </h1>
          <p className="text-xl text-muted-foreground" style={{ fontFamily: 'Montserrat, sans-serif' }}>
            Controle de Sementes e Clientes
          </p>
          <div className="w-32 h-1 bg-primary mx-auto mt-6"></div>
        </div>

        {/* Cards de Navegação */}
        <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-4 gap-6 max-w-6xl mx-auto">
          {/* Card Sementes */}
          <Card className="bg-card border-border hover:border-primary transition-all duration-300 cursor-pointer group" onClick={() => setCurrentScreen("seeds")}>
            <div className="p-8 flex flex-col items-center text-center space-y-4">
              <div className="w-20 h-20 rounded-full bg-primary/10 flex items-center justify-center group-hover:bg-primary/20 transition-colors">
                <Package className="w-10 h-10 text-primary" />
              </div>
              <h3 className="text-2xl" style={{ fontFamily: 'Playfair Display, serif' }}>
                Sementes
              </h3>
              <p className="text-muted-foreground text-sm">
                Gerenciar catálogo de sementes e espécies
              </p>
            </div>
          </Card>

          {/* Card Clientes */}
          <Card className="bg-card border-border hover:border-primary transition-all duration-300 cursor-pointer group" onClick={() => setCurrentScreen("clients")}>
            <div className="p-8 flex flex-col items-center text-center space-y-4">
              <div className="w-20 h-20 rounded-full bg-primary/10 flex items-center justify-center group-hover:bg-primary/20 transition-colors">
                <Users className="w-10 h-10 text-primary" />
              </div>
              <h3 className="text-2xl" style={{ fontFamily: 'Playfair Display, serif' }}>
                Clientes
              </h3>
              <p className="text-muted-foreground text-sm">
                Cadastro e gestão de clientes
              </p>
            </div>
          </Card>

          {/* Card Cultivo */}
          <Card className="bg-card border-border hover:border-primary transition-all duration-300 cursor-pointer group">
            <div className="p-8 flex flex-col items-center text-center space-y-4">
              <div className="w-20 h-20 rounded-full bg-primary/10 flex items-center justify-center group-hover:bg-primary/20 transition-colors">
                <Flower2 className="w-10 h-10 text-primary" />
              </div>
              <h3 className="text-2xl" style={{ fontFamily: 'Playfair Display, serif' }}>
                Cultivo
              </h3>
              <p className="text-muted-foreground text-sm">
                Acompanhar cultivo e produção
              </p>
            </div>
          </Card>

          {/* Card Relatórios */}
          <Card className="bg-card border-border hover:border-primary transition-all duration-300 cursor-pointer group">
            <div className="p-8 flex flex-col items-center text-center space-y-4">
              <div className="w-20 h-20 rounded-full bg-primary/10 flex items-center justify-center group-hover:bg-primary/20 transition-colors">
                <BarChart3 className="w-10 h-10 text-primary" />
              </div>
              <h3 className="text-2xl" style={{ fontFamily: 'Playfair Display, serif' }}>
                Relatórios
              </h3>
              <p className="text-muted-foreground text-sm">
                Visualizar estatísticas e dados
              </p>
            </div>
          </Card>
        </div>

        {/* Botão de Ação */}
        <div className="flex justify-center mt-12">
          <Button 
            className="bg-primary text-primary-foreground hover:bg-primary/90 px-8 py-6 text-lg"
            style={{ fontFamily: 'Montserrat, sans-serif' }}
          >
            Começar Agora
          </Button>
        </div>
      </main>

      {/* Footer */}
      <footer className="border-t border-border py-8">
        <div className="container mx-auto px-6 text-center">
          <p className="text-sm text-muted-foreground">
            Ricardo Vilches Aprile - Orquidário
          </p>
          <p className="text-xs text-muted-foreground mt-2">
            São José do Rio Preto - SP
          </p>
        </div>
      </footer>
    </div>
  );
}