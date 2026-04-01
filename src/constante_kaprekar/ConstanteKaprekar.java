package constante_kaprekar;

import java.util.Arrays;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class ConstanteKaprekar {
	
	public static void main(String[] args) throws IOException
	{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

		int numberQuantity = Integer.parseInt(br.readLine().trim());

		int numberToEvaluate = 0;
		int result = 0;

		for(int i = 0; i<numberQuantity; i++) {
			numberToEvaluate = Integer.parseInt(br.readLine().trim());
			result = findKaprekarConstantResult(numberToEvaluate);
			System.out.println(result);
		}
	}
	
	private static int findKaprekarConstantResult(int numberToEvaluate)
	{
		if(numberToEvaluate == 6174)
			return 0;
		
		String baseNumber = pad4(numberToEvaluate);
		String revertedNumber = "";
		String orderedNumber = "";
		
		orderedNumber = orderAsc(baseNumber.toCharArray());
		revertedNumber = revertCharArray(orderedNumber.toCharArray());
		
		return kaprekarConstant( Integer.parseInt(orderedNumber), Integer.parseInt(revertedNumber), 1 );
	}
	
	private static String revertCharArray(char[] numberCharArray)
	{
		int length = numberCharArray.length;
		int j = 0;
		char[] newArray = numberCharArray.clone();

		for(int i = length-1; i>=0;i--) {
			newArray[j] = numberCharArray[i];
			j++;
		}
		return new String(newArray);
	}
	
	private static String orderAsc(char[] numberCharArray)
	{
		Arrays.sort(numberCharArray);
		return new String(numberCharArray );
	}
	
	public static int kaprekarConstant(int number, int revertedNumber, int cycles)
	{
		if(number == revertedNumber)
			return 8;

		if(number < revertedNumber){
			int aux = number;
			number = revertedNumber;
			revertedNumber = aux;
		}

		int res = number - revertedNumber;

		if(res == 6174)
			return cycles;

		String orderedStringNumber = orderAsc( pad4(res).toCharArray() );
		int orderedNumber = Integer.parseInt( orderedStringNumber );
		int reverted = Integer.parseInt( revertCharArray( orderedStringNumber.toCharArray() ) );
		return kaprekarConstant(orderedNumber, reverted, cycles+1);
	}
	
	private static String pad4(int n)
	{
		if(n >= 1000) return String.valueOf(n);
		if(n >= 100)  return "0" + n;
		if(n >= 10)   return "00" + n;
		return "000" + n;
	}
}
