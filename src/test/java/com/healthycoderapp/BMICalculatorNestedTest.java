package com.healthycoderapp;

import org.junit.jupiter.api.*;
import org.junit.jupiter.api.condition.DisabledOnOs;
import org.junit.jupiter.api.condition.OS;
import org.junit.jupiter.api.function.Executable;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assumptions.assumeTrue;

class BMICalculatorNestedTest {

    private String environment = "prod";

    @BeforeEach
    void setUp() {
        // Méthode exécutée avant chaque test.
    }

    @AfterEach
    void tearDown() {
        // Méthode exécutée après chaque test.
    }

    @BeforeAll
    static void beforeALl() {
        // Méthode executée une fois avant tous les test.
        // Souvent utile pour les opérations coûteuses.
    }

    @AfterAll
    static void afterALl() {
        // Méthode executée une fois après tous les test
    }

    @Nested
    @DisplayName("Test method idDietRecommended")
    class idDietRecommendedTest {

        @Test
        @DisplayName("Should return true when diet is recommended")
        void should_ReturnTrue_When_DietRecommended() {

            // given (les conditions initiales du test)
            double weight = 105.0;
            double height = 1.94;

            // when (invocation de la méthode testée + stockage du résultat)
            boolean actual = BMICalculator.isDietRecommended(weight, height);

            // then (l'affirmation, le résultat attendu)
            assertTrue(actual);
        }

        @Test
        void should_ReturnFalse_When_DietNotRecommended() {

            // given
            double weight = 93.0;
            double height = 1.94;

            // when
            boolean actual = BMICalculator.isDietRecommended(weight, height);

            // then
            assertFalse(actual);
        }

        @Test
        void should_ThrowArithmeticException_When_HeightZero() {

            // given
            double weight = 93.0;
            double height = 0.0;

            // when
            // Pour ne pas interrompre le test avec une exception, on récupère un
            // executable qui sera executé au moment de la vérification.
            Executable executable = () -> BMICalculator.isDietRecommended(weight, height);

            // then
            assertThrows(ArithmeticException.class, executable);
        }

        @ParameterizedTest
        @ValueSource(doubles = {89.0, 95.0, 110.0})
        void should_ReturnTrue_When_DietRecommended_ValueSourceParameterized(double coderWeight) {

            // given (les conditions initiales du test)
            double weight = coderWeight;
            double height = 1.72;

            // when (invocation de la méthode testée + stockage du résultat)
            boolean actual = BMICalculator.isDietRecommended(weight, height);

            // then (l'affirmation, le résultat attendu)
            assertTrue(actual);
        }

        // Dans l'annotation @ParameterizedTest, l'attribut name sert à améliorer l'affichage dans le
        // résultat du test.
        @ParameterizedTest(name = "weight = {0} ; height = {1}")
        @CsvSource(value = {"89.0, 1.72", "95.0, 1.75", "110.0, 1.78"})
        void should_ReturnTrue_When_DietRecommended_CsvSourceParameterized(double coderWeight, double coderHeight) {

            // given (les conditions initiales du test)
            double weight = coderWeight;
            double height = coderHeight;

            // when (invocation de la méthode testée + stockage du résultat)
            boolean actual = BMICalculator.isDietRecommended(weight, height);

            // then (l'affirmation, le résultat attendu)
            assertTrue(actual);
        }

        @ParameterizedTest(name = "weight = {0} ; height = {1}")
        @CsvFileSource(resources = "/diet-recommended-input-data.csv", numLinesToSkip = 1)
        void should_ReturnTrue_When_DietRecommended_CsvSourceFileParameterized(double coderWeight, double coderHeight) {

            // given (les conditions initiales du test)
            double weight = coderWeight;
            double height = coderHeight;

            // when (invocation de la méthode testée + stockage du résultat)
            boolean actual = BMICalculator.isDietRecommended(weight, height);

            // then (l'affirmation, le résultat attendu)
            assertTrue(actual);
        }
    }

    @Nested
    @DisplayName("Test method findCoderWithWorstBMITest")
    class findCoderWithWorstBMITest {
        @Test
        void should_ReturnCoderWithWorstBMI_When_CoderListNotEmpty() {

            // given
            List<Coder> coders = new ArrayList<>();
            coders.add(new Coder(1.80, 60.0));
            coders.add(new Coder(1.82, 98.0)); // <- the worst
            coders.add(new Coder(1.82, 64.7));

            // when
            Coder coderWithWorstBMI = BMICalculator.findCoderWithWorstBMI(coders);

            // then
            assertAll(
                    () -> assertEquals(coderWithWorstBMI.getHeight(), 1.82),
                    () -> assertEquals(coderWithWorstBMI.getWeight(), 98.0)
            );
        }

        @Test
        @DisabledOnOs(OS.WINDOWS)
        void should_ReturnNull_When_CoderListEmpty() {

            // given
            List<Coder> coders = new ArrayList<>();

            // when
            Coder coderWithWorstBMI = BMICalculator.findCoderWithWorstBMI(coders);

            // then
            assertNull(coderWithWorstBMI);
        }

        @Test
        @Disabled
        void should_ReturnCoderWithWorstBMIIn100Ms_When_CoderListHas10000Elements() {

            // Execute le test seulement sur une machine de production
            assumeTrue(environment.equals("prod"));

            // given
            List<Coder> coders = new ArrayList<>();
            for (int i = 0; i < 10000; i++) {
                coders.add(new Coder(1.80 + i, 60.0 + i));
            }

            // when
            Executable executable = () -> BMICalculator.findCoderWithWorstBMI(coders);

            // then
            assertTimeout(Duration.ofMillis(100), executable);
        }
    }

    @Nested
    @DisplayName("Test method getBMIScoresTest")
    class getBMIScoresTest {

        @Test
        void should_ReturnCorrectBMIScoreArray_When_CoderListNotEmpty() {

            // given
            List<Coder> coders = new ArrayList<>();
            coders.add(new Coder(1.80, 60.0));
            coders.add(new Coder(1.82, 98.0)); // <- the worst
            coders.add(new Coder(1.82, 64.7));
            double[] expected = {18.52, 29.59, 19.53};

            // when
            double[] bmiScores =  BMICalculator.getBMIScores(coders);

            // then
            assertArrayEquals(expected, bmiScores);
        }
    }
}