package TesteConexao;

import java.sql.SQLException;
import Persistencia.GerenteDeConexao;

public class TestaGerenteDeConexao {
    public static void main(String[] args) throws ClassNotFoundException, SQLException {

        System.out.println(GerenteDeConexao.getConnection());
    }

}