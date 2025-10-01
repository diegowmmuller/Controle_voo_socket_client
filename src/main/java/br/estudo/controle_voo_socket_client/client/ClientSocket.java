/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.estudo.controle_voo_socket_client.client;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import javax.swing.JOptionPane;

/**
 *
 * @author diego
 */
public class ClientSocket {
    
    public ClientSocket(){
    }

    public void comunicarComServidor() {
        try (Socket servidor = new Socket("127.0.0.1", 3000); PrintWriter writer = new PrintWriter(servidor.getOutputStream(), true); BufferedReader reader = new BufferedReader(new InputStreamReader(servidor.getInputStream()))) {

            boolean flag = true;
            while (flag) {
                String mensagem = JOptionPane.showInputDialog(
                        "Informe a consulta desejada:\n'C;A1;4' para consulta\n'M;A1;4' para marcação\nDigite 'fim' para sair");

                if ("fim".equalsIgnoreCase(mensagem)) {
                    flag = false;
                    continue;
                }

                writer.println(mensagem);
                String resposta = reader.readLine();
                JOptionPane.showMessageDialog(null, "Resposta do servidor: " + resposta);
            }

        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Erro de comunicação: " + e.getMessage());            
        }
    }

}
