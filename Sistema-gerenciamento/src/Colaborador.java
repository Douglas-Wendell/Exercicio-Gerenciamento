public sealed class Colaborador permits Atendente, Vendedor, Gerente {
  private String nome;

  private String email;

  private String senha;

  private boolean admin;

  public Colaborador(String nome, String email, String senha, boolean admin) {
    this.nome = nome;
    this.email = email;
    this.senha = senha;
    this.admin = admin;
  }

  public Colaborador() {
  
  }

  public String getNome() {
    return nome;
  }

  public void setNome(String nome) {
    this.nome = nome;
  }

  public String getEmail() {
    return email;
  }

  public void setEmail(String email) {
    this.email = email;
  }

  public String getSenha() {
    return senha;
  }

  public void setSenha(String senha) {
    this.senha = senha;
  }

  public boolean isAdmin() {
    return admin;
  }

  public String consultarVendas() {
    return "Consultando vendas...";
  }

  public String login(String email, String senha) {
    if (this.email.equals(email) && this.senha.equals(senha)) {
      return "Login realizado com sucesso!";
    } else {
      return "Email ou senha incorretos.";
    }
  }

  public String logout() {
    return "Logout realizado com sucesso!";
  }

  public String alterarSenha(String senhaAntiga, String novaSenha) {
    if (this.senha.equals(senhaAntiga)) {
      this.senha = novaSenha;
      return "Senha alterada com sucesso!";
    } else {
      return "Senha antiga incorreta.";
    }
  }

  public String alterarDados(String novoNome, String novoEmail, boolean novoAdmin) {
    this.nome = novoNome;
    this.email = novoEmail;
    this.admin = novoAdmin;
    return "Dados alterados com sucesso!";
  }
}
