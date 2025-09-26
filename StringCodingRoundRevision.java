import java.util.*;

//Ques : 1 Reverse a given String completely
class ReverseString{
	public static String reverseString1(String text){
		char ch[] = text.toCharArray();
		String str = "";
		for(int i = ch.length-1; i >= 0; i--){
			str = str + String.valueOf(ch[i]);
		}
		return str;
	}
	public static String reverseString2(String text){
		StringBuilder sb = new StringBuilder(text);
		return sb.reverse().toString();
	}
	public static String reverseString3(String text){
		char ch[] = text.toCharArray();
		String result = "";
		int length = text.length(); 
		for(int i = 0; i < (ch.length/2); i++){
			char temp = ch[i];
			ch[i] = ch[length -1 -i];
			ch[length -1 -i] = temp;
		}
		return new String(ch);
	}	

	public static void main(String args[]){
		String text = "Sudeep Banerjee";
		String result = ReverseString.reverseString1(text);
		System.out.println(result);
		System.out.println("=====================================");
		String result1 = ReverseString.reverseString2(text);
		System.out.println(result1);
		System.out.println("=====================================");
		String result2 = ReverseString.reverseString3(text);
		System.out.println(result2);
	}
}

//Ques 2 : Reverse the words in a sentence of a String
class ReverseSentence{
	public static String reverseSentence(String text){
		char ch[] = text.toCharArray();
		int len = text.length();
		for(int i = 0; i < (ch.length/2); i++){
			char temp = ch[i];
			ch[i] = ch[len -1 -i];
			ch[len -1 -i] = temp;
		}
		return new String(ch);
	}

	//-------------Reverse words at the same place--------------

	public static String reverseWordAtPlace(String text){
		String words[] = text.split(" ");
		String res = "";
		String result = "";
		for(String word : words){
			char ch[] = word.toCharArray();
			int len = word.length();
			for(int i = 0; i < (ch.length/2); i++){
				char temp = ch[i];
				ch[i] = ch[len -1 -i];
				ch[len - 1- i] = temp;
			}
			res = new String(ch);
			result = result + res + " ";
		}
		return result;
	}

	public static void main(String args[]){
		String text = "How are your Sudeep Banerjee";
		String result = ReverseSentence.reverseSentence(text);
		System.out.println(result);
		System.out.println("==============================");
		String result1 = ReverseSentence.reverseWordAtPlace(text);
		System.out.println(result1);
	}
}

//Ques : 3 Reverse the word of a sentence at it place
class ReverseWordOfASentence{
	public static String reverseWordOfASentence(String text){
		String words[] = text.split(" ");
		String res = "";
		for(int i = words.length-1; i >= 0; i--){
			res = res + words[i] + " ";

		}
		return res;
				
	}
	public static void main(String args[]){
		String text = "How are you Sudeep Benerjee";
		String result = ReverseWordOfASentence.reverseWordOfASentence(text);
		System.out.print(result);
	}
}


//Ques 6 : Reverse the characters of words in a sentence of a String at the same place
class ReverseCharacters{
	public static String reverse(String text){
		String words[] = text.split(" ");
		String reverse = "";
		for(String word : words){
			char ch[] = word.toCharArray();
			for(int i = ch.length-1; i >=0; i--){
				reverse += String.valueOf(ch[i]);
			}
			reverse += " "; 
		}
		return reverse;
	}
	public static void main(String args[]){
		String text = "How are you Sudeep Benerjee";
		String result = ReverseCharacters.reverse(text);
		System.out.println(result);
	}
}


//Ques 7 : Separate consonants and vowels from a given String;
class SeparateConsonantsAndVowels{
	public static String separateConsonantAndVowel(String text){
		String word = text.toLowerCase();
		String vowels="";
		String consonants = "";
		char ch[] = word.toCharArray();
		for(char c : ch){
			if(c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u'){
				vowels += String.valueOf(c);
			}else {
				consonants += String.valueOf(c);
			}
		}
		StringBuilder sb =new StringBuilder(vowels);
		StringBuilder sb1 =new StringBuilder(consonants);
		return sb.append(sb1).toString();
	}
	public static void main(String args[]){
		String text = "aesrdtfyghyuijokplzvmnxwq";
		System.out.println(text);
		String result = SeparateConsonantsAndVowels.separateConsonantAndVowel(text);
		System.out.println(result);

	}
}


