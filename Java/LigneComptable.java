

package comptegui;
import java.io.*;
public class LigneComptable implements Serializable {
	private double valeur;
	private String motif;
	private String mode;

	public LigneComptable(double nval, String nmot, String nmod) {     
		motif = nmot;
	    	mode = nmod;
   	        valeur = nval;
	}
        public void  afficher() {     
                System.out.println("----------------- " );
		System.out.println("valeur : " + valeur );
		System.out.println(" motif " + motif);	
		System.out.println("mode : " + mode);
	}
        public double getValeur(){
            return valeur;
        }
       public String getMotif(){
            return motif;
        }
        public String getMode(){
            return mode;
        }
        
}

