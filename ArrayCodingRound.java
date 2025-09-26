import java.util.*;

//Ques 1 : Write a program to print an Array :-
class PrintTheArray{
	public static void printArray(int arr[]){
		for(int i = 0; i < arr.length; i++){
			System.out.print(arr[i]+" ");
		}
	}	

	public static void main(String args[]){
		int arr[] = {5, 7, 8, -1, 5, -3, 9, 2};
		PrintTheArray.printArray(arr);
	}
}

//Ques 2 : Write a program to print an Array in reverse order:-
class PrintReverseArray{
	public static void reverseArray(int arr[]){
		for(int i = arr.length-1; i >= 0; i--){
			System.out.print(arr[i]+" ");
		}
	}

	public static void main(String args[]){
		int arr[] = {4, 8, -2, 8, 7, -9, 3, 1};
		PrintReverseArray.reverseArray(arr);	
	
	}
}

//Ques 3 : Write a program to print an Array in reverse order using temporary variable:-
class PrintReverseArray2{
	public static int[] reverse(int arr[]){
		int len = arr.length;
		for(int i = 0; i < (arr.length/2); i++){
			int temp = arr[i];
			arr[i] = arr[len -1 -i];
			arr[len -1 -i] = temp;
		}
		return arr;
	}
	public static void main(String args[]){
		int arr[] = {4, 8, -5, 2, -7, 6, 9, 3};
		int reverse[] = PrintReverseArray2.reverse(arr);
		for(int num : reverse){
			System.out.print(num+" ");
		}
	}
}

//Ques 3 : Write a program to print an Array in reverse order using ListIterator:-
class ReverseArrayUsingList{
	public static void printArray(int arr[]){
		List<Integer> list = new LinkedList<>();
		for(int element : arr){
			list.add(element);
		}
		System.out.println("List size : "+list.size());
		//Collections.reverse(list);
		ListIterator listItr = list.listIterator(list.size());
		//listItr.previous();
		//listItr.previous();
		//listItr.previous();
		//listItr.remove();
		while(listItr.hasPrevious()){
			System.out.print(listItr.previous()+" ");
		}
	}

	public static void main(String args[]){
		int arr[] = {4, 8, -5, 2, -7, 6, 9, 3};
		ReverseArrayUsingList.printArray(arr);
	}
}


//Ques 4 : Write a program to print an Array of distinct elements:-
class ArrayOfDistinctElements{
	public static void distinctArray(int arr[]){
		Set<Integer> intSet = new LinkedHashSet<>();
		for(int element : arr){
			intSet.add(element);
		}	
		System.out.println(intSet.size());
		intSet.forEach(x -> System.out.print(x+" "));
	}
	public static void main(String args[]){
		int arr[] = {4, 8, -5, 2, 8, -7, 6, 9, 3, -7, 4, 2};
		ArrayOfDistinctElements.distinctArray(arr);
	}
}


//Ques 5 : Write a program to print an sorted Array of distinct elements:-
class ArrayOfDistinctElements2{
	public static void distinctArray(int arr[]){
		Set<Integer> intSet = new TreeSet<>();
		for(int element : arr){
			intSet.add(element);
		}	
		System.out.println(intSet.size());
		intSet.forEach(x -> System.out.print(x+" "));
	}
	public static void main(String args[]){
		int arr[] = {4, 8, -5, 2, 8, -7, 6, 9, 3, -7, 4, 2};
		ArrayOfDistinctElements2.distinctArray(arr);
	}
}


//Ques 6 : Write a program to print a sorted Array using List interface and Collections class:-
class SortedArray{
	public static void sortedArray(int arr[]){
		List<Integer> list = new ArrayList<>();
		for(int num : arr){
			list.add(num);
		}
		System.out.println(list.size());
		Collections.sort(list);
		list.forEach(x -> System.out.print(x+" "));
	}
	public static void main(String args[]){
		int arr[] = {4, 8, -5, 2, 8, -7, 6, 9, 3, -7, 4, 2};
		SortedArray.sortedArray(arr);
	}
}


//Ques 7 : Write a program to print a sorted Array using List interface without Collections class:-
class SortedArray2{
	public static List<Integer> sortedArray(int arr[]){
		ArrayList<Integer> list =  new ArrayList<>();
		for(int num : arr){
			list.add(num);
		}
		System.out.println(list.size());
		
		return list;
	}
	public static void main(String args[]){
		int arr[] = {4, 8, -5, 2, 8, -7, 6, 9, 3, -7, 4, 2};
		List<Integer> list = SortedArray2.sortedArray(arr);
		list.forEach(x -> System.out.print(x+" "));
	}
}


