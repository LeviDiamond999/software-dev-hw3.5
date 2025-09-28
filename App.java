import java.util.Scanner; //this lets us give prompts that can take an input
class Debug {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);//product of line 1. it is necessary to type this out in order to revieve inputs 
        System.out.println("Enter your yearly salary");//this line is prompting the user to give an input
        int salary = sc.nextInt(); // this line takes the input 
        System.out.println("Enter your yearly expenses"); //this line is prompting the user to give an input
        int expenses = sc.nextInt(); // this line takes the input. 
        //the lines above concerning the interger expenses has nothing to do with the rest of the code
        System.out.println("Enter the amount of people in your household"); //this line is prompting the user to give an input
        int people = sc.nextInt(); // this line takes the input 

        int additionalTaxReduction = 0; /*the number here is set to zero bc the starting tax reduction is zero. 
        as you start to fill requirements the number will either go up or down (depends on += or -=)*/
        for(int i = 0; i <= people; i++){ // this for loop is adding 2% for every person in your house
            additionalTaxReduction += 2;
        }

        int taxReduction = 0;/*the number here is set to zero bc the starting tax reduction is zero. 
        as you start to fill requirements the number will either go up or down (depends on += or -=)*/
        taxReduction += additionalTaxReduction; //this line adds the two types of tax reductions together.
        //additionalTaxReduction is +2% for every person in your house. taxReduction comes from the if else function below
        //taxReduction + additionalTaxReduction is the final amount taken off of your taxes as a percentage
        if(salary > 50000 && people > 3){//if you make more than 50000 and more than 3 people live in your house you get a 10% tax reduction
            taxReduction += 10; 
            System.out.println("You get a " +taxReduction+ "% reduction on taxes.");//this line tells you what the if statement gives you if you qualify
        } else if(salary > 30000 && people > 4){//if you make more than 30000 and more than 4 people live in your house you get a 9% tax reduction
            taxReduction += 9;
            System.out.println("You get a " + taxReduction+ "% reduction on taxes.");//this line tells you what the else if statement gives you if you qualify
        } else if(salary > 70000 && people > 2){//if you make more than 70000 and more than 2 people live in your house you get a 5% tax reduction
            taxReduction += 5;
            System.out.println("You get a " + taxReduction+ "% reduction on taxes.");//this line tells you what the else if statement gives you if you qualify
        } else {
            System.out.println("No applicable reduction on taxes found.");//if you do not satisfy either of the else if statements or the if statements this is what the output is
        }

    }
}