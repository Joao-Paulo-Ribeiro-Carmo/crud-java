package TestesAtendente;

import Persistencia.AtendenteDAO;

public class AtendenteGrava {

    public static void main(String[] args) throws Exception {

        System.out.println(AtendenteDAO.grava(6, "Nubi"));
    }

}
