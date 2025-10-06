

###
Simple Spring Boot MCP (STDIO) example

depends on env variable:

    spring.ai.openai.api-key=sk-proj-xxxx


run with 

    ./gradlew bootRun


query with /chat endpoint

     curl http://localhost:8080/chat/explain+Bitcoin

    