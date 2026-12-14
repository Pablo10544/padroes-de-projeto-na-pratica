package main;

public class Logger {
    private Logger(){}
    private static Logger instance = null;
    private int quantidadeErros;

    private String logErros="";
    private String logAvisos="";
    private int quantidadeAvisos;

    public static Logger getInstance(){
        if(instance==null){
            instance= new Logger();
        }
        return instance;
    }

    public int getQuantidadeErros() {
        return quantidadeErros;
    }

    public int getQuantidadeAvisos() {
        return quantidadeAvisos;
    }
    public String getLogErros() {
        return logErros;
    }

    public String getLogAvisos() {
        return logAvisos;
    }

    public void LimparLogs(){
        quantidadeErros=0;
        quantidadeAvisos=0;
        logErros="";
        logAvisos="";

    }
    public void LogarErro(String mensagem){
            logErros+=mensagem+"\n";
            quantidadeErros++;
    }
    public void LogarAviso(String mensagem){
        logAvisos+=mensagem+"\n";
        quantidadeAvisos++;
    }




}
