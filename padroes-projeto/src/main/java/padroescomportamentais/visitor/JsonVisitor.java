package padroescomportamentais.visitor;

public class JsonVisitor implements Visitor{
    public String exibir(Pessoa pessoa) {
        return pessoa.aceitar(this);
    }


    @Override
    public String exibirAluno(Aluno aluno) {
        return "{"
                + "\"tipo\":\"Aluno\","
                + "\"nome\":\"" + aluno.getNome() + "\","
                + "\"matricula\":\"" + aluno.getMatricula() + "\","
                + "\"curso\":\"" + aluno.getNomeCurso() + "\""
                + "}";
    }

    @Override
    public String exibirProfessor(Professor professor) {
        return "{"
                + "\"tipo\":\"Professor\","
                + "\"nome\":\"" + professor.getNome() + "\","
                + "\"matricula\":\"" + professor.getMatricula() + "\""
                + "}";
    }

    @Override
    public String exibirFuncionario(Funcionario funcionario) {
        return "{"
                + "\"tipo\":\"Funcionario\","
                + "\"nome\":\"" + funcionario.getNome() + "\","
                + "\"salario\":\"" + funcionario.getSalario() + "\""
                + "}";
    }
}
