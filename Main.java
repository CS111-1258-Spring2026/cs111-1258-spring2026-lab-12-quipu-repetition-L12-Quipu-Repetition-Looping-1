

/********************************************
*	AUTHOR:	Catherine Walker
* COLLABORATORS: None
*	LAST MODIFIED:	3/26/2021
********************************************/

/********************************************
*	Quipu
*********************************************
*	PROGRAM DESCRIPTION:
*	A user will enter a number between 0 and 999 and this program will display the number as a quipu.
*********************************************
*	ALGORITHM:
*	WHILE user wants to repeat 
*		PROMPT user for number
*		READ number
*		CALC hundredsPlace = number / 100
*		CALC remainder = number % 100
*		CALC tensPlace = remainder / 10
*		CALC onesPlace = remainder % 10
*		CALL quipu method with place values as arguments
*		PROMPT user whether to make another
*		READ wantsAnother
*	END WHILE
*	OUTPUT end message
*********************************************/

public class Main
{

  /***** CONSTANT SECTION *****/

  public static void main(String[] args)
  {
    /***** DECLARATION SECTION *****/
    int userNumber;
		int onesPlace, tensPlace, hundredsPlace;
    char wantsAnother;

    /***** INITIALIZATION SECTION *****/
    userNumber = 0;
		onesPlace = tensPlace = hundredsPlace = 0;
    wantsAnother = 'Y';

    /***** INTRO SECTION *****/
    //System.out.println("Hello! This program turns any whole number between 0 and 999 into a digital Quipu.\n");

	do
    {
    	//INPUT SECTION
    	userNumber = UtilityBelt.readInt("Please enter a number between 0 and 999: ",0,999);

    	// PROCESSING SECTION
			onesPlace = ((userNumber % 100) % 10);
			tensPlace = (userNumber % 100) / 10;
			hundredsPlace = userNumber / 100;

			// OUTPUT SECTION
			System.out.printf("%-10s = %d%n", "Hundreds", hundredsPlace);
			System.out.printf("%-10s = %d%n", "Tens" , tensPlace);
			System.out.printf("%-10s = %d%n","Ones" , onesPlace);
			System.out.println();

    	System.out.println("Your quipu:");
    
    	Main.quipu(hundredsPlace, tensPlace, onesPlace);

			//update LCV
    	wantsAnother = UtilityBelt.readChar("\nWould you like to make another quipu? [Y/N]: ","YyNn");

    }while(wantsAnother == 'Y' || wantsAnother == 'y');

    //End message
    System.out.println("\nGoodbye!");
  }

  /***** STATIC METHODS *****/
	/**description*/
  public static void quipu(int hundreds, int tens, int ones)
  {
    UtilityBelt.printCentered(30,"___");
    UtilityBelt.printCentered(30,"|");
    Main.knotString(hundreds);
   
    UtilityBelt.printCentered(30,"|");
    Main.knotString(tens);
   
    UtilityBelt.printCentered(30,"|");
    Main.knotString(ones);
    
    UtilityBelt.printCentered(30,"|");
    UtilityBelt.printCentered(30,"\u203E");
  }

	/**description*/
	public static void knotString(int n)
	{
		for(int count = 0; count < n; count++)
		{
			UtilityBelt.printCentered(30,"*");
		}
	}
}
