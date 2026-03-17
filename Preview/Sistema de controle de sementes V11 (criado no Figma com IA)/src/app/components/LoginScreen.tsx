import { useState } from "react";
import logoOrquidario from "figma:asset/10fbb740dadea554b2b37a88b39aaf08e174535e.png";
import { Button } from "./ui/button";
import { Input } from "./ui/input";
import { Label } from "./ui/label";
import { Card } from "./ui/card";
import { Lock, User } from "lucide-react";

interface LoginScreenProps {
  onLoginSuccess: () => void;
}

export function LoginScreen({ onLoginSuccess }: LoginScreenProps) {
  const [usuario, setUsuario] = useState("");
  const [senha, setSenha] = useState("");

  const handleLogin = (e: React.FormEvent) => {
    e.preventDefault();
    // Aqui você implementaria a lógica de autenticação
    if (usuario && senha) {
      onLoginSuccess();
    }
  };

  const handleAlterarSenha = () => {
    // Lógica para alterar senha
    alert("Funcionalidade de alteração de senha");
  };

  return (
    <div className="min-h-screen flex items-center justify-center p-6" style={{ fontFamily: 'Montserrat, sans-serif' }}>
      {/* Ornamento decorativo de fundo */}
      <div className="absolute inset-0 overflow-hidden pointer-events-none">
        <div className="absolute top-0 left-0 w-96 h-96 bg-primary/5 rounded-full blur-3xl -translate-x-1/2 -translate-y-1/2"></div>
        <div className="absolute bottom-0 right-0 w-96 h-96 bg-primary/5 rounded-full blur-3xl translate-x-1/2 translate-y-1/2"></div>
      </div>

      {/* Card de Login */}
      <Card className="w-full max-w-md bg-card border-border relative z-10">
        <div className="p-10">
          {/* Logo */}
          <div className="flex justify-center mb-8">
            <img 
              src={logoOrquidario} 
              alt="Orquidário" 
              className="h-24 object-contain"
            />
          </div>

          {/* Título do Sistema */}
          <div className="text-center mb-8">
            <h1 className="text-3xl mb-2" style={{ fontFamily: 'Playfair Display, serif' }}>
              Sistema de Gestão
            </h1>
            <div className="w-20 h-1 bg-primary mx-auto mt-3"></div>
            <p className="text-sm text-muted-foreground mt-4">
              Controle de Sementes e Clientes
            </p>
          </div>

          {/* Formulário de Login */}
          <form onSubmit={handleLogin} className="space-y-6">
            {/* Campo Usuário */}
            <div className="space-y-2">
              <Label htmlFor="usuario" className="text-foreground">
                Usuário
              </Label>
              <div className="relative">
                <User className="absolute left-3 top-1/2 -translate-y-1/2 w-5 h-5 text-muted-foreground" />
                <Input
                  id="usuario"
                  type="text"
                  value={usuario}
                  onChange={(e) => setUsuario(e.target.value)}
                  className="pl-11 bg-input-background border-border text-foreground focus:border-primary"
                  placeholder="Digite seu usuário"
                  required
                />
              </div>
            </div>

            {/* Campo Senha */}
            <div className="space-y-2">
              <Label htmlFor="senha" className="text-foreground">
                Senha
              </Label>
              <div className="relative">
                <Lock className="absolute left-3 top-1/2 -translate-y-1/2 w-5 h-5 text-muted-foreground" />
                <Input
                  id="senha"
                  type="password"
                  value={senha}
                  onChange={(e) => setSenha(e.target.value)}
                  className="pl-11 bg-input-background border-border text-foreground focus:border-primary"
                  placeholder="Digite sua senha"
                  required
                />
              </div>
            </div>

            {/* Botões */}
            <div className="space-y-3 pt-4">
              <Button
                type="submit"
                className="w-full bg-primary text-primary-foreground hover:bg-primary/90 py-6"
              >
                Entrar
              </Button>

              <Button
                type="button"
                variant="outline"
                onClick={handleAlterarSenha}
                className="w-full border-border text-foreground hover:bg-secondary hover:text-secondary-foreground py-6"
              >
                Alterar Senha
              </Button>
            </div>
          </form>
        </div>

        {/* Footer do Card */}
        <div className="border-t border-border py-4 px-10 text-center">
          <p className="text-xs text-muted-foreground">
            Ricardo Vilches Aprile - Orquidário
          </p>
          <p className="text-xs text-muted-foreground mt-1">
            São José do Rio Preto - SP
          </p>
        </div>
      </Card>
    </div>
  );
}
