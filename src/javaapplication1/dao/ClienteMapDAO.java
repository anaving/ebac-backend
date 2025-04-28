/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication1.dao;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import javaapplication1.domain.Cliente;
import javax.swing.JOptionPane;

/**
 *
 * @author Ana
 */
public class ClienteMapDAO implements IClienteDAO {
    
    private Map<String, Cliente> map;
    
    public ClienteMapDAO() {
        map = new TreeMap<>();
    }

    @Override
    public Boolean cadastrar(Cliente cliente) {
        if (map.containsKey(cliente.getCpf())) {
            return false;
        }
        
        map.put(cliente.getCpf(), cliente);
        return true;
    }

    @Override
    public void excluir(Long cpf) {
        Cliente clienteCadastrado = map.get(cpf);
        map.remove(clienteCadastrado.getCpf(), clienteCadastrado);
    }

    @Override
public void alterar(Cliente cliente) {
    
    Cliente clienteCadastrado = map.get(cliente.getCpf()); 
    if (clienteCadastrado != null) {
        clienteCadastrado.setNome(cliente.getNome());
        clienteCadastrado.setTelefone(cliente.getTelefone());
        clienteCadastrado.setNumero(cliente.getNumero());
        clienteCadastrado.setEndereco(cliente.getEndereco());
        clienteCadastrado.setCidade(cliente.getCidade());
        clienteCadastrado.setEstado(cliente.getEstado());
    } else {
        
        JOptionPane.showMessageDialog(null, "Cliente não encontrado.", "Erro", JOptionPane.ERROR_MESSAGE);
    }
}

    @Override
    public Cliente consultar(Long cpf) {
        return this.map.get(cpf);
    }
    
    
    
}
