public enum TipoAmeaca {

    SQL_INJECTION("Injeção de SQL Detectada", "CRÍTICO"),
    BRUTE_FORCE("Tentativa de Força Bruta", "ALTO"),
    PATH_TRAVERSAL("Acesso Indevido a Diretório", "CRÍTICO");

    private final String descricao;
    private final String prioridade;

    TipoAmeaca(String descricao, String prioridade) {
        this.descricao = descricao;
        this.prioridade = prioridade;
    }

    public String getDescricao() {
        return descricao;
    }

    public String getPrioridade() {
        return prioridade;
    }
}
