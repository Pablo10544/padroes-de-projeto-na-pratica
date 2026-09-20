package test;

import main.Logger;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class LoggerTest
{
    Logger logger;
    @BeforeEach
    public void createLogger(){
         logger = Logger.getInstance();
         logger.LimparLogs();
    }
    @Test
    public void somarUmNosErros(){
        logger.LogarErro("erro");
        assertEquals(logger.getQuantidadeErros(),1);
    }
    @Test
    public void guardarErro(){
        logger.LogarErro("erro");
        assertEquals("erro\n",logger.getLogErros());
    }
    @Test
    public void somarUmNosAviso(){
        logger.LogarAviso("aviso");
        assertEquals(logger.getQuantidadeAvisos(),1);
    }
    @Test
    public void guardarAviso(){
        logger.LogarAviso("aviso");
        assertEquals("aviso\n",logger.getLogAvisos());
    }
    @Test
    public void LimparLogs(){
        logger.LogarAviso("aviso");
        logger.LimparLogs();
        assertEquals(0,logger.getQuantidadeAvisos());
    }

}
