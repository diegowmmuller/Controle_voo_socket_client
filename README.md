# ✈️ Controle de Voo - Cliente Socket

Este projeto implementa um **cliente socket em Java** para comunicação com um servidor de controle de voo.  
O cliente envia consultas e marcações de voos para o servidor, recebendo as respostas em tempo real.

---

## 📌 Funcionalidades

- Conecta a um servidor socket na porta `3000` (localhost).
- Envia mensagens de consulta ou marcação de voos.
- Exibe respostas recebidas do servidor em janelas (`JOptionPane`).
- Encerra a execução ao digitar `fim`.

---

## 🛠️ Tecnologias Utilizadas

- **Java 21**
- **Swing (JOptionPane)** para interação simples com o usuário.
- **Sockets** para comunicação em rede (`java.net.Socket`).
