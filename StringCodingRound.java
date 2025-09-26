import java.util.*;

//String Questions :
//Ques 1 : Reverse words in a given String

class ReverseString{
	public static void main(String args[]){
		// Method One :
		String word = "Cantainerization";
		//char ch[] = word.toCharArray();
		StringBuilder sb = new StringBuilder(word);
		String reverseWord = sb.reverse().toString();
		System.out.println(reverseWord);
		
		System.out.println("=================================");
		
		//Method Two:
		char ch[] = word.toCharArray();
		String rev = "";
		for(int i = ch.length-1 ; i >= 0 ; i--){
			rev = rev + rev.valueOf(ch[i]);
		}
		String revWord = String.valueOf(rev);
		System.out.println(revWord);

		System.out.println("=================================");

		//Method Three:
		
		int length = ch.length;
		for(int i = 0; i < (ch.length/2) ; i++){
			char temp = ch[i];
			ch[i] = ch[length -1 -i];
			ch[length -1 -i] = temp;
		}
		System.out.println(new String(ch));
	}
}

interface I{
	Optional<String> reverseWord(String word);
}

class ReverseStringRevision1{	

	//Method Two:
	public static Optional<String> reverseWord_2(String word){
		StringBuilder sb = new StringBuilder(word);
		String revWord = sb.reverse().toString();
		return Optional.ofNullable(revWord);
	}

	public static void main(String args[]){
		String word = null;
		I revWord_2 = ReverseStringRevision1::reverseWord_2;
		Optional<String> op1 = revWord_2.reverseWord(word);
		op1.ifPresent(System.out::println);

	}
}


class ReverseStringRevision{
	//Method One:
	public static String reverseWord_1(String word){
		char ch[] = word.toCharArray();
		String rev = "";
		for(int i = ch.length-1; i >= 0; i--){
			rev = rev + rev.valueOf(ch[i]);
		}
		return rev;
	}	

	//Method Two:
	public static String reverseWord_2(String word){
		StringBuilder sb = new StringBuilder(word);
		String revWord = sb.reverse().toString();
		return revWord;
	}

	//Method Three:
	public static String reverseWord_3(String word){
		char ch[] = word.toCharArray();
		int length = ch.length;
		for(int i = 0; i < (ch.length/2) ; i++ ){
			char temp = ch[i];
			ch[i] = ch[length -1 -i];
			ch[length-1 -i] = temp;
		}
		return new String (ch);
	}

	public static void main(String args[]){
		String word = null;
		String revWord = ReverseStringRevision.reverseWord_1(word);
		System.out.println(revWord);

		System.out.println("=================================");
		String revWord_2 = ReverseStringRevision.reverseWord_2(word);
		System.out.println(revWord_2);

		System.out.println("=================================");
		String revWord_3 = ReverseStringRevision.reverseWord_3(word);
		System.out.println(revWord_3);
	}
}


//Ques 2 : Reverse the words in a sentence of a String

class ReverseWordsInSentence{
	//Method One:
	public static String reverseSentence(String text){
		String words[] = text.split(" ");
		String res = "";
		for(int i = words.length-1; i >= 0; i--){
			res = res + words[i] + " ";
		}		
		return res;
	}
	//Method Two:
	public static String reverseSentence_1(String text){
		String words[] = text.split(" ");
		StringBuilder sb = new StringBuilder();
		for(int i = words.length-1; i >= 0; i--){
			sb.append(words[i]).append(" ")  ;
		}
		return sb.toString();
	}
	//Method Three:
	public static String[] reverseSentence_2(String text){
		String words[] = text.split(" ");
		int length = words.length; 
		for(int i = 0; i < (words.length/2); i++){
			String temp = words[i];
			words[i] = words[length -1 -i];
			words[length -1 -i] = temp;
		}		
		return words;
	}
	
