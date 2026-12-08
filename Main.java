import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);
        ArrayList<robo> robos = new ArrayList<>();
        RoboDAO dao = new RoboDAO();

        int option = 0;
        int codigoRobo = 1;
        int quantidadeRobos = 0;

        try {
            robos = dao.listarTodos();
            quantidadeRobos = robos.size();
            for (robo r : robos) {
                if (r.getCodigo() >= codigoRobo) {
                    codigoRobo = r.getCodigo() + 1;
                }
            }
        } catch (Exception e) {}

        do {

            System.out.println("\nATIVIDADE AVALIATIVA Campeonato de robôs de combate\n");

            System.out.println("0. Sair");
            System.out.println("1. Cadastrar robôs");
            System.out.println("2. Consultar robô pelo código:");
            System.out.println("3. Listar todos os robôs:");
            System.out.println("4. Realizar um combate");
            System.out.println("5. Recuperar energia");
            System.out.println("6. Rodada Geral");
            System.out.println("7. Exibir Classificação");
            System.out.println("8. Excluir Participante");
            option = s.nextInt();

            switch (option) {

                case 0: 

                    System.out.println("Saindo do programa...");
                    break;
                
                
                case 1:

                    int codigo = codigoRobo;
                    codigoRobo++;

                    System.out.print("Informe o nome do robô: \n");
                    String nome = s.next();
                    System.out.print("Informe o ataque do robô: \n");
                    int ataque = s.nextInt();

                    while (ataque < 10 || ataque > 30) {
                        System.out.println("Ataque invalido! Informe novamente: \n");
                        ataque = s.nextInt();
                    }

                    System.out.print("Informe a defesa do robô: \n");
                    int defesa = s.nextInt();
                    while (defesa < 0 || defesa > 20) {
                        System.out.println("Defesa invalida! Informe novamente: \n");
                        defesa = s.nextInt();
                    }

                    System.out.println("Seu código foi gerado: " + codigo + "\n");

                    System.out.println("Escolha o tipo de robo:");
                    System.out.println("1. Ofensivo");
                    System.out.println("2. Defensivo");
                    System.out.println("3. Equilibrado");
                    int tipo = s.nextInt();
                    while (tipo < 1 || tipo > 3) {
                        System.out.println("Tipo invalido! Escolha novamente:");
                        tipo = s.nextInt();
                    }

                    robo robo;

                    if (tipo == 1) {
                        robo = new roboOfensivo(codigo, nome, ataque, defesa, 100, 0, 0, 0);
                    } else if (tipo == 2) {
                        robo = new roboDefensivo(codigo, nome, ataque, defesa, 100, 0, 0, 0);
                    } else {
                        robo = new roboEquilibrado(codigo, nome, ataque, defesa, 100, 0, 0, 0);
                    }

                    robos.add(robo);
                    quantidadeRobos++;

                    try {
                        dao.inserir(robo);
                    } catch (Exception e) {
                        System.out.println("Erro ao cadastrar o robô: " + e.getMessage());
                    }

                    System.out.println("Robô cadastrado com sucesso!");
                    break;

                case 2:

                    System.out.print("Informe o codigo do robo: ");
                    int codigoBusca = s.nextInt();

                    int encontrou = 0;

                    for (robo r : robos) {

                        if (r.getCodigo() == codigoBusca) {

                            System.out.println("Codigo: " + r.getCodigo());
                            System.out.println("Nome: " + r.getNome());
                            System.out.println("Ataque: " + r.getAtaque());
                            System.out.println("Defesa: " + r.getDefesa());
                            System.out.println("Energia: " + r.getEnergiaAtual());
                            System.out.println("Vitorias: " + r.getVitorias());
                            System.out.println("Derrotas: " + r.getDerrotas());
                            System.out.println("Pontos: " + r.getPontos());

                            if (r.getEnergiaAtual() >= 30) {
                                System.out.println("disponivel");
                            } else {
                                System.out.println("em recuperacao");
                            }

                            System.out.println("Tipo: " + r.getTipo());
                            encontrou = 1;
                        }
                    }

                    if (encontrou == 0) {
                        System.out.println("Codigo nao encontrado!");
                    }
                    break;

                case 3:

                    if (quantidadeRobos == 0) {
                        System.out.println("Nenhum robo cadastrado!");
                        break;
                    }

                    for (robo r : robos) {

                        System.out.println("Codigo: " + r.getCodigo());
                        System.out.println("Nome: " + r.getNome());
                        System.out.println("Ataque: " + r.getAtaque());
                        System.out.println("Defesa: " + r.getDefesa());
                        System.out.println("Energia: " + r.getEnergiaAtual());
                        System.out.println("Vitorias: " + r.getVitorias());
                        System.out.println("Derrotas: " + r.getDerrotas());
                        System.out.println("Pontos: " + r.getPontos());

                        if (r.getEnergiaAtual() >= 30) {
                            System.out.println("disponivel");
                        } else {
                            System.out.println("em recuperacao");
                        }
                        System.out.println("-----------------------");
                    }
                    break;

                case 4:

                    if (quantidadeRobos < 2) {
                        System.out.print("É necessario ter pelo menos dois robos cadastrados!");
                        break;
                    }

                    int encontrouRobo1 = 0;
                    int codigoRobo1 = 0;

                    int encontrouRobo2 = 0;
                    int codigoRobo2 = 0;

                    while (encontrouRobo1 == 0 || encontrouRobo2 == 0 || codigoRobo1 == codigoRobo2) {

                        encontrouRobo1 = 0;
                        encontrouRobo2 = 0;

                        System.out.print("Informe o codigo do primeiro robo: ");
                        codigoRobo1 = s.nextInt();

                        System.out.print("Informe o codigo do segundo robo: ");
                        codigoRobo2 = s.nextInt();

                        if (codigoRobo1 == codigoRobo2) {
                            System.out.println("Os robos precisam ser diferentes!");
                        } else {
                            for (robo r : robos) {
                                if (r.getCodigo() == codigoRobo1) {
                                    encontrouRobo1 = 1;
                                }
                                if (r.getCodigo() == codigoRobo2) {
                                    encontrouRobo2 = 1;
                                }
                            }

                            if (encontrouRobo1 == 0 || encontrouRobo2 == 0) {
                                System.out.println("Um dos robos nao existe! Informe novamente.\n");
                            }
                        }
                    }

                    robo atacante;
                    robo defensor;

                    for (robo robo1 : robos) {
                        if (robo1.getCodigo() == codigoRobo1) {
                            for (robo robo2 : robos) {
                                if (robo2.getCodigo() == codigoRobo2) {
                                    if (robo1.getEnergiaAtual() < 30 || robo2.getEnergiaAtual() < 30) {
                                        System.out.print("Um dos robos estão em recuperação!");
                                        break;
                                    } else {
                                        System.out.println("Estão disponiveis para combate!");
                                    }

                                    if (robo1.getPontos() < robo2.getPontos()) {
                                        atacante = robo1;
                                        defensor = robo2;
                                    } else if (robo2.getPontos() < robo1.getPontos()) {
                                        atacante = robo2;
                                        defensor = robo1;
                                    } else {
                                        if (robo1.getCodigo() < robo2.getCodigo()) {
                                            atacante = robo1;
                                            defensor = robo2;
                                        } else {
                                            atacante = robo2;
                                            defensor = robo1;
                                        }
                                    }

                                    for (int rodada = 1; rodada <= 5; rodada++) {
                                        System.out.println("Rodada " + rodada);
                                        int dano = atacante.calcularAtaque() - defensor.getDefesa();

                                        if (dano < 5) {
                                            dano = 5;
                                        }
                                        if (rodada % 2 == 0) {
                                            dano = dano + 5;
                                        }
                                        dano = defensor.reduzirDanoRecebido(dano);
                                        defensor.perderEnergia(dano);
                                        System.out.println(atacante.getNome() + " atacou " + defensor.getNome());
                                        System.out.println("Dano causado: " + dano);
                                        System.out.println("Energia restante " + defensor.getEnergiaAtual());
                                    }
                                }
                            }
                        }
                    }
                    break;

                case 5:

                    if (quantidadeRobos == 0) {
                        System.out.println("Nenhum robo cadastrado!");
                        break;
                    }

                    System.out.print("Informe o codigo do robo que deseja recuperar: ");
                    int codigoRecuperar = s.nextInt();

                    int encontrouRecuperar = 0;

                    for (robo r : robos) {
                        if (r.getCodigo() == codigoRecuperar) {
                            r.recuperarEnergia(30);
                            System.out.println("Energia recuperada com sucesso!");
                            System.out.println("Energia atual: " + r.getEnergiaAtual());
                            encontrouRecuperar = 1;
                        }
                    }

                    if (encontrouRecuperar == 0) {
                        System.out.println("Codigo nao encontrado!");
                    }
                    break;

                case 6:

                    ArrayList<robo> participantes = new ArrayList<>();
                    int quantidadeDisponiveis = 0;

                    for (robo r : robos) {
                        if (r.getEnergiaAtual() >= 30) {
                            participantes.add(r);
                            quantidadeDisponiveis++;
                        }
                    }

                    if (quantidadeDisponiveis < 2) {
                        System.out.println("Nao existem robos suficientes!");
                        break;
                    }
                    break;

                case 8:

                    if (quantidadeRobos == 0) {
                        System.out.println("Nenhum robo cadastrado!");
                    break;
                    }

                    System.out.print("Informe o codigo do robo que deseja excluir: ");
                    int codigoExcluir = s.nextInt();

                    int encontrouExcluir = 0;
                    robo roboRemover = new roboEquilibrado(0, "", 0, 0, 0, 0, 0, 0);

                    for (robo r : robos) {
                    if (r.getCodigo() == codigoExcluir) {
                    roboRemover = r;
                    encontrouExcluir = 1;
                    }
                }           

                    if (encontrouExcluir == 0) {
                        System.out.println("Codigo nao encontrado!");
                    } else {
                    robos.remove(roboRemover);
                    quantidadeRobos--;
                
                    try {
                    dao.remover(codigoExcluir);
                    } catch (Exception e) {}
                    System.out.println("Robo excluido com sucesso!");
                    }
                    break;

            } // SWITCH

        } while (option != 0);

    } // static

} // class