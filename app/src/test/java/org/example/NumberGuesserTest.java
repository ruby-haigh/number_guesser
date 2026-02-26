package org.example;
import org.junit.Assert;
import org.junit.Test;


public class NumberGuesserTest {
    @Test
    public void testGuessingTooLowReturnsHigher() {
        NumberGuesser game = new NumberGuesser(10);
        String actual = game.guess(5);
        Assert.assertEquals("higher", actual);
    }
    @Test
    public void testGuessingTooHighReturnsLower() {
        NumberGuesser game = new NumberGuesser(10);
        String actual = game.guess(11);
        Assert.assertEquals("lower", actual);
    }
    @Test
    public void testGuessingCorrect() {
        NumberGuesser game = new NumberGuesser(10);
        String actual = game.guess(10);
        Assert.assertEquals("Yay! You got it!", actual);
    }
}
