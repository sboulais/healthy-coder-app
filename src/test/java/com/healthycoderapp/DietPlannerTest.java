package com.healthycoderapp;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DietPlannerTest {

    // Ne jamais directement initialiser une propriété utilisée pour faire des tests,
    // parce que les tests unitaires doivent être indépendants les uns des autres.
    // A la place, il faut utiliser la méthode setUp ci-dessous. A chaque test,
    // une nouvelle instance de DietPlanner sera créée.
    private DietPlanner dietPlanner;

    @BeforeEach
    void setUp() {
        // Méthode invoquée avant chaque test :
        dietPlanner = new DietPlanner(20,30,50);
    }

    @AfterEach
    void tearDown() {
        System.out.println("Tear down called");
    }

    @Test
    void should_ReturnCorrectDietPlan_When_CorrectCoder() {

        // given
        Coder coder = new Coder(1.82, 75.0, 26, Gender.MALE);
        DietPlan expected = new DietPlan(2202, 110, 73, 275);

        // when
        DietPlan actual = dietPlanner.calculateDiet(coder);

        // then
        assertAll(
                () -> assertEquals(actual.getCalories(), expected.getCalories()),
                () -> assertEquals(actual.getProtein(), expected.getProtein()),
                () -> assertEquals(actual.getFat(), expected.getFat()),
                () -> assertEquals(actual.getCarbohydrate(), expected.getCarbohydrate())
        );
    }

    // Répète le test 10 fois
    @RepeatedTest(10)
    void should_ReturnCorrectDietPlan_When_CorrectCoder_Repeated() {

        // given
        Coder coder = new Coder(1.82, 75.0, 26, Gender.MALE);
        DietPlan expected = new DietPlan(2202, 110, 73, 275);

        // when
        DietPlan actual = dietPlanner.calculateDiet(coder);

        // then
        assertAll(
                () -> assertEquals(actual.getCalories(), expected.getCalories()),
                () -> assertEquals(actual.getProtein(), expected.getProtein()),
                () -> assertEquals(actual.getFat(), expected.getFat()),
                () -> assertEquals(actual.getCarbohydrate(), expected.getCarbohydrate())
        );
    }
}