//Ques 8 : Find the sum of all the elements present in an array:-
class SumOfAllElements{
	//Way - 1
	public static int sumOfAllElements(int arr[]){
		int sum = 0;
		for(int element : arr){
			sum += element;
		}
		return sum;
	}
	
	public static void main(String args[]){
		int arr[] ={-4, 7, -8, 9, 9, 4, -1, 6, -2, 8, 7};
		int sum = SumOfAllElements.sumOfAllElements(arr);
		System.out.println(sum);
	}
}


//Ques 9 : Find the largest element in an array:-
class LargestElement{
	public static int largestElement(int arr[]){
		int largestElement = 0;
		for(int num : arr){
			if(num > largestElement || num == largestElement){
				largestElement = num;
			}
		}
		return largestElement;
	}	

	public static void main(String args[]){
		int arr[] ={-4, 7, -8, 9, 9, 4, -1, 6, -2, 8, 7, 11, 10, 11};
		int result = LargestElement.largestElement(arr);	
		System.out.println(result);
	}
}

//Ques 10 : Find the smallest element in an array:-
class SmallestElement{
	public static int smallestElement(int arr[]){
		int smallestElement = 0;
		for(int num : arr){
			if(num < smallestElement || num == smallestElement){
				smallestElement = num;
			}
		}
		return smallestElement;
	}	

	public static void main(String args[]){
		int arr[] ={-4, 7, -8, 9, 9, 4, -1, 6, -2, 8, 7, 11, 10, 11};
		int result = SmallestElement.smallestElement(arr);	
		System.out.println(result); //-8
	}
}

//Ques 11 : Find the second largest element in an array having distinct elements:-
class SecondLargestElement{
	public static int secondLargestElement(int arr[]){
		Set<Integer> intSet = new TreeSet<>();
		for(int i : arr){
			intSet.add(i);
		} 
		int largestElement = 0;
		int secondLargestElement = 0;
		for(int num : intSet){
			if(num > largestElement){
				secondLargestElement  = largestElement;
				largestElement = num;
			}
		}
		return secondLargestElement;
	}	

	public static void main(String args[]){
		int arr[] ={23, 20, 20, 20, 23, 21, 7, -8, 9, 4, -1, 6, -2, 10, 11, 12, 21, 16};
		int result = SecondLargestElement.secondLargestElement(arr);
		System.out.println(result);//12
	}
}


//Ques 12 : Find the second smallest element in an array having distinct elements:-
class SecondSmallestElement{
	public static int secondSmallestElement(int arr[]){
		Set<Integer> intSet = new TreeSet<>();
		for(int i : arr){
			intSet.add(i);
		}
		Integer setArray[] =  intSet.toArray(new Integer[10]);
		return setArray[1];
	}	

	public static void main(String args[]){
		int arr[] ={7, -8, 9, 4, -1, 6, -2, 10, 11, 12};
		int result = SecondSmallestElement.secondSmallestElement(arr);
		System.out.println(result);
	}
}


//Find the Second Smallest Element in an Array
class SecondSmallestElementRev{
	public static int secondSmallestElement(int arr[]){
		Set<Integer> intSet = new TreeSet<>();
		for(int num : arr){
			intSet.add(num);
		}
		Integer arraySet[] = intSet.toArray(new Integer[0]);
		for(int i : arraySet){
			System.out.print(i+" ");
		}
		return arraySet[1];
	}	

	public static void main(String args[]){
		int arr[] ={7, 9, 4, 6, 10, 11, 12};
		int result = SecondSmallestElementRev.secondSmallestElement(arr);
		System.out.println("\n"+ result);
	}
}

//Ques 13 : Find the third smallest element in an array having distinct elements:-
class ThirdSmallestElement{
	public static int thirdSmallestElement(int arr[]){
		Set<Integer> intSet = new TreeSet<>();
		for(int num : arr){
			intSet.add(num);
		}
		Integer arraySet[] = intSet.toArray(new Integer[0]);
		return arraySet[2];
	}

	public static void main(String args[]){
		int arr[] ={7, 9, 9, 4, 5, 8, 2, 4, 6, 10, 11, 12};
		int result = ThirdSmallestElement.thirdSmallestElement(arr);
		System.out.println(result);//
	}
}


