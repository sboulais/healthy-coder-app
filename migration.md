
### Historique des versions
| **Version** | **Date de sortie** | JDK |
| ----------- | ------------------ | --- |
| **JUnit 6** | 2025               | 17  |
| **JUnit 5** | 2016               | 8   |
| **JUnit 4** | 2006               | 5   |
| **JUnit 3** | avant 2006         |     |

De nombreuses applications utilisent encore JUnit 4, développé et maintenu entre 2006 et 2016, c'est-à-dire pendant 10 ans. Il est tout à fait possible de migrer de JUnit 4 vers JUnit 5 grâce au moteur JUnit Vintage, qui permet d'exécuter des tests JUnit 4 au sein de la plateforme JUnit 5. En revanche, l'inverse n'est pas possible.

Le moteur JUnit Vintage est déprécié et ne doit être utilisé que temporairement lors de la migration des tests vers JUnit 5 ou un autre framework de test prenant en charge nativement la plateforme JUnit.

### Différences entre JUnit 4 et JUnit 5
- Plusieurs annotation ont été renommées :

| **JUnit 4** | **JUnit 5** |
| ----------- | ----------- |
| @Before      | @BeforeEach       |
| @After  | @AfterEach        |
| @BeforeClass  | @BeforeAll        |
| @AfterClass  | @AfterAll |

- Les méthodes n'ont plus besoin d'être publique.
- Moins d'annotations paramétrées au profit des expressions lambda.
- Nouvelles annotation apportées avec JUnit 5 : @Nested et @RepeatedTest

### Liens
- https://docs.junit.org/6.0.3/migrating-from-junit4.html