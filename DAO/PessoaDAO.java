/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import MODEL.Pessoa;
import UTIL.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;

/**
 *
 * @author Lucas
 */
public class PessoaDAO {
    
    Connection conn;
    public PessoaDAO(){
        conn = new Conexao().conectar();
    }
    
    public void Salvar(Pessoa p ){
        String sql = "insert into Pessoa(nome,cpf) VALUES (?,?)";
        try{
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, p.getNome());
            stmt.setString(2, p.getCpf());
            stmt.execute();
              JOptionPane.showMessageDialog(null, "Sucesso ao Salvar Dados");
        }catch(SQLException e){
           JOptionPane.showMessageDialog(null, "Erro ao Salvar Dados");
        }
    }
    
    public void Atualizar(Pessoa p ){
        String sql = "UPDATE Pessoa SET nome = ?, cpf = ? WHERE idpessoa = ?";
        try{
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, p.getNome());
            stmt.setString(2, p.getCpf());
            stmt.setInt(3, p.getIdpessoa());
            stmt.execute();
              JOptionPane.showMessageDialog(null, "Sucesso ao Atualizar Dados");
        }catch(SQLException e){
          JOptionPane.showMessageDialog(null, "Erro ao Atualizar Dados");
        }
    }
    public void excluir(int id){
        String sql = "DELETE FROM Pessoa WHERE idpessoa = ?";
        try{
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, id);
            stmt.execute();
            JOptionPane.showMessageDialog(null, "Sucesso ao Excluir Dados");
        }catch(SQLException e){
           JOptionPane.showMessageDialog(null, "Erro ao Excluir Dados");
        }
    }
    public Pessoa BuscarporId(int id){
         String sql = "SELECT * FROM Pessoa WHERE idpessoa = ?";
         Pessoa p = null;
        try{
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            while(rs.next()){
                p = mapear(rs);
            }
            
            JOptionPane.showMessageDialog(null, "Sucesso ao buscar Dados");
            return p;
        }catch(SQLException e){
           JOptionPane.showMessageDialog(null, "Erro ao Excluir Dados");
           return null;
        }
    }
    public Pessoa Buscarporcpf(String cpf){
        
        String sql = "SELECT * FROM Pessoa WHERE cpf = ?";
         Pessoa p = null;
        try{
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, cpf);
            ResultSet rs = stmt.executeQuery();
            while(rs.next()){
                p = mapear(rs);
            }
            
            JOptionPane.showMessageDialog(null, "Sucesso ao buscar Dados");
            return p;
        }catch(SQLException e){
           JOptionPane.showMessageDialog(null, "Erro ao Excluir Dados");
           return null;
        }
    }
    private Pessoa mapear(ResultSet rs){
        Pessoa p = new Pessoa();
        try{
             p.setIdpessoa(rs.getInt("idpessoa"));
             p.setNome(rs.getString("nome"));
             p.setCpf(rs.getString("cpf"));
             return p;
        }catch(SQLException e){
           JOptionPane.showMessageDialog(null, "Erro ao mapear Dados");
           return null;
        }
       
        
    }
}
