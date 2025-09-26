import java.lang.*;
import java.util.*;

//Ques 1 : Reverse a given String
class ReverseString{
	public static void main(String args[]){
		String str = "Containerization";
		String reverse = "";
		//Method-1
		char ch[] = str.toCharArray();
		for(int i = ch.length-1 ; i>=0 ; i--){
			reverse = reverse + reverse.valueOf(ch[i]);
		}
		System.out.println(str);
		System.out.println("============Reverse============");
		System.out.println(reverse);
		
		//Method-2
		StringBuilder sb = new StringBuilder(str);
		String reverseWord = sb.reverse().toString();
		System.out.println(reverseWord);
		
		//Method-3
		int length = ch.length;
		for(int i = 0; i < (ch.length-1) ; i++){
			char temp = ch[i];
			ch[i] = ch[length-1-i];
			ch[length -1 -i] = temp;
		}
		System.out.println(new String(ch));
		
		//Method-4 from Stream API
	}
}	
	
//Reversing a word using java8
@FunctionalInterface
interface I{
	public void reverseWord(String word);
}

class Reverse{
	public Reverse(String word){
		StringBuilder sb = new StringBuilder(word);
		String str = sb.reverse().toString();
		System.out.println(str);
	}
	
	public static void main(String args[]){
		I i = Reverse::new;
		i.reverseWord("Sudeep");
		
	}
	
	/*
	public static void main(String args[]){
		I i = (word) -> {
			StringBuilder sb = new StringBuilder(word);
			String str = sb.reverse().toString();
			return str;
		};
		String rev = i.reverseWord("Sudeep");
		System.out.println(rev);
	}
	*/
}

//Ques 2 : Reverse the words in a sentence of a String at the same place
@FunctionalInterface
interface ReverseSentence{
	public String reverseSentence(String sentence);
}

class ReversingSentence{
	public static String reverseSentenceImpl(String sentence){
		String words[] = sentence.split(" ");
		String res = "";
		String result = "";
		for(String word : words){
			char ch[] = word.toCharArray();
			int length = ch.length;
			for(int i = 0; i < (ch.length/2) ; i++){
				char temp = ch[i];
				ch[i] = ch[length-1-i];
				ch[length-1-i] = temp;
			}
			res = new String(ch);
			result = result + res + " ";
		}
		return result;
	}
	
	public static void main(String args[]){
		ReverseSentence rs = ReversingSentence::reverseSentenceImpl;
		String rev = rs.reverseSentence("My name is Sudeep");	
		System.out.println(rev);
	}
}

class Revision{
	public static void main(String args[]){
		String text = "My name is Sudeep";
		String words[] = text.split(" "); 
		String result = "";
		for(String word : words){
			String rev = "";
			char ch[] = word.toCharArray();
			for(int i = ch.length-1; i >= 0; i--){
				rev = rev + ch[i];
			}
			result = result + rev + " ";
		}
		System.out.println(result);
	}
}


//Ques3 : Reversing the sentence 
interface I2{
	public String reverseSentence(String sentence);
}

class ReverseWholeSentence{
	public String reverseSentenceImpl(String sentence){
		String words[] = sentence.split(" ");
		String revSen = "";
		for(int i=words.length-1; i >= 0; i--){
			revSen = revSen + words[i] + " ";
		}
		System.out.println(revSen);
		return revSen;
	}
	
	public static void main(String args[]){
		ReverseWholeSentence res = new ReverseWholeSentence();
		I2 i2 = res::reverseSentenceImpl;
		String str = i2.reverseSentence("Ram is a good boy");
		System.out.println(str);
	}
}

//Ques4 : Reverse every charcter of the String 
interface I3{
	public void reverseEveryCharacter(String sentence);
}

class ReverseEveryCharacter{
	public ReverseEveryCharacter(String sentence){
		char ch[] = sentence.toCharArray();
		String rev = "";
		for(int i = ch.length-1; i >= 0; i--){
			rev = rev + String.valueOf(ch[i]);
		}
		System.out.println(rev);
	}
	
	public static void main(String args[]){
		I3 i3 = ReverseEveryCharacter::new;
		i3.reverseEveryCharacter("My name is Sudeep");
	}
}

//Ques 5 : Separate consonants and vowels from a given String
interface I4{
	public void separateVowelsAndConsonants(String word);
}