	public static void main(String args[]){
		String text = "Ram is a very good boy";
		//boy good very a is Ram
		String res = ReverseWordsInSentence.reverseSentence(text);
		System.out.println(res);
		
		System.out.println("====================================");
		String res1 = ReverseWordsInSentence.reverseSentence_1(text);
		System.out.println(res1);

		System.out.println("====================================");
		String res2[] = ReverseWordsInSentence.reverseSentence_2(text);
		String str = "";
		for(String ress : res2){
			str = str + ress + " ";
		}
		System.out.print(str.trim());
		System.out.print('.');
	}
}

//Ques 3 : Reverse the characters in a sentence of a String

class ReverseCharactersInSentence{
	//Method One:
	public static String reverseCharacters(String text){
		char ch[] = text.toCharArray();
		int length = ch.length;
		for(int i = 0; i < (ch.length/2); i++){
			char temp = ch[i];
			ch[i] = ch[length -1 -i];
			ch[length -1 -i] = temp;
		}
		return String.valueOf(ch);
	}	

	//Method Two:
	public static String reverseCharacters1(String text){
		String words[] = text.split(" ");
		String res = "";
		String result = "";
		for(int j = words.length-1; j >= 0; j--){
			char ch[] = words[j].toCharArray();
			int length = ch.length;
			for(int i = 0; i < (ch.length/2) ;i++){
				char temp = ch[i];
				ch[i] = ch[length -1 -i];
				ch[length -1 -i] = temp;
			}
			res = new String (ch);
			result = result + res + " ";
		}
		return result;
	}

	public static void main(String args[]){
		String text = "Ram is a very good boy";
		String res = ReverseCharactersInSentence.reverseCharacters(text);
		System.out.println(res);

		System.out.println("================================");
		String res1 = ReverseCharactersInSentence.reverseCharacters1(text);
		System.out.println(res1);
	}
}

//Ques 4 : Reverse the characters of words in a sentence of a String at the same place
class ReverseCharactersOfAWordAtSamePlace{
	public static String reverseCharactersAtPlace(String text){
		String words[] = text.split(" ");
		String str = "";
		String str1 = "";
		for(String word : words){
			char ch[] = word.toCharArray();
			int length = ch.length;
			for(int i = 0 ; i < (ch.length/2); i++){
				char temp = ch[i];
				ch[i] = ch[length -1 -i];
				ch[length -1 -i] = temp;
			}
			str = new String (ch);
			str1 = str1 + str + " ";
			
		}
		return str1;
	}	

	public static void main(String args[]){
		String text = "Ram is a very good boy";
		String result =	ReverseCharactersOfAWordAtSamePlace.reverseCharactersAtPlace(text);
		System.out.println(result);
	}
}

//Ques 5 : Separate consonants and vowels from a given String;
class SeparateConsonantsAndVowels{
	public static String separate(String word){
		char ch[] = word.toCharArray();
		StringBuilder consonants = new StringBuilder();
		StringBuilder vowels = new StringBuilder();
		for(int i = 0; i < ch.length ;i++){
			if(ch[i] == 'a'|| ch[i] == 'e'|| ch[i] == 'i'|| ch[i] == 'o'|| ch[i] == 'u'){
				vowels.append(ch[i]);
			} else{
				consonants.append(ch[i]);
			}
		}
		return consonants.append(vowels).toString();
	}	

	public static void main(String args[]){
		String word = "bbasddhhioaebgghk";
		//Output : bbsddhhbgghkaioae
		String result = SeparateConsonantsAndVowels.separate(word);
		System.out.println(result);
		System.out.println("bbsddhhbgghkaioae");
	}
}

//Ques 6 : Rotate a String by Specified places
class RotateAStringBySpecifiedPlaces{
	public static String rotateString(String word, int places){
		int length = word.length();
		int leftLetters = length-places;
		String sub = word.substring(leftLetters);
		String sub1 = word.substring(0,leftLetters);
		StringBuilder sb = new StringBuilder(sub);
                String result =	sb.append(sub1).toString();
		return result;
		
	}	

