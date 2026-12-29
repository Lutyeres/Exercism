class ArmstrongNumbers {

    
    boolean isArmstrongNumber(int numberToCheck) {

        int numberToCheckLast = numberToCheck;
        int quant = 0;
        int soma = 0;

        while (numberToCheckLast > 0){
            numberToCheckLast = numberToCheckLast / 10;
            quant++;
        }

        numberToCheckLast = numberToCheck;

        for(int i = 0; i < quant ; i++) {
            int ultDigito = numberToCheck % 10;
            numberToCheck = numberToCheck / 10;
            soma += Math.pow(ultDigito, quant);
        }
            
        return soma == numberToCheckLast;
        
    }

}
