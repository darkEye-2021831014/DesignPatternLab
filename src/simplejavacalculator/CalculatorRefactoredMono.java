package simplejavacalculator;

interface Strategy {
    Double calculate(Double num);
}

class Square implements Strategy {
    public Double calculate(Double num) {
        return num * num;
    }
}

class SquareRoot implements Strategy {
    public Double calculate(Double num) {
        return Math.sqrt(num);
    }
}

class OneDividedBy implements Strategy {
    public Double calculate(Double num) {
        return 1 / num;
    }
}

class cos implements Strategy {
    public Double calculate(Double num) {
        return Math.cos(Math.toRadians(num));
    }
}

class sin implements Strategy {
    public Double calculate(Double num) {
        return Math.sin(Math.toRadians(num));
    }
}

class tan implements Strategy {
    public Double calculate(Double num) {
        if (num == 0 || num % 180 == 0) {
            return 0.0;
        }
        if (num % 90 == 0.0 && num % 180 != 0.0) {
            return Double.NaN;
        }
        return Math.tan(Math.toRadians(num));
    }
}

class Log10 implements Strategy {
    public Double calculate(Double num) {
        return Math.log10(num);
    }
}

class Ln implements Strategy {
    public Double calculate(Double num) {
        return Math.log(num);
    }
}

class rate implements Strategy {
    public Double calculate(Double num) {
        return num / 100;
    }
}

class abs implements Strategy {
    public Double calculate(Double num) {
        return Math.abs(num);
    }
}

class MonoService {
    private Strategy strategy;

    public MonoService(Strategy strategy) {
        this.strategy = strategy;
    }

    public Double executeStrategy(Double num) {
        return strategy.calculate(num);
    }
}

// this is a dummy implimentation of Calculator.Java class
// calculateMono(MonoOperatorModes newMode, Double num)
// method. all other things remain same. only the changed part is here
public class CalculatorRefactoredMono {
    public Double calculateMono(MonoOperatorModes newMode, Double num, Strategy strategy) {
        MonoService monoService = new MonoService(strategy);
        return monoService.executeStrategy(num);
    }
}

// here we can just provide the stratagy neeeded like square, squareRoot etc.
// example method call from main method
// CalculatorRefactoredMono calculator = new CalculatorRefactoredMono();
// Double result = calculator.calculateMono(mode,num,new Square());
// Double result = calculator.calculateMono(mode,num,new SquareRoot());
// we can just define strategy and easily compute result.