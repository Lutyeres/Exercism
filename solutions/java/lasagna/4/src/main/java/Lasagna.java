public class Lasagna {
    public int expectedMinutesInOven(){    
        int ExpectedMinutesInOven = 40;
        return ExpectedMinutesInOven;
    }
    
    public int remainingMinutesInOven(int x ){
        int RemainingMinutesInOven = expectedMinutesInOven() - x;
        return RemainingMinutesInOven;
    }
    
    public int preparationTimeInMinutes(int x){
        int PreparationTimeInMinutes = x * 2;
        return PreparationTimeInMinutes;
    }

    public int totalTimeInMinutes(int x, int y){
        int TotalTimeInMinutes = preparationTimeInMinutes(x) + y;
        return TotalTimeInMinutes;
    }
}
