# 🏰 ArtixClans - Plugin de Clãs para Minecraft

**Versão atual: 1.0.0** | **Java 17+** | **Spigot 1.20+**

## 📋 Descrição
ArtixClans é um plugin completo de sistema de clãs para servidores Minecraft. Permite que jogadores criem, gerenciem e desenvolvam seus próprios clãs com uma experiência imersiva e cheia de recursos.

## ✨ Funcionalidades

### 🛠️ Comandos Principais
- `/clan criar <nome>` - Crie um novo clã
- `/clan convidar <jogador>` - Convide jogadores para seu clã
- `/clan entrar <nome>` - Aceite um convite e entre em um clã
- `/clan sair` - Saia do clã atual
- `/clan info [clã]` - Veja informações detalhadas de um clã
- `/clan list` - Liste todos os clãs do servidor

### 👑 Sistema de Hierarquia
- **Líder** - Controle total do clã
- **Capitão** - Gerenciamento de membros e bases
- **Membro** - Participação nas atividades do clã

### 🏠 Sistema de Bases
- Crie bases para seu clã proteger
- Sistema de territórios com proteção contra grief
- Expanda sua base gastando recursos do clã

### ⚔️ Recursos de Combate
- Guerras entre clãs
- Sistema de alianças
- Rankings de clãs mais poderosos

### 💾 Armazenamento
- Suporte completo a MySQL e SQLite
- Backup automático de dados
- Sistema anti-corrupção de arquivos

## 🔧 Configuração

1. Coloque o arquivo `ArtixClans.jar` na pasta `plugins` do seu servidor
2. Reinicie o servidor
3. Configure o arquivo `config.yml` conforme sua necessidade
4. Divirta-se! 🎮

## 📁 Estrutura do Plugin

```
ArtixClans/
├── src/
│   └── main/
│       ├── java/br/artixclans/
│       │   ├── ArtixClans.java
│       │   ├── commands/
│       │   ├── listeners/
│       │   └── managers/
│       └── resources/
│           ├── config.yml
│           └── plugin.yml
├── pom.xml
└── README.md

```

## ⚙️ Requisitos
- Java 17 ou superior
- Servidor Spigot/Paper 1.20+
- MySQL (opcional, para armazenamento em nuvem)

## 📥 Instalação

1. **Download**: Baixe a última versão na [página de releases](https://github.com/sakiidev/ArtixClans/releases)
2. **Instalação**: Coloque o JAR na pasta plugins
3. **Configuração**: Ajuste o config.yml conforme necessário
4. **Reload**: Use `/reload` ou reinicie o servidor

## 🎯 Próximas Atualizações
- [ ] Sistema de missões para clãs
- [ ] Loja exclusiva de clãs
- [ ] Eventos automáticos entre clãs
- [ ] Integração com Discord
- [ ] Sistema de evolução de clãs

## 🐛 Reportar Bugs
Encontrou um bug? Por favor, abra uma [issue](https://github.com/sakiidev/ArtixClans/issues) com:
- Descrição detalhada do problema
- Passos para reproduzir
- Logs de erro (se houver)

## 📞 Suporte
- **E-mail**: falar.saki@gmail.com
- **GitHub**: [@sakiidev](https://github.com/sakiidev)

## 📜 Licença
Este projeto está licenciado sob a licença MIT - veja o arquivo [LICENSE](LICENSE) para mais detalhes.

## 👨‍💻 Autor
Desenvolvido por **sakiidev** com ❤️ para a comunidade Minecraft.

---

**⭐ Gostou do projeto? Deixe uma estrela no GitHub!** ⭐
