public class Main {
    public static void main(String[] args) {

        Middleware auth = new AuthMiddleware();
        Middleware permissao = new PermissaoMiddleware();
        Middleware validacao = new ValidacaoMiddleware();
        Middleware log = new LogMiddleware();
        Middleware controller = new ControllerMiddleware();

        auth.setProximo(permissao);
        permissao.setProximo(validacao);
        validacao.setProximo(log);
        log.setProximo(controller);


        System.out.println("=== CENÁRIO 1 ===");
        Requisicao r1 = new Requisicao("admin", "valido", "ADMIN", true);
        auth.processar(r1);

        System.out.println("\n=== CENÁRIO 2 ===");
        Requisicao r2 = new Requisicao("admin", "invalido", "ADMIN", true);
        auth.processar(r2);

        System.out.println("\n=== CENÁRIO 3 ===");
        Requisicao r3 = new Requisicao("user", "valido", "USER", true);
        auth.processar(r3);

        System.out.println("\n=== CENÁRIO 4 ===");
        Requisicao r4 = new Requisicao("admin", "valido", "ADMIN", false);
        auth.processar(r4);
    }
}