//Ques 8 : Rotate a String by Specified places
class RotateString{
	public static String rotate(String word, int places){
		int totalLength = word.length();
		int startIndex = totalLength - places;
		String trail = word.substring(startIndex);
		String lead = word.substring(0, startIndex);
		//System.out.println(trail);
		//System.out.println(lead);
		StringBuilder sb = new StringBuilder();
		String result = sb.append(trail).reverse().append(lead).toString();
		return result;
	}

	public static void main(String args[]){
		String text = "telescope";
		String res = RotateString.rotate(text,5);
		System.out.println(res);
	}
}








//Ques 9 : First largest word in a sentence in String
class FirstLargestWord{
	public static String firstLargestWord(String text){
		String words[] = text.split(" ");
		String largestWord = "";
		for(String word : words){
			if(word.length() > largestWord.length() || (word.length() == largestWord.length() && word.compareTo(largestWord) > 0)){
				largestWord = word;
			}
		}
		return largestWord;
	}
	public static void main(String arg[]){
		String text = "Hey, Sudeep Banerjee and Pooja Nallijee are good couple";	
		String result = FirstLargestWord.firstLargestWord(text);
		System.out.println(result);
	}
}


class FirstLargestWordRev{
	public static String largestWord(String text){
		String words[] = text.split(" ");
		String largestWord = "";
		for(String word : words){
			if(word.length() > largestWord.length() || (word.length() == largestWord.length() && word.compareTo(largestWord) > 0)){
				largestWord = word;
			}
		}
		return largestWord;
	}
	
	public static void main(String args[]){
		String text = "This is a good lake"; //This (First word always)
		String result = FirstLargestWordRev.largestWord(text);
		System.out.println(result);
	}
}



//Ques 10 : Write a program to check vowels in a String
class CheckVowelsPresent{
	public static boolean checkVowelsPresent(String text){
		boolean status = false;
		status = text.toLowerCase().matches(".*[aeiou].*");
		return status;
	}	

	public static void main(String args[]){
		String text = "lnmymdkwcvb";
		boolean flag = CheckVowelsPresent.checkVowelsPresent(text);
		System.out.println(flag);

	}
}


//Ques 11 : Check if the String is palindrome
class CheckPalindrome{
	public static boolean checkPalindrom(String word){
		char ch[] = word.toCharArray();
		String reverse = "";
		for(int i = ch.length-1; i >=0; i--){
			reverse += String.valueOf(ch[i]);
		}
		if(word.equalsIgnoreCase(reverse)){
			return true;
		}else{
			return false;
		}
	}	

	public static void main(String args[]){
		String text = "Pooja";
		boolean status = CheckPalindrome.checkPalindrom(text);
		System.out.println(status);
	}
}



//Ques 12 : Remove white spaces b/w the words
class RemoveWhiteSpacesBtwWords{
	public static String removeWhiteSpacesBtwWords(String text){
		String words[] = text.split(" ");
		String result = "";
		for(int i = 0; i < words.length; i++){
			result = result + String.valueOf(words[i]);
		}
		return result;
	}
	public static void main(String args[]){
		String text = "Hello! How are you Sudeep Benerjee";
		String res = RemoveWhiteSpacesBtwWords.removeWhiteSpacesBtwWords(text);
		System.out.println(res);
	}
}




//Ques 13 : Remove leading and trailing white spaces in a String.
class RemoveWhiteSpaces{
	public static String removeWhiteSpaces(String text){
		String a = text.trim();
		String b = a.strip();
		return b;
	}
	public static void main(String args[]){
		String text = "         Kartik Aryan           ";
		System.out.print("Hello! ");
		String result = RemoveWhiteSpaces.removeWhiteSpaces(text);
		System.out.print(result);
		System.out.println(" How are you?");
	}
}


//Ques 14 : Count Vowels and Consonants in a given String.
class CountVowelsAndConsonants{
	public static String countVowelsAndConsonants(String text){
		char ch[] = text.toCharArray();
		int countVowels = 0;
		int countConsonants = 0;
		for(char c : ch){
			if(c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u'){
				countVowels++;
			}else if(c == ' '){

			}else{
				countConsonants++;
			}
		}
		return "Vowels : "+countVowels+" & Consonants : "+countConsonants;
	}
	public static void main(String args[]){
		String text = "Sudeep Benerjee";
		String result = CountVowelsAndConsonants.countVowelsAndConsonants(text);	
		System.out.println(result);
	}
}


























