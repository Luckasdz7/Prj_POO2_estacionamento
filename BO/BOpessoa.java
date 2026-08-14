/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BO;

import DAO.PessoaDAO;
import MODEL.Pessoa;

/**
 *
 * @author Lucas
 */
public class BOpessoa {
    PessoaDAO dao = new PessoaDAO();
    public void Salvar(Pessoa p ){
        dao.Salvar(p);
    }
    public void Atualizar(Pessoa p ){
         dao.Atualizar(p);
    }
    public void Excluir(int id ){
         dao.excluir(id);
    }
    public Pessoa BuscarporId(int id ){
        return dao.BuscarporId(0);
    }
    public Pessoa Buscarporcpf(String cpf){
       return dao.Buscarporcpf(cpf);
    }
    
    
}
