package br.ufal.aracomp.rmi.server;



import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;

import br.ufal.aracomp.rmi.interfaces.IServicoRemoto;
import br.ufal.aracomp.rmi.interfaces.dt.RequisicaoDTO;
import br.ufal.aracomp.rmi.interfaces.dt.RespostaDTO;

// Implementação da Interface Remota
public class ServicoRemoto implements IServicoRemoto {

    @Override
    public float calcularCubo(float numero) throws RemoteException {
        System.out.println("[Servidor] Processando cálculo do cubo para: " + numero);
        return numero * numero * numero;
    }

    @Override
    public RespostaDTO processarRequisicao(RequisicaoDTO requisicao) throws RemoteException {
        System.out.println("[Servidor] Processando requisição do usuário: " + requisicao.usuarioId());
        
        String statusSucesso = "Operação '" + requisicao.operacao() + "' realizada com sucesso!";
        return new RespostaDTO(statusSucesso, System.currentTimeMillis());
    }

    public static void main(String[] args) {
    	//IMPORTANTE (SE REDE REAL): Defina o IP do servidor
    	//Opcional, se "localhost"
    	System.setProperty("java.rmi.server.hostname", "127.0.0.1");
    	try {
        	// Instancia o serviço real
            ServicoRemoto servicoReal = new ServicoRemoto();

            // Exporta o objeto para escutar na porta 0 (escolhe uma porta aleatória disponível)
            // Isso cria o "Stub" (o esqueleto de comunicação)
            //IMPORTANTE (SE REDE REAL): escolher uma porta que esteja liberada no firewall
            IServicoRemoto stub = (IServicoRemoto) UnicastRemoteObject.exportObject(servicoReal, 0);

            // Inicia o RMI Registry na porta padrão 1099 via código (evita ter que rodar o 'rmiregistry' no terminal)
            //IMPORTANTE (SE REDE REAL): escolher uma porta que esteja liberada no firewall
            Registry registro = LocateRegistry.createRegistry(1099);

            // Vincula o Stub no registro com um nome único
            registro.rebind("MeuServicoRemoto", stub);

            System.out.println(">> Servidor RMI pronto e aguardando chamadas...");

        } catch (Exception e) {
            System.err.println("Erro no servidor: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
