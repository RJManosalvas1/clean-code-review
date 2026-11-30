# clean-code-review (Grupo 10)

## Ejecucion de los tres plugins 
    mvn clean test                     
    mvn org.pitest:pitest-maven:mutationCoverage   
    mvn spotless:check                 
    mvn javadoc:javadoc                
    mvn compile && java -cp target/classes SalesReview