//Ques 13 : Find the third largest element in an array having distinct elements:-
class ThirdLargestElement{
	public static int thirdLargestElement(int arr[]){
		TreeSet<Integer> intSet = new TreeSet<>();
		for(int num : arr){
			intSet.add(num);
		}
		NavigableSet<Integer> navInt = intSet.descendingSet();	
		Integer arraySet[] = navInt.toArray(new Integer[0]);
		return arraySet[2];		
	}
	public static void main(String args[]){
		int arr[] ={7, 9, 9, 4, 5, 8, 2, 4, 6, 10, 11, 12};
		int result = ThirdLargestElement.thirdLargestElement(arr);				
		System.out.println(result);
	}

}


//Ques 14 : Find the the given largest element in an array:-
class FindGivenLargestElement{
	public static int largestElement(int arr[], int element){
		TreeSet<Integer> intSet = new TreeSet<>();
		for(int num : arr){
			intSet.add(num);
		}
		NavigableSet<Integer> navInt = intSet.descendingSet();
		Integer arraySet[] = navInt.toArray(new Integer[0]);	
		return arraySet[element - 1];
	}	

	public static void main(String args[]){
		int arr[] ={56, 68, 75, 86, 92, 48, 72, 69, 88, 59, 79};
		int result = FindGivenLargestElement.largestElement(arr, 5);				
		System.out.println(result);//6
	}
}


//Ques 15 : Find the the given smallest element in an array:-
class FindTheGivenSmallestElement{
	public static int givenSmallestElement(int arr[], int element){
		TreeSet<Integer> intSet = new TreeSet<>();
		for(int num : arr){
			intSet.add(num);
		}
		intSet.forEach(x -> System.out.print(x+" "));
		Integer arraySet[] = intSet.toArray(new Integer[0]);
		return arraySet[element -1];
	}	

	public static void main(String args[]){
		int arr[] ={56, 68, 75, 86, 92, 48, 72, 69, 88, 59, 79};
		int result = FindTheGivenSmallestElement.givenSmallestElement(arr, 5);
		System.out.println();
		System.out.println(result); // 4
	}
}


//Ques 16 : Find the total number of pairs in the array whose sum is equal to the given number:-
class NumberOfPairs{
	public static int numberOfPairs(int arr[], int sum){
		int pairs = 0;
		for(int i = 0; i < arr.length; i++){
			for(int j = i+1; j < arr.length; j++){
				if(arr[i] + arr[j] == sum){
					pairs++;
					arr[j] = 0;
				}
			}
		}
		return pairs;
	}
	public static void main(String args[]){
		int arr[] = {8, 7, 2, 3, 6, 4, 1, 5, 9, 8, 4, 6, 5, 2, 1};
		int result = NumberOfPairs.numberOfPairs(arr, 12);
		System.out.println(result);//5
	}
}

//Ques 17 : Find the pair in the array whose sum is maximum:-
class MaximumPair{
	public static String maxPair(int arr[]){
		String result = "";
		int firstNum = 0;
		int secNum = 0;
		int maxSum = 0;
		for(int i = 0; i < arr.length; i++){
			for(int j = i+1; j < arr.length; j++){
				if(arr[i] + arr[j] > maxSum){
					maxSum = arr[i] + arr[j];
					firstNum  = arr[i];
					secNum  = arr[j];
				}
			}
		}
		return firstNum +" & "+secNum ;
	}
	public static void main(String args[]){
		int arr[] = {80, 75, 16, 88, 18, 25, 36, 45, 55, 68, 75, 85, 90, 95};
		String result = MaximumPair.maxPair(arr);
		System.out.println(result);
	}
	
}


//Ques 18 : Find the triplets in the array whose sum is maximum:-
class MaximumTriplets{
	public static String maxTriplets(int arr[]){
		int firstNum = 0;
		int secNum = 0;
		int thirdNum = 0;
		int maxSum = 0;
		for(int i = 0; i < arr.length; i++){
			for(int j = i+1; j < arr.length; j++){
				for(int k = j+1; k < arr.length; k++){
					if(arr[i] + arr[j] + arr[k] > maxSum){
							maxSum = arr[i]+arr[j]+arr[k];
							firstNum = arr[i];
							secNum = arr[j];
							thirdNum = arr[k];
					}
				}
			}
		}
		return firstNum+", "+secNum+" & "+thirdNum;
	}
	public static void main(String args[]){
		int arr[] = {80, 75, 16, 88, 18, 25, 36, 89, 45, 55, 68, 75, 85, 90, 95};
		String result = MaximumTriplets.maxTriplets(arr);
		System.out.println(result);

	}
}

