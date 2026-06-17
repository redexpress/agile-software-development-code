package io.github.redexpress.asd.ch6;

public class Game {
    public int score() {
        return scoreForFrame(itsCurrentFrame);
    }

    public Game add(int pins) {
        itsScorer.addThrow(pins);
        adjustCurrentFrame(pins);
        return this;
    }

    public int scoreForFrame(int theFrame) {
        return itsScorer.scoreForFrame(theFrame);
    }

    private void adjustCurrentFrame(int pins) {
        if (lastBallInFrame(pins)) {
            advanceFrame();
        } else {
            firstThrowInFrame = false;
        }
    }

    private void advanceFrame() {
        itsCurrentFrame = Math.min(10, itsCurrentFrame + 1);
    }

    private boolean lastBallInFrame(int pins) {
        return strike(pins) || !firstThrowInFrame;
    }

    private boolean strike(int pins) {
        return firstThrowInFrame && pins == 10;
    }


    private int itsCurrentFrame = 0;
    private Scorer itsScorer = new Scorer();
    private boolean firstThrowInFrame = true;
}
