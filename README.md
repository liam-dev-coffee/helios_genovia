# products

This project uses Quarkus. It utilises RestEasy Reactive as the REST provider. The JPA provider is Hibernate with Panache which gives us an interface based on the active record pattern.
I have included the type of endpoints that a Front End would use without those that we would not want to expose.

There is an OpenAPI specification endpoint at http://.localhost:8080/q/openapi and a swagger-ui built from that spec at http://localhost:8080/q/swagger-ui.


To run, from the command line in the root directory enter ```./mvnw quarkus:dev``` on Linux/Mac or ```mvnw.cmd quarkus:dev``` on Windows. This will start the application in Dev mode. 
This uses the Dev profile which will create an _InitTest_ endpoint to allow you to quickly enter the test data for the run through. Running the application with another profile will not create the endpoint.

## Test script
Start the application in Dev mode as mentioned above. Open a browser at <http://localhost:8080/q/swagger-ui>. Go to the [Init Test PUT endpoint](http://localhost:8080/q/swagger-ui/#/Init%20Test/put_init) and execute it.
This creates a product and three questions to go with it.

Go to the [Customer Resource POST endpoint](http://localhost:8080/q/swagger-ui/#/Customer%20Resource/post_customer). Enter the user details and execute. Username is the key so must be unique.

Go the the [Consultation Resource POST endpoint](http://localhost:8080/q/swagger-ui/#/Consultation%20Resource/post_consultation). Enter the consultation details (the username and product id, probably 1, created earlier) and execute. 

You can go to the [Consultation Question list endpoint](http://localhost:8080/q/swagger-ui/#/ConsultQuestionResource/get_consult_question_productId__id_) and enter the consultation id (likely 1) and execute to remind yourself of the questions created earlier. 
For the answer types listed we need to use different answer put endpoints.
N.B. you can check the [Results](http://localhost:8080/q/swagger-ui/#/Results/get_result__consultationId_) endpoint at any point after the consultation is created and the result will let us know if all the necessary information has not been added.

Go to the [Consultation Answer text endoint](http://localhost:8080/q/swagger-ui/#/Consult%20Answer%20Resource/put_consult_answer_text) and enter the consultation id (likely 1) the progression (1 again) and the answer text and execute. Repeat for answer 2 with 2 in progression field in the [Consultation Answer long endpoint](http://localhost:8080/q/swagger-ui/#/Consult%20Answer%20Resource/put_consult_answer_long).  Repeat for answer 3 with 3 in progression field in the [Consultation Answer boolean endpoint](http://localhost:8080/q/swagger-ui/#/Consult%20Answer%20Resource/put_consult_answer_boolean).

As mentioned before you can go to [Results](http://localhost:8080/q/swagger-ui/#/Results/get_result__consultationId_) at any time. Until all three questions are answered recommended will remain false. Once they are all answered the result will be based on the input.