//Ques 19 : Count the no. of triplet whose sum is equal to the given value.
class NumberOfTriplets{
	public static int numberOfTriplets(int arr[], int sum){
		int triplets = 0;
		for(int i = 0; i < arr.length; i++){
			for(int j = i+1; j < arr.length; j++){
				for(int k = j+1; k < arr.length; k++){
					if(arr[i] + arr[j] + arr[k] == sum){
						triplets++;
						arr[j] = 0;
						arr[k] = 0;
					}
				}
			}
		}
		return triplets;
	}	
	public static void main(String args[]){
		int arr[] = {2, 6, 4, 4, 2, 8, 2, 9, 1, 5, 4, 5, 1};
		int result = NumberOfTriplets.numberOfTriplets(arr, 12);
		System.out.println(result);
	}
}


//Ques 20 : Given an integer array of 2 numbers. Swap the 2 given values using temporary variables:-
class SwapNumbers{
	public static int[] swapNumbers(int arr[]){
		int len = arr.length;
		for(int i = 0; i < (arr.length/2); i++){
			int temp = arr[i];
			arr[i] = arr[len -1 -i];
			arr[len -1 -i] = temp;
		}
		return arr;
	}
	public static void main(String args[]){
		int arr[] = {53, 96};
		int result[] = SwapNumbers.swapNumbers(arr);
		System.out.println(Arrays.toString(result));
	}
}


//Ques 21 : Given an integer array of 2 numbers. Swap the 2 given values using sum and difference method:-
class SwapNumbers2{
	public static int[] swapNumbers(int arr[]){	
		int res[] = new int[2];
		int sum = 0;
		int firstNum = 0;
		int secNum = 0;
		for(int i =0; i < arr.length; i++){
			for(int j = i+1; j < arr.length; j++){
				sum = arr[i] + arr[j];
				firstNum = sum - arr[i];
				secNum = sum - arr[j];
			}
		}
		res[0] = firstNum;
		res[1] = secNum;
		return res;
	}	

	public static void main(String args[]){
		int arr[]  = {53, 96};
		int result[] = SwapNumbers2.swapNumbers(arr);
		System.out.println(Arrays.toString(result));
	}
}

//Ques 22 : Show Reverse view of an array consisting of integer values:-
class ReverseAnArray{
	public static int[] reverse(int arr[]){
		for(int i = arr.length-1; i >=0 ; i--){
			System.out.print(arr[i]+ " ");
		}
		return arr;
	}
	public static void main(String args[]){
		int arr[] = {2, 6, 4, 4, 2, 8, 2, 9, 1, 5, 4, 5, 1};
		ReverseAnArray.reverse(arr);
		System.out.println(Arrays.toString(arr));
	}
}

//Ques 23 : Reverse an array consisting of integer values using another array:-
class ReverseAnArray2{
	public static int[] reverse(int arr[]){
		int result[] = new int[arr.length];
		int num = 0;
		for(int i = arr.length-1; i >=0; i--){
			result[num++] = arr[i];
		}
		return result;
	}
	public static void main(String args[]){
		int arr[] = {2, 6, 4, 4, 2, 8, 2, 9, 1, 5, 4, 5, 1};
		int result[] = ReverseAnArray2.reverse(arr);
		System.out.println(Arrays.toString(arr));
		System.out.println("-------------------------------------------");
		System.out.println(Arrays.toString(result));
		
	}
}


//Ques 24 : Reverse an array consisting of integer values in the same array:-
class ReverseAnArray3{
	public static int[] reverse(int arr[]){
		int len = arr.length;
		for(int i = 0; i < (arr.length/2); i++){
			int temp = arr[i];
			arr[i] = arr[len -1 -i];
			arr[len -1 -i] = temp;
		}
		return arr;
	}
	public static void main(String args[]){
		int arr[] = {2, 6, 4, 4, 2, 8, 2, 9, 1, 5, 4, 5, 1};
		int result[] = ReverseAnArray3.reverse(arr);
		System.out.println(Arrays.toString(arr));
		System.out.println("------------------------------------------------");
		System.out.println(Arrays.toString(result));
	}
}