	public static void main(String args[]){
		String word = "amazon";
		String result = RotateAStringBySpecifiedPlaces.rotateString(word, 2);
		System.out.println(result);
	}
}

//Ques 7 : First largest word in a sentence in String
class FirstLargestWord{
	public static String largestWord(String text){
		String words[] = text.split(" ");
		String largestWord = "";
		for(String word : words){

// If the current word is longer than the largestWord, Or if they are the same length but the current word is lexigraphically smaller (<) || larger (>).

			if(word.length() > largestWord.length() || (word.length()== largestWord.length() && word.compareTo(largestWord) < 0)){
				largestWord = word;
			}
		}
		return largestWord;
	}

	public static void main(String args[]){
		String text = "Ram is a good very and aete best boy";
      		String result = FirstLargestWord.largestWord(text);
		System.out.println(result);
	}
}

//Ques 8 : Write a program to check vowels in a String
class CheckVowelsInString{
	public static boolean vowelIsPresent(String text){
		boolean status = false;		
		if(text.toLowerCase().matches(".*[aeiou].*")){
			return true;
		}else{
			return false;
		}
	}	

	public static void main(String args[]){
		String text = "Mjhkwpncd";
		boolean flag = CheckVowelsInString.vowelIsPresent(text);
		System.out.println(flag);
	}
}

//Ques 9 : Check if the String is palindrome
class CheckPalindrome{
	public static boolean isPalindrome(String word){
		char ch[] = word.toCharArray();
		String rev = "";
		for(int i = ch.length-1; i >=0 ; i--){
			rev = rev + String.valueOf(ch[i]);
		}
		if(word.equals(rev)){
			return true;
		}else{
			return false;
		}
	}	

	public static void main(String args[]){
		String word = "Axcel";
    		boolean status = CheckPalindrome.isPalindrome(word);
		System.out.println(status);
	}
}

//Ques 10 : Remove white spaces b/w the words
class RemoveWhiteSpaces{
	public static String removeWhitespace(String text){
		String words[] = text.split(" ");
		String withoutSpaces = "";
		for(String word : words){
			withoutSpaces  = withoutSpaces + word;
		}
		return withoutSpaces;
	}
	public static void main(String args[]){
		String text = "Ram is a good boy. He comes first in class.";
		String sentence = RemoveWhiteSpaces.removeWhitespace(text);
		System.out.println(sentence);
	}
}

//Ques 11 : Remove leading and trailing white spaces in a String.
class RemoveWhiteSpaceLeadingAndTrailing{
	public static String removeSpaces(String text){
		text = text.strip();
		text = text.trim();
		return text;
	}
	public static void main(String args[]){
		String text = "    Sudeep Banerjee     ";
		String withoutSpace = RemoveWhiteSpaceLeadingAndTrailing.removeSpaces(text);
		System.out.println(text);
		System.out.print(text.concat(":)"));
		System.out.println();
		System.out.println("------------------------");
		System.out.println(withoutSpace );
		System.out.print(withoutSpace.concat(":)"));
	}
}

//Ques 12 : Count Vowels and Consonants in a given String.
class CountVowelsAndConsonant{
	public static String countVowelsAndConsonants(String word){
		char ch[] = word.toCharArray();
		int vowels = 0;
		int consonants = 0;
		for(int i = 0; i < ch.length; i++){
			if(ch[i] == 'a' || ch[i] == 'e' || ch[i] == 'i' || ch[i] == 'o' || ch[i] == 'u'){
				vowels = vowels + 1;
			}else{
				consonants = consonants + 1;
			}
		}
		return "Vowels : "+vowels +" & Consonants : "+consonants; 
	}

	public static void main(String args[]){
		String word = "application";
		String counts = CountVowelsAndConsonant.countVowelsAndConsonants(word);
		System.out.println(counts);
	}
}


