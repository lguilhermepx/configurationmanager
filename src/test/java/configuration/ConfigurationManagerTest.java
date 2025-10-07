package configuration;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ConfigurationManagerTest {

    @Test
    void deveRetornarSempreAMesmaInstancia() {
        // Pega a instância duas vezes
        ConfigurationManager instance1 = ConfigurationManager.getInstance();
        ConfigurationManager instance2 = ConfigurationManager.getInstance();

        // Verifica se as duas variáveis de referência apontam para o mesmo objeto em memória.
        assertEquals(instance1, instance2);
    }

    @Test
    void deveManterOEstadoGlobalmente() {
        // Pega a instância e altera um valor
        ConfigurationManager config = ConfigurationManager.getInstance();
        config.setAppName("App de Teste");

        // Pega a instância novamente em outra variável
        ConfigurationManager configNovaReferencia = ConfigurationManager.getInstance();

        // Verifica se a alteração feita na primeira referência é visível na segunda
        assertEquals("App de Teste", configNovaReferencia.getAppName());
    }
}