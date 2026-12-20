package exercicio01_contas.classes;

public class Usuario {
    private String nome;
    private String email;
    private String perfil;
    private boolean ativo;

    public Usuario(String nome, String email, String perfil) {
        this.nome = nome;
        this.email = email;
        this.perfil = perfil;
        this.ativo = true;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public String promoverPara(String novoPerfil) {
        if (!ativo) {
            return "Não foi possível promover: usuário inativo";
        }

        if (!"ADMIN".equals(novoPerfil) && !"OPERADOR".equals(novoPerfil) && !"LEITURA".equals(novoPerfil)) {
            return "Não foi possível promover: perfil inválido";
        }

        this.perfil = novoPerfil;
        return "Perfil alterado com sucesso para " + novoPerfil;
    }

    public void desativar() {
        this.ativo = false;
    }

    public boolean podeExecutarEscrita() {
        if (ativo && ("ADMIN".equals(perfil) || "OPERADOR".equals(perfil))) {
            return true;
        }
        return false;
    }
}
