package PracticeProblem08;
class Restaurant
{
    double calculateTotalBill(double foodPrice) {
        return foodPrice + foodPrice * 0.10;
    }

    int estimateDeliveryTime() {
        return 40;
    }
}

class FastFoodRestaurant extends Restaurant {
    @Override
    double calculateTotalBill(double foodPrice) {
        return foodPrice + foodPrice * 0.15;
    }

    @Override
    int estimateDeliveryTime() {
        return 20;
    }
}

class FineDiningRestaurant extends Restaurant {
    @Override
    int estimateDeliveryTime() {
        return 60;
    }
}

public class RestaurantDemo {
    public static void main(String[] args)
    {
        Restaurant standard = new Restaurant();
        Restaurant fastFood = new FastFoodRestaurant();
        Restaurant fineDining = new FineDiningRestaurant();
        double foodPrice = 100;

        System.out.printf("Standard: %.2f, %d minutes%n",
                standard.calculateTotalBill(foodPrice), standard.estimateDeliveryTime());
        System.out.printf("Fast food: %.2f, %d minutes%n",
                fastFood.calculateTotalBill(foodPrice), fastFood.estimateDeliveryTime());
        System.out.printf("Fine dining: %.2f, %d minutes%n",
                fineDining.calculateTotalBill(foodPrice), fineDining.estimateDeliveryTime());
    }
}

