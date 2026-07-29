//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    String [] Months= {"MonthOne", "MonthTwo", "MonthThree"};
    int [][]WeightLost={{10,22,30},{20,5,20},{27,20,10}};
    String[] Gyms={"GymOne","GymTwo","GymThree"};

    int total=0;
    int average=0;
    int maximum=0;
    int minimum=0;

    System.out.println("Monthly Weight Loss For Gyms");
    System.out.println("*****************************************************************************************************************");
    System.out.println("Months             Month1             Month2             Month3");

    System.out.printf("%-19s", " ");
    for (int i=0; i<Months.length; i++){
        System.out.printf("%-19s", Months[i]);
    }

    System.out.println();
    for(int weight=0; weight<WeightLost.length; weight++){
        System.out.printf("%-19s", Gyms[weight]);
        for (int mass= 0; mass < WeightLost[weight].length; mass++){
            System.out.printf("%-19d", WeightLost[weight][mass]);

            total +=WeightLost[weight][mass];
            if(WeightLost[weight][mass]>average){
                average=WeightLost[weight][mass];
            }
            if(WeightLost[weight][mass]>maximum){
                maximum= WeightLost[weight][mass];
            }
            if(WeightLost[weight][mass]<minimum){
                minimum=WeightLost[weight][mass];
            }
        }
        System.out.println();
    }
    System.out.println("*****************************************************************************************************************");
    System.out.println("Total Weight lost:"+total);
    System.out.println("Average weight lost:"+average);
    System.out.println("Maximum weight lost:"+maximum);
    System.out.println("Minimum weight lost"+minimum);
    System.out.println("*****************************************************************************************************************");
}
