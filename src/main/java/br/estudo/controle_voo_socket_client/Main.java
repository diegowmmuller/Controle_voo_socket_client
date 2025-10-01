
package br.estudo.controle_voo_socket_client;

import br.estudo.controle_voo_socket_client.client.ClientSocket;

public class Main {

    public static void main(String[] args) {
        ClientSocket client = new ClientSocket();
        
        client.comunicarComServidor();
    }
}
