package simplejavacalculator;

interface Strategy {
    Double calculate(Double num1, Double num2);
}

class AddStrategy implements Strategy {
    public Double calculate(Double num1, Double num2) {
        if (num2 != 0) {
            return num1 + num2;
        }
        return num1;
    }
}

class SubtractStrategy implements Strategy {
    public Double calculate(Double num1, Double num2) {
        return num1 - num2;
    }
}

class multiplyStrategy implements Strategy {
    public Double calculate(Double num1, Double num2) {
        return num1 * num2;
    }
}

class DevideStrategy implements Strategy {
    public Double calculate(Double num1, Double num2) {
        return num1 / num2;
    }
}

class PowerStrategy implements Strategy {
    public Double calculate(Double num1, Double num2) {
        return Math.pow(num1, num2);
    }
}

class calculationService {
    private Strategy strategy;

    public void setStrategy(Strategy strategy) {
        this.strategy = strategy;
    }

    public Double executeStrategy(Double num1, Double num2) {
        return strategy.calculate(num1, num2);
    }
}

// this is a dummy implimentation of Calculator.Java class calculateBiImpl()
// method. all other things remain same. only the changed part is here

public class CalculatorRefactoredBi {
    public Double calculateBiImpl(Double num1, Double num2, Strategy strategy) {
        return strategy.calculate(num1, num2);
    }
}
// here we can just provide the stratagy neeeded like add, subtract etc.
// example method call from main method
// CalculatorRefactoredBi calculator = new CalculatorRefactoredBi();
// Double result = calculator.calculateBiImpl(num1, num2, new AddStrategy());
// Double result = calculator.calculateBiImpl(num1, num2, new
// multiplyStrategy());
// we can just define strategy and easily compute result.