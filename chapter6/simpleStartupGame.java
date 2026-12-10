import java.util.ArrayList;
import java.util.Scanner;

public class simpleStartupGame {
    public static void main(String [] args){ 
        
        int numOfGuesses = 0;
        
        gameHelper helper = new gameHelper();
        
        Startup theStartup = new Startup();
        
        //To generate the ramdom number...................
        int randomNum = (int) (Math.random() * 5);
        int [] location = {randomNum, randomNum+1, randomNum+2 };
        
        // To print the random numbers..................
        for(int nummm : location){
            System.out.println(nummm);
        }
        
        theStartup.SetLocationCells(location);

        boolean isAlive = true;
        while (isAlive) {
            int guess = helper.getUserInput("Enter the number ");

            String result = theStartup.checkYoureself(guess);
            numOfGuesses++;

            if(result.equals("kill")){
                isAlive = false ;
                
                System.out.println("you took " +numOfGuesses +" gusses");
            }
            
        }
    }
}

class Startup{
    private ArrayList<String> locationCells;
    

    public void SetLocationCells(ArrayList<String> locs){
        locationCells = locs ; 
    }

    public String checkYoureself(String userInput){
        String result = "miss";
        int index = locationCells.indexOf(userInput);

        if(index >= 0){
            locationCells.remove(index);

            if(locationCells.isEmpty()){
                result = "kill";
            } else{
                result = "hit";
            }
        } 
            return result;
        } 
}

 class gameHelper{
    public int getUserInput(String prompt){
        System.out.print(prompt +" : ");
        Scanner scanner = new Scanner(System.in);
        int value = scanner.nextInt();
        return value ;
    }
}

// These will not run because it has to be type error in it we give in different data0type and it take input as different data type.............
