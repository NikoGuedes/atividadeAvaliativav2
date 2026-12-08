/* roboOfensivo: especializado em causar dano. */ 

public class roboOfensivo extends robo { // atributos e metodo da classe robo

    public roboOfensivo(int codigo, String nome, int ataque, int defesa, int energia, int vitorias, int derrotas, int pontos) {
        
        super (codigo, nome, ataque, defesa, energia, vitorias, derrotas, pontos);
        
    }

    @Override
    public String getTipo() {
        return "Ofensivo";
    }

    @Override
    public int calcularAtaque() {
        return getAtaque() + 5;
    }
}