class Separation{
	public Separation(String word){
		String vowels = "";
		String consonants = "";
		char ch[] = word.toCharArray();
		for(char c : ch){
			if(c == 'a' || c == 'e' || c == 'i' || c == 'o' || c =='u'){
				vowels = vowels+String.valueOf(c)+ " ";
			}else{
				consonants = consonants + String.valueOf(c)+ " ";
			}
		}
		System.out.println(vowels);
		System.out.println(consonants);
	}		
	
	public static void main(String args[]){
		I4 i4 = Separation::new;
		i4.separateVowelsAndConsonants("containerization");
	}
}

//Ques 5 : Separate consonants and vowels from a given String. Write consonants first then vowels.
class SaparateConsonantsAndVowels{
	public static void main(String args[]){
		String str = "bwmaefutgzsmngbfwieuqroamccvaizf";
		String vowels = "";
		String consonants = "";
		char ch[] = str.toCharArray();
		for(char c : ch){
			//if(c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u'){   -> Old Common Approach
			if("aeiou".indexOf(c) != -1){
				vowels = vowels + String.valueOf(c);
			}else{
				consonants = consonants + String.valueOf(c);
			}
		}
		String res = consonants+vowels;
		System.out.println(str);
		System.out.println(res);
	}
}

//Ques 6 : Rotate a String by Specified places
class RotateTheString{
	public static void rotateTheStringByPlace(String str, int place){
		char ch[] = str.toCharArray();
		for(int i = 0; i < place; i++){
			
		}
		
	}
	
	public static void main (String args[]){
		
	}
}


//Ques 8 : Write a program to check vowels in a String
class CheckVowel{
	public static void main(String args[]){
		String str = "containerization";
		if(str.matches(".*[aeiou].*")){
			System.out.println("Test consist of vowels");
		}else{
			System.out.println("Test doesn't consist of vowels");
		}
	}
}

//Ques 9 : Check if the String is palindrome
class CheckPalindrome{
	public static void main(String args[]){
		String word = "Madam";
		String rev = "";
		char ch[] = word.toCharArray();
		for(int i = ch.length -1; i>=0; i--){
			rev = rev + String.valueOf(ch[i]);
		}
		if(word.equalsIgnoreCase(rev)){
			System.out.println("Palindrome");
		}else{
			System.out.println("Not Palindrome");
		}
	}
}



//Ques 10 : Remove white spaces b/w the words
class RemoveSpaces{
	public static void main(String args[]){
		String text = "Ram is a good boy, he stood first in class.";
		String words[] = text.split(" ");
		String res = "";
		for(String word : words){
			res = res + word;
		}
		System.out.println(res);
	}
}


//Ques 11 : Remove leading and trailing white spaces in a String.
class RemovingSpace{
	public static void main(String args[]){
		String text = "     Sudeep Banerjee        ";
		text = text.strip();
		text = text.trim();
		System.out.println(text);
		System.out.println(text.concat(":)"));
	}
}

//Ques 12 : Count Vowels and Consonants in a given String.
class CountVowelsAndConsonants{
	public static void main(String args[]){
		String text = "adusyosgmhsdfuywodslsia";
		char ch[] = text.toCharArray();
		int vowels = 0;
		int consonants = 0;
		for(char c : ch){
			if("aeiou".indexOf(c) != -1){
				vowels++;
			}else{
				consonants++;
			}
		}
		System.out.println("Vowels : "+vowels);
		System.out.println("Consonants : "+consonants);
	}
}

//Ques 13 : Remove duplicate characters in a String
interface I5{
	public String removeDuplicates(String text);
}
class RemoveDuplicate{
	public static String removeDuplicatesImpl(String text){
		char ch[] = text.toCharArray();
		//Set<Character> set = new HashSet<>(); //Will save the characters based on hashcode
		Set<Character> set = new LinkedHashSet<>();
		for(char c : ch){
			set.add(c);
		}
		String res = "";
		for(char c : set){
			res = res+String.valueOf(c);
		}
		return res;
	}
	
	public static void main(String args[]){
		I5 i5 = RemoveDuplicate::removeDuplicatesImpl;
		String res = i5.removeDuplicates("bgahdocbnmadtyuuidak");
		System.out.println(res);
	}
}

