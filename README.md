# clean-code-review (Grupo 10)

Versiones: `git checkout v1-original` (codigo original) y `git checkout v2-refactorizado`.

## Ejecucion de los tres plugins (hacerlo en cada version y guardar capturas)
    mvn clean test                     # pruebas (solo v2 tiene tests)
    mvn org.pitest:pitest-maven:mutationCoverage   # PIT -> target/pit-reports/
    mvn spotless:check                 # Spotless (si falla: mvn spotless:apply)
    mvn javadoc:javadoc                # Javadoc/doclint -> target/reports/apidocs
    mvn compile && java -cp target/classes SalesReview
