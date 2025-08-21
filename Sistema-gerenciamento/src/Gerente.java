public non-sealed class Gerente extends Colaborador {

  public Gerente(String nome, String email, String senha, boolean admin) {
    super(nome, email, senha, admin == true);
  }

  @Override
  public String getNome() {
    String nomeGerente = super.getNome();
    return nomeGerente;
  }

  @Override
  public String getEmail() {
    String emailGerente = super.getEmail();
    return emailGerente;
  }

  @Override
  public String getSenha() {
    String senhaGerente = super.getSenha();
    return senhaGerente;
  }

  public String consultarVendas() {
    String vendas = super.consultarVendas();
    return vendas;
  }

  public String gerarRelatorio() {
    return "Relatório gerado com sucesso!";
  }

  @Override
  public String login(String email, String senha) {
    String loginGerente = super.login(email, senha);
    return loginGerente;
  }

  @Override
  public String logout() {
    String logoutGerente = super.logout();
    return logoutGerente;
  }

  @Override
  public String alterarSenha(String senhaAntiga, String novaSenha) {
    String alterarSenhaGerente = super.alterarSenha(senhaAntiga, novaSenha);
    return alterarSenhaGerente;
  }

  @Override
  public String alterarDados(String novoNome, String novoEmail, boolean novoAdmin) {
    String alterarDadosGerente = super.alterarDados(novoNome, novoEmail, novoAdmin);
    return alterarDadosGerente;
  }

}