//Ques 14 : Separate numbers from String
class SeparateNumberAndString{
	public static void main(String args[]){
		String word = "jasdfiyq86239dnsadol";
		String res = word.replaceAll("\\P{L}", "");
		System.out.println(res);
	}
}


//Ques 15 : Sorting the alphabets of a String removing Duplicates
class SortingStrings{
	public static void main(String args[]){
		String word = "jasdfiyqdnsadol";
		char ch[] = word.toCharArray();
		Set<Character> set = new TreeSet<>();
		for(char c : ch){
			set.add(c);
		}
		String res = "";
		for(char c :  set){
			res = res + String.valueOf(c);
		}
		System.out.println(res);
	}
}


//Ques 16 : Sorting the alphabets of a String without removing Duplicates
class SortingAlphabetsWithoutRemovingDuplicates{
	public static void main(String args[]){
		String word = "hhjjkklliirraaddvvssbbwwllppzz";
		char ch[] = word.toCharArray();
		Set<Character> set = new HashSet<>();
		for(char c : ch){
			set.add(c);
		}
		String res = "";
		for(char c : set){
			res = res + String.valueOf(c);
		}
		System.out.println(res);
	}
}


//Ques 17 : Convert first letter of every word to capital.
class FirstLetter{
	public static void main(String args[]){
		String text = "hI, this IS mY fIRST name";
		String words[] = text.split(" ");
		String res = "";
		for(String word : words){
			if(word.length() >0){
				res = res +  word.substring(0, 1).toUpperCase() + word.substring(1).toLowerCase() + " ";
			}
		}
		System.out.println(res);
	}
}

//Ques 18 : Find first repeating character
class RepeatingCharacter{
	public static void main(String args[]){		
		String word = "kyrsajorcnhsep";
		char res = ' ';
		for(int i = 0; i < word.length(); i++) {
			for(int j = i+ 1; j < word.length(); j++) {
				if(word.charAt(i) == word.charAt(j)) {
					res = word.charAt(j);
					break;
				}
			}
		}
		System.out.println(res);
	}
}

//Ques : 19 Write a Java program to find the frequency of characters in String.
class FindFrequency{
	public static void main(String args[]){
		String str = "ddghkkuttreaasnklp";
		int freq[] = new int[str.length()];
		System.out.println("The entire string is "+str);
		char ch[] = str.toCharArray();
		for(int i = 0; i < ch.length; i++){
			freq[i] = 1;
			for(int j = i+1; j < ch.length; j++){
				if(ch[i] == ch[j]){
					freq[i]++;
					ch[j] = '0'; //Set ch[j] to 0 to avoid priting visited character
				}
			}
		}
		System.out.println("Character Frequescies");
		for(int i = 0; i < freq.length; i++){
			if(ch[i] != ' ' && ch[i] != '0')
				System.out.print(ch[i]+" "+freq[i]+" ,");
		}
	}
}

class FindFrequencyRev{
	public static void main(String args[]){
		String str = "jjhhaffsrreoopapnnsggllooi";
		System.out.println("The original text "+str);
		char ch[] = str.toCharArray();
		int freq[] = new int[str.length()];
		for(int i = 0; i < ch.length; i++){
			freq[i] = 1;
			for(int j = i+1; j < ch.length; j++){
				if(ch[i] == ch[j]){
					freq[i]++;
					ch[j] = '0';
				}
			}
		}
		System.out.println("Character Frequencies");
		for(int i = 0; i < freq.length; i++){
			if(ch[i] != ' ' && ch[i] != '0'){
				System.out.print(ch[i]+" "+freq[i]+","); 
			}
		}
	}
}


class FindFrequencyRevAgn{
	public static void main(String args[]){
		String str = "bbahhhsooieepplahheu";
		char ch[] = str.toCharArray();
		int freq[] = new int[str.length()];
		System.out.println("Actual string :- "+str);
		for(int i = 0; i < ch.length; i++){
			freq[i] = 1;
			for(int j = i+1; j < ch.length; j++){
				if(ch[i] == ch[j]){
					freq[i]++;
					ch[j] = '0';
				}
			}
		}
		System.out.println("Character Frequency");
		for(int i = 0; i < freq.length; i++){
			if(ch[i] != '0' && ch[i] != ' '){
				System.out.print(ch[i]+""+freq[i]+"");
			}
		}
	}
}

//Find the first non-repeating character :-
