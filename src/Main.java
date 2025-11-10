// Classe principal (Main)
public class Main {
    public static void main(String[] args) {
        // 1. Criar um objeto Aluno
        Aluno aluno1 = new Aluno("Maria", 20, "Sistemas de Informação");

        // 2. Chamar o método matricular()
        aluno1.matricular();

        // 3. Cadastrar as notas
        aluno1.cadastrarNotas(8.5, 7.0);

        // 4. Exibir as informações
        aluno1.exibirInformacoes();

        // 5. Mostrar a média e verificar aprovação
        System.out.println("Média: " + aluno1.calcularMedia());
        aluno1.verificarAprovacao();

        // 6. Cancelar a matrícula e testar novamente o comportamento
        aluno1.cancelarMatricula();
        // Teste: tentar cancelar novamente (deve mostrar aviso)
        aluno1.cancelarMatricula();
        // Teste: tentar matricular novamente (deve funcionar)
        aluno1.matricular();
    }
}
