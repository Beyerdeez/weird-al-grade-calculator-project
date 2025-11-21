package c.austris;
import java.text.DecimalFormat;

import javax.swing.JOptionPane;

public class WindowTest {
	static int numberValid(String m, int d, int min, int max) {
		String in;
		int n;
		while(true) {
			in = (String)JOptionPane.showInputDialog(null, m, 
			"Datu ievade", JOptionPane.INFORMATION_MESSAGE, null, null, d);
			
			if(in == null)
				return -1;
			
			try {
				n = Integer.parseInt(in);
				if(n < min || n > max) {
					JOptionPane.showMessageDialog(null,
					"Netika ievadīts korekta intervāla vērtība!", 
					"Nekorekti dati", JOptionPane.WARNING_MESSAGE);
					continue;
				}
				
				return n;
			} catch(NumberFormatException e) {
				JOptionPane.showMessageDialog(null,
				"Netika ievadīts skaitlis!", "Nekorekti dati!", 
				JOptionPane.ERROR_MESSAGE);
			}
		}
	}
	static String stringValid(String m, String d) {
		String str;
		do {
			str = JOptionPane.showInputDialog(m, d);
		} while(str == null || !str.matches("^[\\p{L} ]+$"));
		return str;
	}
	static String[] critInput(String[] crit) {
		for(int i=0; i<crit.length; i++) {
			crit[i] = 
			stringValid("Enter Criteria"+(i+1)+". ", "Test");
		}
		return crit;
	}
	
	static int[] critWeight(String[] crit, int[] critW) {
		int maxW = 100, left, minL;
		for (int i=0; i<crit.length; i++) {
			do {
				left = crit.length - (i+1);
				minL = left * 5;
				critW[i] = numberValid("Criteria "+crit[i]+". weight. (Max: "+(maxW - minL)+")", (maxW - minL), 5, (maxW - minL));
				if(critW[i] == -1)
					continue;
			} while(critW[i] < 5 || critW[i] > maxW || (i < crit.length-1 && (maxW - critW[i]) < minL) || (i == crit.length-1 && (maxW - critW[i]) != 0));
			
			maxW -= critW[i];
		}
		return critW;
	}
	static int[][] gradeInput(String[] stud, String[] crit, int[][] critG) {
		for(int i=0; i<critG.length; i++) {
			for (int j=0; j<critG[i].length; j++) {
				critG[i][j] = numberValid("Enter student "+stud[i]+" earned grade for the criteria"+crit[i], 5, 1, 10);
			}
		}
		return critG;
	}
	static double[] calcGrade(String[] stud, int[]critW, int[][]critG, double[]finalG) {
		double g;
		for(int i=0; i<stud.length; i++) {
			g = 0;
			for(int j=0; j<critW.length; j++) {
				g += ((double)critW[j]/100)*critG[i][j];
			}
			finalG[i] = g;
		}
		JOptionPane.showMessageDialog(null, "Final grades have been calculated!", "Message", JOptionPane.INFORMATION_MESSAGE);
		return finalG;
	}
	static void showGrades(String[]stud, String[]crit, int[]critW, int[][]critG, double[]finalG) {
		DecimalFormat df = new DecimalFormat("0.#");
		String str = "";
		for(int i=0; i<stud.length; i++) {
			for(int j=0; j<crit.length; j++) {
				str +="Studenta "+stud[i]+
				" vērtējums par kritēriju "+crit[j]+" ir "+critG[i][j]+
				", kura svars ir "+critW[j];
			}
			str +="Semestra vērtējums: "+df.format(finalG[i])+"balles"+
			"\n+++++++++++++++++++++++++++++++++++++++++++++++++++\n";
			JOptionPane.showMessageDialog(null, str);
		}
	}
	public static void main(String[] args) {
		String c;
		int studC=0;
		int critC=0;
		String[] stud = null;
		String[] crit = null;
		int[] critW = null;
		int[][] critG = null;
		double[] finalG = null;
		int studInput;
		
		do {
			c = JOptionPane.showInputDialog(null, "1 -Student Entry\n"
			+ "2 -Criteria and their weight entry\n"
			+ "3 -Criteria grade entry\n"
			+ "4 -Final grade Calculation\n"
			+ "5 -Show Final Grades\n"
			+ "6 -Sort After grades\n"
			+ "7 -Save to File\n"
			+ "8 -Load grade file.\n"
			+ "x -Kill Program", "Calculator Menu", 
			JOptionPane.INFORMATION_MESSAGE);
			
			if(c == null)
				c = "x";
			
			c = c.toLowerCase();
			
			switch(c) {
				case "1":
					studC = numberValid(
					"Cik studentiem aprēķināsi gala vērtējumu?", 10, 1, 99);
					
					if(studC == -1)
						break;
					
					stud = new String[studC];
					stud = studInput(stud);
					break;
				case "2":
					critC = numberValid("How much Criteria?", 3, 1, 20);
					if (critC == -1)
						break;
					crit = new String[critC];
					critW = new int[critC];
					
					crit = critInput(crit);
					critW = critWeight(crit, critW);
					break;
				case "3":
					if(studC == 0 || critC == 0)
						JOptionPane.showMessageDialog(null, "First add students and criteria!", "Warning", JOptionPane.WARNING_MESSAGE);
					
					else {
						critG = new int[studC][critC];
						critG = gradeInput(stud, crit, critG);
						break;
					}
				case "4":
					if(studC == 0 || critC == 0)
						JOptionPane.showMessageDialog(null, "First add students and criteria!", "Warning", JOptionPane.WARNING_MESSAGE);
					
					else {
						finalG = new double[studC];
						finalG = calcGrade(stud, critW, critG, finalG);
						break;
					}
			case "5": 
				if(finalG == null) {
					JOptionPane.showMessageDialog(null, "First calculate the grades!", "Warning", JOptionPane.WARNING_MESSAGE);
				}else {
					showGrades(stud, crit, critW, critG, finalG);
				}
				break;
			}
		} while(!c.equals("x"));

	}

	private static String[] studInput(String[] stud) {
			for(int i=0; i<stud.length; i++) {
				stud[i] = stringValid("Enter "+(i+1)+". student's name.", "Jonathan");
				
			}
		return stud;
	}
}