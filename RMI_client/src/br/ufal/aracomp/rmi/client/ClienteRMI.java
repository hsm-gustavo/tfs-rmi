package br.ufal.aracomp.rmi.client;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

import br.ufal.aracomp.rmi.interfaces.IServicoRemoto;
import br.ufal.aracomp.rmi.interfaces.dt.RequisicaoDTO;
import br.ufal.aracomp.rmi.interfaces.dt.RespostaDTO;

import br.ufal.aracomp.rmi.interfaces.IServicoVendas;
import br.ufal.aracomp.rmi.interfaces.dt.VendaDTO;

public class ClienteRMI {

    public static void main(String[] args) {
        try {
            // 1. Localiza o registro RMI que está rodando no IP do servidor (aqui usamos localhost) e porta 1099
            Registry registro = LocateRegistry.getRegistry("localhost", 1099);
            Registry registro2 = LocateRegistry.getRegistry("localhost", 1100);

            // 2. Faz o 'lookup' (busca) pelo nome que o servidor registrou
            // O RMI devolve um Stub que nós convertemos para a nossa Interface
            IServicoRemoto servico = (IServicoRemoto) registro.lookup("MeuServicoRemoto");
            IServicoVendas servico2 = (IServicoVendas) registro2.lookup("MeuServicoRemoto2");

            System.out.println(">> Conectado aos servidores RMI com sucesso!\n");

            // --- Testando o Método 1 (Float) ---
            float valor = 5.0f;
            float resultadoCubo = servico.calcularCubo(valor);
            float resultadoQuadrado = servico2.calcularQuadrado(valor);

            System.out.println("--------------------servidor1---------------------");
            System.out.println("[Cliente] Resultado do Cubo de " + valor + " é: " + resultadoCubo);

            System.out.println("--------------------servidor2---------------------");

            System.out.println("[Cliente] Resultado do Quadrado de " + valor + " é: " + resultadoQuadrado);

            System.out.println("--------------------------------------------------");

            // --- Testando o Método 2 (Records / Transfer Objects) ---
            System.out.println("--------------------servidor1----------------------");
            RequisicaoDTO novaReq = new RequisicaoDTO("user_123", "GERAR_RELATORIO");
            System.out.println("[Cliente] Enviando Record para o servidor...");
            
            RespostaDTO resposta = servico.processarRequisicao(novaReq);
            
            System.out.println("[Cliente] Resposta recebida do servidor:");
            System.out.println("  -> Status: " + resposta.status());
            System.out.println("  -> Timestamp do Servidor: " + resposta.timestamp());

            System.out.println("--------------------servidor2----------------------");
            VendaDTO venda = new VendaDTO(new java.util.Date(), 250.75f);
            System.out.println("[Cliente] Enviando VendaDTO para o servidor 2...");
            servico2.informarVenda(venda);
            System.out.println("---------------------------------------------------");

        } catch (Exception e) {
            System.err.println("Erro no cliente: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
