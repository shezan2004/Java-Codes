import java.lang.*;
public class Food {
    private String name;
    private String ingrediants[] = {"" , "" ,"" , "" , ""};
    private double price;
    private float calories;

    public Food(){
        System.out.println("Default Constructor ");
    }

    public Food(String name, String[] element, double price, float calories){
        this.name = name;
      //  this.ingrediants = ingrediants;
        this.price = price;
        this.calories = calories;
        int j = 0; // Index of Element String Arry
        int i = 0; //Index of Ingredians
        while (i<5 && j < element.length) {
            if(this.ingrediants[i] == ""){
               this.ingrediants[i] = element[j];
               j++;
               i++;
            }
            else{
             i++;
            }
        }
        
    }

    public void setName(String name){
        this.name = name;
    }

    public void setIngrediants(String element[]){
       int j = 0;
       int i = 0;
       while (i<5 && j < element.length) {
           if(this.ingrediants[i] == ""){
              this.ingrediants[i] = element[j];
              j++;
              i++;
           }
           else{
            i++;
           }
       }
    }


    public void setPrice(double price){
        this.price = price;
    }

    public void setCalories(float calories){
        this.calories = calories;
    }

    public String getName(){
        return name;
    }

    public String[] getIngrediants(){
        return ingrediants;
    }

    public double getPrice(){
        return price;
    }

    public float getCalories(){
        return calories;
    }


    public void showDetails(){
       String[] arr = getIngrediants();
      
        System.out.println("Food Name: "+ getName());
      
        System.out.println("Price: "+getPrice());
        System.out.println("Calories: "+getCalories());
        
        System.out.println("Ingredians are:");
        for(int i = 0; i < arr.length; i++){
           System.out.println((i+1) + "." + arr[i]);
        }
    }

    public void removeIngredians(String ingrediant){
        for(int i = 0; i < this.ingrediants.length; i++){
            if(this.ingrediants[i].equals(ingrediant){
                 ingrediants[i] = "";
            }
        }
    }
 
public void addIngredians(String ingrediant){
    for(int i = 0; i < 5; i++){
        if(this.ingrediants[i] == ""){
             ingrediants[i] = ingrediant;
             break;
        }
    }
}

}