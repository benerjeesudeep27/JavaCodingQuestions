import java.lang.*;
import java.util.*;

//Ques1. Count the frequency of each charcter in a given string and write that after the charcter.
class FindFrequency{
	public static void main(String args[]){
		String text = "bbadjyywwokaasdguuasi";
		char ch[] = text.toCharArray();
		int freq[] = new int[text.length()];
		System.out.println(text);
		for(int i = 0; i < ch.length; i++){
			freq[i] = 1;
			for(int j = i+1; j < ch.length; j++){
				if(ch[i] == ch[j]){
					freq[i]++;
					ch[j] = '0';
				}
			}
		}
		for(int i : freq){
			System.out.print(i);
		}
		for(int i = 0; i < freq.length; i++){
			if(ch[i] != '0' && ch[i] != ' '){
				System.out.print(ch[i]+""+freq[i]);
			}
		}
	}
}


//Ques : Find the first repeating character
class FirstRepeatingCharacter{
	public static void main(String args[]){
		String text = "bjywokaasdguuasi";
		char ch[] = text.toCharArray();
		char res = ' ';
		for(int i = 0; i < ch.length; i++){
			for(int j = i+1; j < ch.length; j++){
				if(ch[i] == ch[j]){
					res = ch[i];
					break;
				}
			}
			if(res != ' ' ) break;
		}
		System.out.println(res);
	}
}

//Second way :-
class FirstRepeatingCharacter_1{
	public static void main(String args[]){
		String text = "bjywokaasdguuasi";
		char res = ' ';
		for(int i = 0; i < text.length(); i++){
			for(int j = i+1; j < text.length(); j++){
				if(text.charAt(i) == text.charAt(j)){
					res = text.charAt(i);
					break;
				}
			}
			if (res != ' ') break;
		}
		System.out.println(res);
	}
}


//Ques 3: Reverse the characters of the string at there own place.
class ReverseCharacterAtSamePlace{
	public static void main(String args[]){
		String str = "My name is Sudeep Benerjee";
		String words[] = str.split(" ");
		String result = "";
		for(String word : words){
			char ch[] = word.toCharArray();
			String res = "";
			for(int i = ch.length-1; i >= 0; i--){
				res = res + String.valueOf(ch[i]);
			}
			result = result + res + " ";
		}
		System.out.println(result);
	}
}	

class ReverseCharacterAtSamePlaceRev{
	public static void main(String args[]){
		String text = "My name is Sudeep Benerjee";
		String words[] = text.split(" ");
		String result = "";
		for(String word : words){
			char ch[] = word.toCharArray();
			String res = "";
			for(int i = ch.length-1; i >= 0 ; i--){
				res = res + String.valueOf(ch[i]);
			}
			result = result + res + " ";
		}			
		System.out.println(result);
	}
}

//Ques 4 : Find the first non-repeating character in a String.
class FirstNonRepeatingCharacter{
	public static void main(String args[]){
		String text = "bjywokaasdgyuuasibj";
		char ch[] = text.toCharArray();
		char res = ' ';
		for(int i = 0; i < ch.length; i++){
			int j;
			for(j = 0; j < ch.length; j++){
				if(i != j && ch[i] == ch[j]){
					break;
				}
			}	
			if(j == ch.length){
				res = ch[i];
				break;
			}
		}
		System.out.println(res);
	}
}

//Ques 5 : Count the vowels and consonants in a given String 
class CountVowelsAndConsonants{
	public static void main(String args[]){
		String text = "Tapas Kumar Banerjee";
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
		System.out.println(text);
		System.out.println("Vowels : "+vowels);
		System.out.println("Consonants : "+consonants);
		
	}
}

class Reverse_1{
	public static void main(String args[]){
		String text = "Today I am going to Delhi by bus";
		String words[] = text.split(" ");
		String result = "";
		for(String word : words){
			char ch[] = word.toCharArray();
			String res = "";
			for(int i = ch.length-1; i>=0; i--){
				res = res + String.valueOf(ch[i]);
			}
			result = result + res + " ";
		}
		System.out.println(text);
		System.out.println(result);
	}
}

class Reverse_2{
	public static void main(String args[]){
		String text = "Today I am going to Delhi by bus";
		char ch[] = text.toCharArray();
		String result = "";
		for(int i = ch.length-1; i>=0; i--){
			result = result + String.valueOf(ch[i]);
		}
		System.out.println(text);
		System.out.println(result);
	}
}

class Reverse_3{
	public static void main(String args[]){
		String text = "Today I am going to Delhi by bus";
		String words[] = text.split(" ");
		String result = "";
		for(int i = words.length-1; i >= 0; i--){
			result = result + words[i] + " ";
		}
		System.out.println(text);
		System.out.println(result);
	}
}

//Ques 6 : Check if a String contanins digits ?
class CheckDights{
	public static void main(String args[]){
		String text = "kjweufk3276r5qhgafiou9asg";
		boolean flag = false;
	if(text.contains("\\P{L}")){
			flag = true;
		}else{
			flag = false;
		}
		if(flag){
			System.out.println("String contanins numbers");
		}else{
			System.out.println("String doesn't contanins numbers");
		}
	}
}


//Ques 7 : Remove if a String contanins digits ?
class RemoveDigits{
	public static void main(String args[]){
		String text = "kjweufk3276r5qhgafiou9asg";
		String result = text.replaceAll("\\P{L}","");
		System.out.println(text);
		System.out.println(result);
	}
}

//Ques8. Find the first non-repeating character
class FirstNonRepeatingChar{
	public static void main(String args[]){
		String text = "bjywokaasdgyuuasibj";
		char ch[] = text.toCharArray();
		char res = ' ';
		for(int i = 0; i < ch.length; i++){
			int j;
			for(j = 0; j < ch.length; j++){
				if(i != j && ch[i] == ch[j]){
					break;
				}
			}
			if(j == ch.length){
				res = ch[i];
				break;
			}
		}
		System.out.println(res);
	}
}

class FirstNonRepeatingChar_2{
	public static void main(String args[]){
		String text = "bjywokaasdgyuuasibj";
		char ch[] = text.toCharArray();
		char res = ' ';
		for(int i = 0; i < ch.length; i++){
			int j;
			for(j = 0; j < ch.length; j++){
				if(i != j && ch[i] == ch[j]){
					break;
				}
			}
			
			if(j == ch.length){
				res = ch[i];
				break;
			}
		}
		System.out.println(res);
	}
}


class FirstRepeatingChar_2{
	public static void main(String args[]){		
		String word = "bjywokaasdgyuuasibj";
		char ch[] = word.toCharArray();
		char res = ' ';
		for(int i = 0; i < ch.length; i++) {
			for(int j = i+ 1; j < ch.length; j++) {
				if(ch[i] == ch[j]) {
					res = ch[i];
					break;
				}
			}
		}
		System.out.println(res);
	}
}