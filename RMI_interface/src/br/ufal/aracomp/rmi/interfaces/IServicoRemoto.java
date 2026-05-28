package br.ufal.aracomp.rmi.interfaces;

import java.rmi.Remote;
import java.rmi.RemoteException;

import br.ufal.aracomp.rmi.interfaces.dt.RequisicaoDTO;
import br.ufal.aracomp.rmi.interfaces.dt.RespostaDTO;

//Interface Remota
public interface IServicoRemoto extends Remote {
    
    // Método 1: Recebe e retorna "tipo nativo"
    float calcularCubo(float numero) throws RemoteException;
    
    // Método 2: Recebe e retorna "objeto"
    RespostaDTO processarRequisicao(RequisicaoDTO requisicao) throws RemoteException;
}
