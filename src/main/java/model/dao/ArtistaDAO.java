package model.dao;

import conexao.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import model.bean.Artista;

public class ArtistaDAO {

    public void create(Artista a) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;

        try {
            String query = "INSERT INTO artista(nome, genero) VALUES (?, ?)";
            stmt = con.prepareStatement(query);
            stmt.setString(1, a.getNome());
            stmt.setString(2, a.getGenero());

            stmt.executeUpdate();

            JOptionPane.showMessageDialog(null, "Artista cadastrado com sucesso!");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao cadastrar Artista. Erro: " + ex.getMessage());
        } finally {
            Conexao.fecharConexao(con, stmt);
        }
    }

    public ArrayList<Artista> read() {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        ArrayList<Artista> listaArtista = new ArrayList<>();

        try {
            String query = "SELECT * FROM artista";
            stmt = con.prepareStatement(query);
            rs = stmt.executeQuery();

            while (rs.next()) {
                Artista a = new Artista();
                a.setId(rs.getInt("id_artista"));
                a.setNome(rs.getString("nome"));
                a.setGenero(rs.getString("genero"));

                listaArtista.add(a);
            }

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao consultar Artista. Erro: " + ex.getMessage());
        } finally {
            Conexao.fecharConexao(con, stmt, rs);
        }
        return listaArtista;
    }

    public Artista read(int id) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            String query = "SELECT * FROM artista WHERE id_artista = ?";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, id);
            rs = stmt.executeQuery();

            if (rs.next()) {
                Artista a = new Artista();
                a.setId(rs.getInt("id_artista"));
                a.setNome(rs.getString("nome"));
                a.setGenero(rs.getString("genero"));

                return a;
            }

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao consultar Artista. Erro: " + ex.getMessage());
        } finally {
            Conexao.fecharConexao(con, stmt, rs);
        }
        return null;
    }
}
