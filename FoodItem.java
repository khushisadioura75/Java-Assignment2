public class FoodItem{
    int itemID;
    String itemName;
    double price;
    static String cafeteriaName="UCampus Cafeteria";
    static double serviceCharge=10.0;
    static int totalFooditem=0;

    void addFoodItem(int id, String name, double p){
        itemID= id;
        itemName= name;
        price= p;
        totalFooditem++;

    }

    double calculateFinalPrice(){
        double Finalprice= price+(price*serviceCharge/100);
        return Finalprice;

    }

    void displayItemDetails(){
        System.out.println("Item Id: "+itemID);
        System.out.println("Item name: "+itemName);
        System.out.println("Original price: "+price);
        System.out.println("Final price: "+calculateFinalPrice());
        System.out.println();


    }

    static void changeServiceCharge(double newCharge){
        serviceCharge=newCharge;
    }
    
    static void displayCafeteriaDetails(){
        System.out.println(cafeteriaName);
        System.out.println(totalFooditem);
        System.out.println(serviceCharge);


    }
    
}