//Ques 15 : Separate numbers from String
class SeparateNumbers{
	public static String separateNumber(String text){
		//String wordsOnly = text.replaceAll("\\p{L}","");// Only Numbers & spl characters will print
		String wordsOnly = text.replaceAll("\\P{L}","");// Only Numbers & spl characters will removed
		//String wordsOnly = text.replaceAll("\\d","");//Only numbers will removed
		return wordsOnly; 
	}
	public static void main(String args[]){
		String text = "Sude!@ep784521 B&*anerjee78956";
		String result = SeparateNumbers.separateNumber(text);
		System.out.println(result);

	}
}


//Ques 16 : Sorting the alphabets of a String without removing Duplicates
class SortingWithRemovingDuplicates{
	public static String sortingWithoutRemovingDuplicates(String text){
		char ch[] = text.toCharArray();
		List<Character> list = new ArrayList<>();
		for(int i = 0; i < ch.length;i++){
			list.add(ch[i]);
		}
		Collections.sort(list);
		String res = "";
		for(char c : list){
			res = res + String.valueOf(c);
		}
		return res;
		
	}
	public static void main(String args[]){
		String text = "liashdfytevckapopwkoladhgdf";
		String result = SortingWithRemovingDuplicates.sortingWithoutRemovingDuplicates(text);
		System.out.println(result);

	}
}

class SortingByRemovingDuplicates{
	public static String sortingByRemovinfDuplicates(String text){
		char ch[] = text.toCharArray();
		Set<Character> set = new HashSet<>();
		for(int i = 0; i < ch.length; i++){
			set.add(ch[i]);
		}
		String res = "";
		for(char c:set){
			res = res+String.valueOf(c);
		}
		return res;
	}
	public static void main(String args[]){
		String text = "liashdfytevckapopwkoladhgdf";
		String result = SortingByRemovingDuplicates.sortingByRemovinfDuplicates(text);
		System.out.println(result);
	}
}




















//Ques 17 : Convert first letter of every word to capital.
class FirstLetterOfWordCapital{
	public static String firstLetterCapital(String text){
		String words[] = text.split(" ");
		StringBuilder sb = new StringBuilder();
		for(String word : words){
			String capital = word.substring(0,1).toUpperCase().concat(word.substring(1).toLowerCase());
			sb.append(capital).append(" ");
			
		}
		return sb.toString();
	}	

	public static void main(String args[]){
		String text = "heY mY friEnD! hOw aRe YoU?";
		String result = FirstLetterOfWordCapital.firstLetterCapital(text);	
		System.out.println(result);
	
	}
}


//Ques : 18 Find the first repeating character
class LastRepeatingCharacter{
	public static void lastRepeatingCharacter(String text){
		String word = text.toLowerCase();
		char res = ' ';
		for(int i = 0; i < word.length(); i++){
			for(int j = i+1; j < word.length(); j++){
				if(word.charAt(i) == word.charAt(j)){
					res = word.charAt(i);
					System.out.println(res);
					break;
				}
			}
		}
	}
	public static void main(String args[]){
		String text = "Rohani Singh";
		FirstRepeatingCharacter.firstRepeatingCharacter(text);
	}
}


//Ques : 19 Write a program to find the frequency of every element in a String
class FindFrequency{
	public static void main(String args[]){
		String name = "Sudeep Benerjee";
		char ch[] = name.toCharArray();
		int count[] = new int[name.length()];
		for(int i = 0; i < ch.length; i++){
			count[i] = 1;
			for(int j = i+1; j < ch.length; j++){
				if(ch[i] == ch[j]){
					count[i]++;	
					ch[j] = '0';	
				}
			}
		}
		System.out.println(name);
		for(int i = 0; i < count.length; i++){
			if(ch[i] != ' ' && ch[i] != '0')
			System.out.println(ch[i]+"-"+count[i]+" ,");
		}
	}

}


class FindFrequencyRevision{
	public static void findFrequency(String text){
		char ch[] = text.toCharArray();
		int count[] = new int[text.length()];
		for(int i = 0; i < ch.length; i++){
			count[i] = 1;
			for(int j = i+1; j < ch.length; j++){
				if(ch[i] == ch[j]){
					count[i]++;
					ch[j] = '0';
				}
			}
		}
		System.out.println(text);
		for(int i = 0; i < count.length; i++){
			if(ch[i] != ' ' && ch[i] != '0')
				System.out.print(ch[i]+"-"+count[i]+", ");
		}
	}		
	public static void main(String args[]){
		String text = "Pooja Mahato";
		FindFrequencyRevision.findFrequency(text);
	}
}
































