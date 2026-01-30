package util;

public class ValidadroCPF {
	
	

	    public static boolean validar(String cpf) {
	        return cpf != null && cpf.length() >= 11;
	    }
}
