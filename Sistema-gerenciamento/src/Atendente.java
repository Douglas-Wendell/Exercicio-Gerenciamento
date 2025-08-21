public non-sealed class Atendente extends Colaborador {

  private double valorEmCaixa;

  public Atendente(String nome, String email, String senha, boolean admin, double valorEmCaixa) {
    super(nome, email, senha, admin == false);
    setValorEmCaixa(valorEmCaixa);
  }

  public double getValorEmCaixa() {
    return valorEmCaixa;
  }

  public void setValorEmCaixa(double valorEmCaixa) {
    this.valorEmCaixa = valorEmCaixa;
  }

  @Override
  public String getNome() {
    String nomeAtendente = super.getNome();
    return nomeAtendente;
  }

  @Override
  public String getEmail() {
    String emailAtendente = super.getEmail();
    return emailAtendente;
  }

  @Override
  public String getSenha() {
    String senhaAtendente = super.getSenha();
    return senhaAtendente;
  }

  public void receberPagamento(double valor) {
    valorEmCaixa += valor;
  }

  public void fecharCaixa() {
    System.out.println("Caixa fechado com sucesso! Valor total: " + valorEmCaixa);
    valorEmCaixa = 0;
  }

  @Override
  public String login(String email, String senha) {
    String loginAtendente = super.login(email, senha);
    return loginAtendente;
  }

  @Override
  public String logout() {
    String logoutAtendente = super.logout();
    return logoutAtendente;
  }

  @Override
  public String alterarSenha(String senhaAntiga, String novaSenha) {
    String alterarSenhaAtendente = super.alterarSenha(senhaAntiga, novaSenha);
    return alterarSenhaAtendente;
  }

  @Override
  public String alterarDados(String novoNome, String novoEmail, boolean novoAdmin) {
    String alterarDadosAtendente = super.alterarDados(novoNome, novoEmail, novoAdmin);
    return alterarDadosAtendente;
  }

}
