package br.ufal.aracomp.rmi.interfaces;

import java.rmi.Remote;
import java.rmi.RemoteException;

import br.ufal.aracomp.rmi.interfaces.dt.VendaDTO;

//Interface Remota
public interface IServicoVendas extends Remote {
    
    // Método 1: Recebe e retorna "tipo nativo"
    int calcularQuadrado(float numero) throws RemoteException;
    
    // Método 2: Recebe e retorna "objeto"
    void informarVenda(VendaDTO venda) throws RemoteException;
}
