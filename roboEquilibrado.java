/* Equilibrado: não recebe modificadores adicionais. */


public class roboEquilibrado extends robo {

    public roboEquilibrado(int codigo, String nome, int ataque, int defesa, int energia, int vitorias, int derrotas, int pontos) {
        
        super (codigo, nome, ataque, defesa, energia, vitorias, derrotas, pontos);
        
    }
    @Override
    public String getTipo() {
        return "equilibrado";
    }

}