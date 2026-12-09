/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.dao;

import conexao.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import model.bean.Usuario;

/**
 *
 * @author Aluno
 */
public class UsuarioDAO {

    public void create(Usuario u) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;

        try {
            String query = "INSERT INTO usuario(nome, email) VALUES (?, ?)";
            stmt = con.prepareStatement(query);
            stmt.setString(1, u.getNome());
            stmt.setString(3, u.getEmail());

            stmt.executeUpdate();

            JOptionPane.showMessageDialog(null, "Usuario cadastrado com sucesso!");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao cadastrar Usuario. Erro: " + ex.getMessage());
        } finally {
            Conexao.fecharConexao(con, stmt);
        }
    }

    public ArrayList<Usuario> read() {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        ArrayList<Usuario> listaUsuario = new ArrayList();

        try {
            String query = "SELECT * FROM usuario";
            stmt = con.prepareStatement(query);

            rs = stmt.executeQuery();

            while (rs.next()) {
                Usuario u=new Usuario();
                u.setId(rs.getInt("id_USUARIO"));
                u.setNome(rs.getString("nome"));
                u.setEmail(rs.getString("email"));

                listaUsuario.add(u);
            }

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao consultar Usuario. Erro: " + ex.getMessage());
        } finally {
            Conexao.fecharConexao(con, stmt, rs);
        }
        return listaUsuario;
    }
    
    public Usuario read(int id) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        ArrayList<Usuario> listaUsuario = new ArrayList();

        try {
            String query = "SELECT * FROM usuario WHERE id_usuario = ?";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, id);

            rs = stmt.executeQuery();

            if (rs.next()) {
                Usuario u = new Usuario();
                u.setId(rs.getInt("id_usuario"));
                u.setNome(rs.getString("nome"));
                u.setEmail(rs.getString("cpf"));

                return u;
            }

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao consultar Usuario. Erro: " + ex.getMessage());
        } finally {
            Conexao.fecharConexao(con, stmt, rs);
        }
        return null;
    }

    public void update(Usuario u) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;

        try {
            String query = "UPDATE usuario"
                    + "SET nome = ?, email = ? "
                    + "WHERE id_usuario = ?";
            stmt = con.prepareStatement(query);
            stmt.setString(1, u.getNome());
            stmt.setString(3, u.getEmail());
            stmt.setInt(4, u.getId());

            stmt.executeUpdate();

            JOptionPane.showMessageDialog(null, "Usuário atualizado com sucesso");

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao editar Usuário. Erro: " + ex.getMessage());

        } finally {
            Conexao.fecharConexao(con, stmt);
        }
    }
    public void destroy(Usuario u) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;

        try {
            String query = "DELETE FROM  usuario WHERE id_usuario = ?";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, u.getId());

            stmt.executeUpdate();

            JOptionPane.showMessageDialog(null, "Usuário excluido com sucesso");

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao excluir Usuário. Erro: " + ex.getMessage());

        } finally {
            Conexao.fecharConexao(con, stmt);
        }
    }
}
