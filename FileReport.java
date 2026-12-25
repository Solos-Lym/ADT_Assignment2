/*
	Name: Solos Lymkhanakhom 
	Student ID: 690755911
	Assignment: Tutorial 2 Abstract Data
	“I wrote this code myself and did not use generative AI to produce any part of it.”
*/

import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Arrays;
import java.util.Vector;
import java.util.StringTokenizer; 


public class FileReport{

	public static void main (String[] args)
	throws FileNotFoundException{

		// Start measure time 
		double start = System.nanoTime();

		// Input of files 
		File txt = new File(args[0]); 
		Scanner text = new Scanner(txt);

		// Know the file name 
		String filename = txt.getName();

		// Keep the text for being reuseable 
		text.useDelimiter("\\A"); 

		String t = "";

		if(text.hasNext()){
			t = text.next();
		}

		text.close();		// Close the scanner >> all text 


		// Count character (Include whitespace + newline)
		Scanner c = new Scanner(t);
		int charcount = countChar(c); 

		// Count Lines 
		Scanner l = new Scanner(t);
		int linecount = countLine(l);

		// Count Token
		Scanner w = new Scanner(t);
		int tokencount = countToken(w);

		// Search longest token 
		Scanner longtoken = new Scanner(t);
		String longestword = longestToken(longtoken); 
		int longestwordsize = longestword.length();

		// Calculate avergae token length 
		Scanner s = new Scanner(t);
		int sumwordsize = sumLength(s);
		double avgwordsize = (double) sumwordsize / tokencount; 

		// Count palindrome 
		Scanner p = new Scanner(t);
		int palcount = countPalindrome(p);


		// Count emoticon
		Scanner emo = new Scanner(t);
		int emojicount = countEmoticon(emo);

		// Measure elapse time 
		double stop = System.nanoTime(); 
		double time = (stop - start) / 1000000000;


		// Print the table report   
		Print(filename, charcount, palcount, tokencount, emojicount, linecount, longestword, longestwordsize, avgwordsize, time);
	}

	// Method for character count 
	public static int countChar(Scanner t){
		int charcount = 0;
		t.useDelimiter("");				// useDelimeter "" = seperate by next character (not whitespace)

		while(t.hasNext()){
			t.next(); 
			charcount ++; 
		}

		return charcount; 
	}

	// Method for line count 
	public static int countLine(Scanner t){
		int linecount = 0;

		while(t.hasNextLine()){
			t.nextLine();
			linecount ++;
		}

		return linecount; 

	}

	//Method for token count  
	public static int countToken(Scanner t){
		int tokencount = 0 ;

		while(t.hasNextLine()){
			String line = t.nextLine(); 
			StringTokenizer words = new StringTokenizer(line, " ");
			tokencount =  tokencount + words.countTokens(); 
		}

		return tokencount;

	}


	// Method to find longest word 
	public static String longestToken(Scanner lw){
		Vector <String> wordset = new Vector<>();
		int max = 0 ; 
		String longesttypo= "";
		
		while(lw.hasNextLine()){

			String line = lw.nextLine();
			StringTokenizer words = new StringTokenizer(line, " ");

			while(words.hasMoreTokens()){

				String typo = words.nextToken();
				wordset.add(typo);
			}

		}

		for (int i = 0; i < wordset.size(); i++){

			if (wordset.get(i).length() > max){
				max = wordset.get(i).length();
				longesttypo = wordset.get(i); 
			}

		}
		
		return longesttypo;
	}

	// Method to sum every token length
	public static int sumLength(Scanner wl){

		int sum = 0;

		while(wl.hasNextLine()){

			String line = wl.nextLine();
			StringTokenizer words = new StringTokenizer(line, " ");

			while(words.hasMoreTokens()){

				String typo = words.nextToken();
				sum = sum + typo.length();
			}
		}
		return sum;
	} 


	// Method for palindrome count 

	public static int countPalindrome(Scanner p){

		int palindrome = 0; 

		while (p.hasNextLine()){

			String line = p.nextLine();
			StringTokenizer words = new StringTokenizer(line, " ");

			while(words.hasMoreTokens()){

				String typo = words.nextToken();
				
				typo = typo.toLowerCase();

				String vocab = ""; 

				for (int i =0; i < typo.length(); i ++){

					if (Character.isLetter(typo.charAt(i))){
						
						vocab = vocab + typo.charAt(i);

					}	

				}

				if (vocab.length() >1 && isPalindrome(vocab)){

					palindrome ++; 

				}
				
			}
		}

		return palindrome; 
	}

	// Method for check palindrome (Recursive)
	public static boolean isPalindrome(String x){

		// base case 
		if (x.length()<=1){		// keep for word with odd characters
			return true;
		}

		else if(x.charAt(0) != x.charAt(x.length()-1)){
			return false;
		} 

		// general case (loop until reach base case or return True)
		else {
			String middle = x.substring(1,x.length()-1);
			return isPalindrome(middle);
		} 
	}

		

	// Method for emoticon count in the list of array
	public static int countEmoticon(Scanner e){
		String[] emoticons = {":)",":(",":-)",":-(",":D",":p",":/","<3"}; 
		
		int emoticoncount = 0;

		while (e.hasNextLine()){

			String line = e.nextLine();
			StringTokenizer words = new StringTokenizer(line, " ");

			while(words.hasMoreTokens()){

				String typo = words.nextToken();

				if(Arrays.asList(emoticons).contains(typo)){

					emoticoncount ++;
				} 
			}
		}
		
		return emoticoncount;

	}

	// Method for print outcome
	public static void Print(String file, int character, int palindrome, int token, 
		int emoji, int line, String longToken, 
		int longsize, double avgsize, double time){

		System.out.printf("+ %s + %s +%n", "-".repeat(22), "-".repeat(32));
		System.out.printf("| %-20s | %30s |%n", "Measure", "Result");
		System.out.printf("+ %s + %s +%n", "-".repeat(22), "-".repeat(32));
		System.out.printf("| %-20s | %30s |%n", "File", file );
		System.out.printf("| %-20s | %30s |%n", "Character", character);
		System.out.printf("| %-20s | %30s |%n", "Palindromes", palindrome );
		System.out.printf("| %-20s | %30s |%n", "Tokens", token );
		System.out.printf("| %-20s | %30s |%n", "Emoticons", emoji );
		System.out.printf("| %-20s | %30s |%n", "New lines", line );
		System.out.printf("| %-20s | %30s |%n", "Longest token", longToken);
		System.out.printf("| %-20s | %30s |%n", "Longest token size", longsize );
		System.out.printf("| %-20s | %30.2f |%n", "Average token size", avgsize );		
		System.out.printf("| %-20s | %30.3f |%n", "Elapsed time (s)", time );
		System.out.printf("+ %s +%s +%n", "-".repeat(22), "-".repeat(32));
		System.out.println("Program terminated properly!");

	}

}