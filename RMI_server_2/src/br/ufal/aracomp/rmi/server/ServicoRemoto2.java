package br.ufal.aracomp.rmi.server;



import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;

import br.ufal.aracomp.rmi.interfaces.IServicoVendas;
import br.ufal.aracomp.rmi.interfaces.dt.VendaDTO;

// Implementação da Interface Remota
public class ServicoRemoto2 implements IServicoVendas {

    @Override
    public int calcularQuadrado(float numero) throws RemoteException {
        System.out.println("[Servidor 2] Processando cálculo do quadrado para: " + numero);
        return (int) (numero * numero);
    }

    @Override
    public void informarVenda(VendaDTO venda) throws RemoteException {
        System.out.println("[Servidor 2] Processando venda para: " + venda.data());
    }

    public static void main(String[] args) {
    	//IMPORTANTE (SE REDE REAL): Defina o IP do servidor
    	//Opcional, se "localhost"
    	System.setProperty("java.rmi.server.hostname", "127.0.0.1");
    	try {
        	// Instancia o serviço real
            ServicoRemoto2 servicoReal = new ServicoRemoto2();

            // Exporta o objeto para escutar na porta 0 (escolhe uma porta aleatória disponível)
            // Isso cria o "Stub" (o esqueleto de comunicação)
            //IMPORTANTE (SE REDE REAL): escolher uma porta que esteja liberada no firewall
            IServicoVendas stub = (IServicoVendas) UnicastRemoteObject.exportObject(servicoReal, 2002);

            // Inicia o RMI Registry na porta padrão 1099 via código (evita ter que rodar o 'rmiregistry' no terminal)
            //IMPORTANTE (SE REDE REAL): escolher uma porta que esteja liberada no firewall
            Registry registro = LocateRegistry.createRegistry(1100);

            // Vincula o Stub no registro com um nome único
            registro.rebind("MeuServicoRemoto2", stub);

            System.out.println(">> Servidor RMI 2 pronto e aguardando chamadas...");

        } catch (Exception e) {
            System.err.println("Erro no servidor 2: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