//Ques 25 : Sort an array of integers:-
class ReverseSortTheArray{
	public static int[] sort(int arr[]){
		for(int i = 0; i < arr.length; i++){
			for(int j = i+1; j < arr.length; j++){
				if(arr[i] < arr[j]){
					int temp = arr[i];
					arr[i] = arr[j];
					arr[j] = temp;
				}
			}
		}
		return arr;
	}

	public static void main(String args[]){
		int arr[] = {2, 6, 4, 4, 2, 8, 2, 9, 1, 5, 4, 5, 1};
		int result[] = SortTheArray.sort(arr);
		System.out.println(Arrays.toString(arr));
		System.out.println(Arrays.toString(result));
	}
}


//Ques 26 : Reverse and sort an array consisting of integer values in the same array:-
class ReverseAndSort{
	public static int[] reverseAndSort(int arr[]){
		for(int i = 0; i < arr.length; i++){
			for(int j = i+1; j < arr.length; j++){
				if(arr[i] > arr[j]){
					int temp = arr[i];
					arr[i] = arr[j];
					arr[j] = temp;
				}
			}
		}
		int len = arr.length;
		for(int i = 0; i < (arr.length/2); i++){
			int temp = arr[i]; 
			arr[i] = arr[len -1 -i];
			arr[len -1 -i] = temp;
		}
		return arr;
	}
	public static void main(String args[]){
		int arr[] = {2, 6, 4, 4, 2, 8, 2, 9, 1, 5, 4, 5, 1};
		int result[] = ReverseAndSort.reverseAndSort(arr);
		System.out.println(Arrays.toString(arr));
		System.out.println("------------------------------------------------");
		System.out.println(Arrays.toString(result));
	}
}

//Very Important
//Ques 27 : Given an array of intergers. move all the even integers at the beginning of the array followed by all the odd integers. 
//The relative order of odd or even integers does not matter. Return any array that satisfy the condition:-
class SortingEvenAndOddElements{
	public static int[] sortingEvenAndOddElements(int arr[]){
		int len = arr.length;
		int i = 0;	
		int j = len -1;
		while(i < j){
			if(arr[i]%2 == 1 && arr[j]%2 == 0){
				int temp = arr[i];
				arr[i] = arr[j];
				arr[j] = temp;
				i++;
				j--;
			}
			if(arr[i] %2 == 0){
				i++;
			}
			if(arr[j] %2 == 1){
				j--;
			}
		}
		return arr;
	}
	public static void main(String args[]){
		int arr[] = {2, 6, 1, 5, 4, 0, 2, 5, 1, 8, 2, 9, 4};
		int result[] = SortingEvenAndOddElements.sortingEvenAndOddElements(arr);
		System.out.println(Arrays.toString(result));
	}
}


class SortingEvenAndOddElementsRev{
	public static int[] sortingEvenAndOddElementsRev(int arr[]){
		int len = arr.length;
		int i = 0;
		int j = len -1;
		while(i < j){
			if(arr[i] % 2 == 0){
				i++;
			}
			if(arr[j] % 2 == 1){
				j--;
			}
			if(arr[i] % 2 == 1 && arr[j] % 2 == 0){
				int temp = arr[i];
				arr[i] = arr[j];
				arr[j] = temp;
				i++;
				j--;
			}
		}
		return arr;
	}
	public static void main(String args[]){
		int arr[] = {9, 8, 1, 5, 7, 2, 6, 3, 1, 4, 9};
		int result[] = SortingEvenAndOddElementsRev.sortingEvenAndOddElementsRev(arr);
		System.out.println(Arrays.toString(result));
	}
}

class SortingEvenAndOddElementsRev2{
	public static int[] sortingEvenAndOddElementsRev(int arr[]){
		int len = arr.length;
		int i = 0;
		int j = len-1;
		while(i < j){
			if(arr[i] % 2 == 0){
				i++;
			}	
			if(arr[j] % 2 == 1){
				j++;
			}
			if(arr[i] % 2 == 1 && arr[j] % 2 == 0){
				int temp = arr[i];
				arr[i] = arr[j];
				arr[j] = temp;
				j--;
				i++;
			}
		}
		return arr;
	}
	public static void main(String args[]){
		int arr[] = {9, 8, 1, 5, 7, 2, 6, 3, 1, 4, 9};
		System.out.println(Arrays.toString(arr));
		int result[] = SortingEvenAndOddElementsRev2.sortingEvenAndOddElementsRev(arr);
		System.out.println(Arrays.toString(result));
	}
}

