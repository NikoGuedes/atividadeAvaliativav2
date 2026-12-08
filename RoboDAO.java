import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class RoboDAO {

    public void inserir(robo r) throws Exception {
        Connection conn = Conexao.getConnection();
        PreparedStatement pstm = conn.prepareStatement("INSERT INTO robo VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?);");
        pstm.setInt(1, r.getCodigo());
        pstm.setString(2, r.getNome());
        pstm.setString(3, r.getTipo());
        pstm.setInt(4, r.getAtaque());
        pstm.setInt(5, r.getDefesa());
        pstm.setInt(6, r.getEnergiaAtual());
        pstm.setInt(7, r.getVitorias());
        pstm.setInt(8, r.getDerrotas());
        pstm.setInt(9, 0);
        pstm.setInt(10, r.getPontos());
        pstm.execute();
        pstm.close();
        conn.close();
    }

    public ArrayList<robo> listarTodos() throws Exception {
        ArrayList<robo> lista = new ArrayList<>();
        Connection conn = Conexao.getConnection();
        PreparedStatement pstm = conn.prepareStatement("SELECT * FROM robo;");
        ResultSet rs = pstm.executeQuery();

        while (rs.next()) {
            int cod = rs.getInt("codigo");
            String nome = rs.getString("nome");
            String tipo = rs.getString("tipo");
            int atq = rs.getInt("ataque");
            int def = rs.getInt("defesa");
            int ene = rs.getInt("energia");
            int vit = rs.getInt("vitorias");
            int der = rs.getInt("derrotas");
            int pts = rs.getInt("pontos");

            if (tipo.equals("ofensivo")) {
                lista.add(new roboOfensivo(cod, nome, atq, def, ene, vit, der, pts));
            } else if (tipo.equals("defensivo")) {
                lista.add(new roboDefensivo(cod, nome, atq, def, ene, vit, der, pts));
            } else {
                lista.add(new roboEquilibrado(cod, nome, atq, def, ene, vit, der, pts));
            }
        }
        rs.close();
        pstm.close();
        conn.close();
        return lista;
    }

    public void atualizar(robo r) throws Exception {
        Connection conn = Conexao.getConnection();
        PreparedStatement pstm = conn.prepareStatement("UPDATE robo SET energia = ?, vitorias = ?, derrotas = ?, pontos = ? WHERE codigo = ?;");
        pstm.setInt(1, r.getEnergiaAtual());
        pstm.setInt(2, r.getVitorias());
        pstm.setInt(3, r.getDerrotas());
        pstm.setInt(4, r.getPontos());
        pstm.setInt(5, r.getCodigo());
        pstm.execute();
        pstm.close();
        conn.close();
    }

    // Transação para atualizar os dois robôs do combate juntos
    public void atualizarCombate(robo r1, robo r2, boolean simularFalha) throws Exception {
        Connection conn = Conexao.getConnection();
        {
            conn.setAutoCommit(false);

            PreparedStatement pstm1 = conn.prepareStatement("UPDATE robo SET energia = ?, vitorias = ?, derrotas = ?, pontos = ? WHERE codigo = ?;");
            pstm1.setInt(1, r1.getEnergiaAtual());
            pstm1.setInt(2, r1.getVitorias());
            pstm1.setInt(3, r1.getDerrotas());
            pstm1.setInt(4, r1.getPontos());
            pstm1.setInt(5, r1.getCodigo());
            pstm1.execute();
            pstm1.close();

            if (simularFalha) {
                throw new Exception("Falha controlada simulada antes de gravar o segundo robô!");
            }

            PreparedStatement pstm2 = conn.prepareStatement("UPDATE robo SET energia = ?, vitorias = ?, derrotas = ?, pontos = ? WHERE codigo = ?;");
            pstm2.setInt(1, r2.getEnergiaAtual());
            pstm2.setInt(2, r2.getVitorias());
            pstm2.setInt(3, r2.getDerrotas());
            pstm2.setInt(4, r2.getPontos());
            pstm2.setInt(5, r2.getCodigo());
            pstm2.execute();
            pstm2.close();
            conn.close();
        }
    }

    public void remover(int codigo) throws Exception {
        Connection conn = Conexao.getConnection();
        PreparedStatement pstm = conn.prepareStatement("DELETE FROM robo WHERE codigo = ?;");
        pstm.setInt(1, codigo);
        pstm.execute();
        pstm.close();
        conn.close();
    }
}