package io.github.redexpress.asd.ch5;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class GeneratePrimesTest {

    @Test
    void generatePrimes() {
        int[] result = GeneratePrimes.generatePrimes(0);
        assertThat(result.length).isEqualTo(0);

        result = GeneratePrimes.generatePrimes(2);
        assertThat(result.length).isEqualTo(1);
        assertThat(result[0]).isEqualTo(2);

        result = GeneratePrimes.generatePrimes(3);
        assertThat(result.length).isEqualTo(2);
        assertThat(result[0]).isEqualTo(2);
        assertThat(result[1]).isEqualTo(3);

        result = GeneratePrimes.generatePrimes(100);
        assertThat(result.length).isEqualTo(25);
        assertThat(result[24]).isEqualTo(97);
    }
}