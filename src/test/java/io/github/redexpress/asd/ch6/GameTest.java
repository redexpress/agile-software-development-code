package io.github.redexpress.asd.ch6;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class GameTest {
    Game g;
    @BeforeEach
    void setup() {
        g = new Game();
    }

    @Test
    void twoThrowsNoMark() {
        g.add(5).add(4);
        assertThat(g.score()).isEqualTo(9);
    }

    @Test
    void fourThrowsNoMark() {
        g.add(5).add(4).add(7).add(2);
        assertThat(g.score()).isEqualTo(18);
        assertThat(g.scoreForFrame(1)).isEqualTo(9);
        assertThat(g.scoreForFrame(2)).isEqualTo(18);
    }

    void simpleSpare() {
        g.add(3).add(7)
                .add(3);
        assertThat(g.scoreForFrame(1)).isEqualTo(13);
    }

    @Test
    void simpleFrameAfterSpare() {
        g.add(3).add(7)
                .add(3).add(2);
        assertThat(g.score()).isEqualTo(18);
        assertThat(g.scoreForFrame(1)).isEqualTo(13);
    }

    @Test
    void simpleStrike() {
        g.add(10)
                .add(3).add(6);
        assertThat(g.scoreForFrame(1)).isEqualTo(19);
        assertThat(g.score()).isEqualTo(28);
    }

    @Test
    void perfectGame() {
        for(int i = 0; i < 12; i++) {
            g.add(10);
        }
        assertThat(g.score()).isEqualTo(300);
    }

    @Test
    void endOfArray() {
        for(int i = 0; i < 9; i++) {
            g.add(0).add(0);
        }
        g.add(2).add(8).add(10);
        assertThat(g.score()).isEqualTo(20);
    }

    @Test
    void samplerGame() {
        g.add(1).add(4)
                .add(4).add(5)
                .add(6).add(4)
                .add(5).add(5)
                .add(10)
                .add(0).add(1)
                .add(7).add(3)
                .add(6).add(4)
                .add(10)
                .add(2).add(8)
                .add(6);
        assertThat(g.score()).isEqualTo(133);
    }

    @Test
    void heartBreak() {
        for(int i = 0; i < 11; i++) {
            g.add(10);
        }
        g.add(9);
        assertThat(g.score()).isEqualTo(299);
    }

    @Test
    void tenthFrameSpare() {
        for(int i = 0; i < 9; i++) {
            g.add(10);
        }
        g.add(9).add(1).add(1);
        assertThat(g.score()).isEqualTo(270);
    }
}