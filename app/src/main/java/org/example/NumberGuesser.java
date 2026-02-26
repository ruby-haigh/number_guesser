package org.example;

public class NumberGuesser {
    int secretNumber;

    public NumberGuesser(int secretNumber) {
        this.secretNumber = secretNumber;
    }
    public String guess(int number) {
        if (this.secretNumber == number) {
            return "Yay! You got it!";
        }
        else if (this.secretNumber > number) {
            return "higher";
        }else {
            return "lower";
        }
    }
}