//Ques 28 : Given an integer array sort in non-decreasing(means increasing) order, return an array of the square of each number.
class SortAndSquare{
	public static int[] sortAndSquare(int arr[]){
		for(int i = 0; i < arr.length; i++){
			for(int j = i+1; j < arr.length; j++){
				if(arr[i] > arr[j]){
					int temp = arr[i];
					arr[i] = arr[j];
					arr[j] = temp;
					j--;
					i++;
				}
			}
		}
		for(int i = 0; i < arr.length; i++){
			arr[i] = arr[i] * 2;
		}
		return arr;
	}
	public static void main(String args[]){
		int arr[] = {9, 8, 1, 5, 7, 2, 6, 3, 1, 4, 9};
		System.out.println(Arrays.toString(arr));
		int result[] = SortAndSquare.sortAndSquare(arr);
		System.out.println(Arrays.toString(result));
	}
}

//Ques 29 : Write a program to remove an element from an arraylist.
class RemoveElement{
	public static void removeElement(){
		List<String> list = new ArrayList<>();
		list.add("Mango");
		list.add("Apple");
		list.add("Banana");
		list.add("Cherry");
		list.add("Grapes");
		list.add("Kiwi");
		list.add("Oranges");
		System.out.println("Before Removal : "+list);
		System.out.println("===========================================");
		list.remove("Mango");
		list.remove(5);
		System.out.println("Before Removal : "+list);

	}
	public static void main(String args[]){
		RemoveElement.removeElement();
	}
}


//Ques 30 : Sort an array consisting of only 0's and 1's.
class SortingZerosAndOnes{
	public static int[] sortingZerosAndOnes(int arr[]){
		int i = 0;
		int j = arr.length - 1;
		while(i < j){
			if(arr[i] == 0){
				i++;
			}	
			if(arr[j] == 1){
				j--;
			}
			if(arr[i] == 1 && arr[j] == 0){
				int temp = arr[i];
				arr[i] = arr[j];
				arr[j] = temp;
				j--;
				i++;
			}
		}
		return arr;
	}
	public static void main(String args[]){
		int arr[] = {1, 0, 1, 0, 0, 1, 1, 1, 0, 0, 0, 0, 1, 0};
		System.out.println(Arrays.toString(arr));
		int result[] = SortingZerosAndOnes.sortingZerosAndOnes(arr);
		System.out.println(Arrays.toString(result));
	}
}

//Very Important
//Ques 31 : Rotate the given array 'a' by k steps, where k is non-negative without using extra spaces.
//Note:- k can be greater than n as well.
class RotateTheArrayByKSteps{
	public static int[] rotateTheArrayByKSteps(int arr[], int k){
		int len = arr.length, j = 0;
		k = k % len;
		int ans[] = new int[len];
		for(int i = k; i< len; i++){
			ans[j++] = arr[i];
		}
		for(int i = 0; i < k; i++){
			ans[j++] = arr[i];
		}
		return ans;
	}	
	public static void main(String args[]){
		int arr[] = {9, 8, 1, 5, 7, 2, 6, 3, 1, 4, 9};
		System.out.println(Arrays.toString(arr));
		int result[] = RotateTheArrayByKSteps.rotateTheArrayByKSteps(arr, 20);
		System.out.println(Arrays.toString(result));
	}
}


class RotateTheArrayByKStepsRev{
	public static int[] rotateTheArrayByKStepsRev(int arr[], int k){
		int len = arr.length;
		int j = 0;
		k = k % len; 
		int ans[] = new int[len];
		for(int i = k; i < len; i++){
			ans[j++] = arr[i];
		}			
		for(int i = 0; i < k; i++){
			ans[j++] = arr[i];
		}
		return ans;
	}
	
	public static void main(String args[]){
		int arr[] = {1, 2, 3, 4, 5, 6, 7, 8, 9};
		System.out.println(Arrays.toString(arr));
		int result[] = RotateTheArrayByKStepsRev.rotateTheArrayByKStepsRev(arr, 2);
		System.out.println(Arrays.toString(result));
	}
}