//Ques 13 : Remove duplicate characters in a String
class RemoveDuplicate{
	public static String removeDuplicate(String word){
		Set<Character> charSet = new LinkedHashSet<>();
		for(char c : word.toCharArray()){
			charSet.add(c);
		}
		String result = "";
		for(char c : charSet){
			result += String.valueOf(c);
		}
		return result;
	}	

	public static void main(String args[]){
		String word = "aabbcccdddddddddeffffgghhiijjk";
		String result = RemoveDuplicate.removeDuplicate(word);
		System.out.println(result);
	}
}


//Ques 14 : Separate numbers from String
class SeparateNumbersFromWord{
	public static String getLetters(String word){
		word = word.replaceAll("[^\\p{Alpha} ]", ""); //Leaves letters and spaces.
		//word = word.replaceAll("\\P{L}","")  //Removes numbers and special characters
		return word;
	}
	public static void main(String args[]){
		String word = "Hemant Sharma is a good boy";
		String letters = SeparateNumbersFromWord.getLetters(word);
		System.out.println(letters);
	}
}

//Ques 15 : Sorting the alphabets of a String removing Duplicates
class SortingString{
	public static String sortedString(String word){
		char ch[] = word.toCharArray();
		Set<Character> wordSet = new HashSet<>();
		for(int i = 0; i < ch.length; i++){
			wordSet.add(ch[i]);
		}
		String res = "";
		for(char c : wordSet){
			res = res + String.valueOf(c);
		}
		return res;
	}

	public static void main(String args[]){
		String text = "gasdfiewqrhsadgflasdg";
		String result = SortingString.sortedString(text);
		System.out.println(text);
		System.out.println(result);
	}
}

//Ques 16 : Sorting the alphabets of a String without removing Duplicates
class SortingString2{
	public static String sortedString(String word){
		char ch[] = word.toCharArray();
		List<Character> wordList = new ArrayList<>();
		for(int i = 0; i < ch.length; i++){
			wordList.add(ch[i]);
		}
		Collections.sort(wordList);
		String res = "";
		for(char c : wordList){
			res = res + String.valueOf(c);
		}
		return res;
	}

	public static void main(String args[]){
		String text = "gasdfiew qrhsa dgfla sdg";
		String result = SortingString2.sortedString(text);
		System.out.println(text);
		System.out.println(result);//Spaces will come at first
	}
}


//Ques 17 : Convert first letter of every word to capital.
class ConvertFirstLetterToCapital{
	public static String firstLetterCapital(String text){
		String words[] = text.split(" ");
		StringBuilder sb = new StringBuilder();
		for(String word : words){
			if(word.length() > 0){
				String firstCapital = word.substring(0,1).toUpperCase()+word.substring(1).toLowerCase();
				sb.append(firstCapital).append(" ");
			}	
		}
		return sb.toString();
	}
	public static void main(String args[]){
		String text = "i this IS mY fIRST name";
		String name = ConvertFirstLetterToCapital.firstLetterCapital(text);
		System.out.println(name);
	}
}

//Ques 18 : Find first repeating character
class FirstRepeatingCharacter{
	public static char firstRepeatingCharacter(String word){
		char res = ' ';
		for(int i = 0; i < word.length(); i++) {
			for(int j = i+ 1; j < word.length(); j++) {
				if(word.charAt(i) == word.charAt(j)) {
					res = word.charAt(i);
				}
			}
		}
		return res;
	}
	public static void main(String args[]){
		String text = "aesrdttyfug";
		char result = FirstRepeatingCharacter.firstRepeatingCharacter(text);
		System.out.println(result);
	}		
}


//Ques : 19 Write a Java proram to find the frequency of characters in String.
class FindFrequency{
	public static void main(String args[]){
		String str = "Sudeep Benerjee";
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

class FindFrequencyRevision{
	public static void main(String args[]){
		String name = "Tapas Benerjee";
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
		for(int i = 0; i < count.length; i++){
			if(ch[i] != ' ' && ch[i] != '0')
				System.out.print(ch[i]+""+count[i]+", ");		
	
		}
	}
}





























