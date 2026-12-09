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
import model.bean.Artista;
import model.bean.Musica;
import model.bean.Usuario;

/**
 *
 * @author Aluno
 */
public class MusicaDAO {
    public void create(Musica m) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;

        try {
            String query = "INSERT INTO musica(duracao, album, artista) VALUES (?, ?, ?)";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, m.getDuracao());
            stmt.setInt(2, m.getArtista().getId());
            stmt.setString(3, m.getAlbum());
            

            stmt.executeUpdate();
            

            JOptionPane.showMessageDialog(null, "Musica cadastrado com sucesso!");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao cadastrar Musica. Erro: " + ex.getMessage());
        } finally {
            Conexao.fecharConexao(con, stmt);
        }
    }

    public ArrayList<Musica> read() {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        ArrayList<Musica> listaMusica = new ArrayList();

        try {
            String query = "SELECT * FROM musica";
            stmt = con.prepareStatement(query);

            rs = stmt.executeQuery();

            while (rs.next()) {
                Musica m=new Musica();
                m.setId(rs.getInt("id_MUSICA"));
                m.setDuracao(rs.getString("duracao"));
                m.setAlbum(rs.getString("album"));
                m.setArtista(rs.getString("artista"));
                
                // definir o aributo da associação
                ArtistaDAO = new ArtistaDAo();
                Artista g = daoGenero.read(rs.getInt("id_artista"));
                m.setArtista(a);
                
                listaMusica.add(m);
            }

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao consultar Usuario. Erro: " + ex.getMessage());
        } finally {
            Conexao.fecharConexao(con, stmt, rs);
        }
        return listaMusica;
    }
    
    public Musica read(int id) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        ArrayList<Musica> listaMusica = new ArrayList();

        try {
            String query = "SELECT * FROM musica WHERE id_musica = ?";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, id);

            rs = stmt.executeQuery();

            if (rs.next()) {
                Musica m = new Musica();
                m.setId(rs.getInt("id_musica"));
                m.setDuracao(rs.getString("duracao"));
                m.setArtista(rs.getString("artista"));
                m.setAlbum(rs.getString("album"));

                return m;
            }

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao consultar Musica. Erro: " + ex.getMessage());
        } finally {
            Conexao.fecharConexao(con, stmt, rs);
        }
        return null;
    }

}