class RotateTheArrayByKStepsRev2{
	public static int[] rotateTheArrayByKStepsRev(int arr[], int k){
		int len = arr.length;
		int j = 0;
		k = k % len;
		int ans[] = new int[len];
		for(int i = k; i < len; i++){
			ans[j++] = arr[i];
		}
		for(int i = 0; i < k; i++){
			ans[j++] = arr[i];
		}
		return ans;
	}
	public static void main(String args[]){
		int arr[] = {9, 8, 7, 6, 5, 4, 3, 2, 1};
		System.out.println(Arrays.toString(arr));
		int result[] = RotateTheArrayByKStepsRev2.rotateTheArrayByKStepsRev(arr, 4);
		System.out.println(Arrays.toString(result));
	}
}


//Ques 32 : Find the first and the last repeating no in a given array:- very important concept
class FirstAndLastRepeatingNumber{
	public static int firstRepeatingNumber(int arr[]){
		int num1 = 0;
		for(int i = 0; i < arr.length; i++){
			for(int j = i+1; j < arr.length; j++){
				if(arr[i] == arr[j]){
					num1 = arr[i];
					return num1; //Return Here
				}
			}
		}
		return num1;
	}
	public static int lastRepeatingNumber(int arr[]){
		int num2 = 0;
		for(int i = 0; i < arr.length; i++){
			for(int j = i+1; j < arr.length; j++){
				if(arr[i] == arr[j]){
					num2 = arr[i];
				}
			}
		}
		return num2;
	}
	
	public static void main(String args[]){
		int arr[] = {11, 18, 16, 17, 14, 15, 25, 24, 36, 40, 51, 25, 17};
		int a = FirstAndLastRepeatingNumber.firstRepeatingNumber(arr);
		int b = FirstAndLastRepeatingNumber.lastRepeatingNumber(arr);
		System.out.println("First : "+a);
		System.out.println("Last : "+b);
	}
}

//Ques 33 : Find the duplicates in an array and make another array of those:-
class DuplicateArray{
	public static int[] duplicateArray(int arr[]){
		int result[] = new int[arr.length/2];
		int k = 0;
		for(int i = 0; i < arr.length; i++){
			for(int j = i+1; j < arr.length; j++){
				if(arr[i] == arr[j]){
					result[k++] = arr[i];
				}
			}
		}
		return result;
	}
	public static void main(String args[]){
		int arr[] = {4, 5, 8, 7, 9, 2, 4, 5, 9, 3, 2, 4};
		System.out.println(Arrays.toString(arr));
		int res[] = DuplicateArray.duplicateArray(arr);
		System.out.println(Arrays.toString(res));
	}
}

//Ques 34 : Find the duplicates in an array and make another array of those (Distinct):-
class DuplicateDistinctArray{
	public static Integer[] duplicateArray(int arr[]){
		int result[] = new int[arr.length/2];
		int k = 0;
		for(int i = 0; i < arr.length; i++){
			for(int j = i+1; j < arr.length; j++){
				if(arr[i] ==arr[j])
					result[k++] = arr[i];
			}
		}
		Set<Integer> intSet = new LinkedHashSet<>();
		for(int num : result){
			intSet.add(num);
		}
		//Converting Set to Array
		//Integer ans[] = Arrays.copyOf(intSet.toArray(), intSet.size(), Integer[].class);
		Integer ans[] = intSet.stream().toArray(Integer[] :: new);
		return ans;
	}
	public static void main(String args[]){
		int arr[] = {4, 5, 8, 7, 9, 2, 4, 5, 9, 3, 2, 4};
		System.out.println(Arrays.toString(arr));
		Integer result[] = DuplicateDistinctArray.duplicateArray(arr);
		System.out.println(Arrays.toString(result));
	}
}

//Ques 35 : Move all the elements to one side of the array :-
class MoveAllTheNegatives{
	public static int[] moveAllTheNegatives(int arr[]){
		int len = arr.length;
		int i = 0;
		int j = len -1;
		while(i < j){
			if(arr[i] > 0){
				i++;
			}
			if(arr[j] < 0){
				j--;
			}
			if(arr[i] < 0 && arr[j] >0){
				int temp = arr[i];
				arr[i] = arr[j];
				arr[j] = temp;
				j--;
				i++;
			}
		}
		return arr;
	}
	
	public static void main(String args[]){
		int arr[] ={7, -8, 9, 4, -1, 6, -2, 10, -11, -12};
		System.out.println(Arrays.toString(arr));
		int result[] = MoveAllTheNegatives.moveAllTheNegatives(arr);
		System.out.println(Arrays.toString(result));
	}
}
