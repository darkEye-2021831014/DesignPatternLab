package simplejavacalculator;

interface Strategy {
    int manupulate(int a, int b);
}

class AndOperation implements Strategy {
    public int manupulate(int a, int b) {
        return a & b;
    }
}

class OrOperation implements Strategy {
    public int manupulate(int a, int b) {
        return a | b;
    }
}

class XorOperation implements Strategy {
    public int manupulate(int a, int b) {
        return a ^ b;
    }
}

class NotOperation implements Strategy {
    public int manupulate(int a, int b) {
        return ~a;
    }
}

class leftShiftOperation implements Strategy {
    public int manupulate(int a, int b) {
        return a << b;
    }
}

class rightShiftOperation implements Strategy {
    public int manupulate(int a, int b) {
        return a >> b;
    }
}

class BitService {
    private Strategy strategy;

    public void setStrategy(Strategy strategy) {
        this.strategy = strategy;
    }

    public int executeStrategy(int a, int b) {
        return strategy.manupulate(a, b);
    }
}

public class BitwiseCalculator {
    public static void main(String[] args) {
        BitService bitService = new BitService();

        bitService.setStrategy(new AndOperation());
        System.out.println("AND Operation: " + bitService.executeStrategy(5, 3));

        bitService.setStrategy(new OrOperation());
        System.out.println("OR Operation: " + bitService.executeStrategy(5, 3));

        bitService.setStrategy(new XorOperation());
        System.out.println("XOR Operation: " + bitService.executeStrategy(5, 3));

        bitService.setStrategy(new NotOperation());
        System.out.println("NOT Operation: " + bitService.executeStrategy(5, 0));

        bitService.setStrategy(new leftShiftOperation());
        System.out.println("Left Shift Operation: " + bitService.executeStrategy(5, 1));

        bitService.setStrategy(new rightShiftOperation());
        System.out.println("Right Shift Operation: " + bitService.executeStrategy(5, 1));
    }
}

// this implimentation shows. how will this bitwise calculator behave using
// strategy pattern. we can also use this in UI with added button for proper
// integration.
