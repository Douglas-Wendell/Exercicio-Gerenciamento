public non-sealed class Vendedor extends Colaborador {

  private int quantidadeVendas;

  public Vendedor(String nome, String email, String senha, boolean admin, int quantidadeVendas) {
    super(nome, email, senha, admin == false);
    setQuantidadeVendas(quantidadeVendas);
  }

  public int getQuantidadeVendas() {
    return quantidadeVendas;
  }

  public void setQuantidadeVendas(int quantidadeVendas) {
    this.quantidadeVendas = quantidadeVendas;
  }

  @Override
  public String getNome() {
    String nomeVendedor = super.getNome();
    return nomeVendedor;
  }

  @Override
  public String getEmail() {
    String emailVendedor = super.getEmail();
    return emailVendedor;
  }

  @Override
  public String getSenha() {
    String senhaVendedor = super.getSenha();
    return senhaVendedor;
  }

  public void realizarVenda() {
    quantidadeVendas++;
  }

  public String consultarVendas() {
    String vendas = super.consultarVendas();
    return vendas;
  }

  @Override
  public String login(String email, String senha) {
    String loginVendedor = super.login(email, senha);
    return loginVendedor;
  }

  @Override
  public String logout() {
    String logoutVendedor = super.logout();
    return logoutVendedor;
  }

  @Override
  public String alterarSenha(String senhaAntiga, String novaSenha) {
    String alterarSenhaVendedor = super.alterarSenha(senhaAntiga, novaSenha);
    return alterarSenhaVendedor;
  }

  @Override
  public String alterarDados(String novoNome, String novoEmail, boolean novoAdmin) {
    String alterarDadosVendedor = super.alterarDados(novoNome, novoEmail, novoAdmin);
    return alterarDadosVendedor;
  }

}
