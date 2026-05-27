 package day1;

/*
it is util for controllers 

    private static final ObjectMapper mapper = createObjectMapper();


lets add the object mapper
private static ObjectMapper createObjectMapper(){
ObjectMapper mapper = new ObjectMapper();
mapper.configure(SerializationFeature.WRITE_DURATIONS_AS_TIMESTAMPS,false);
mapper.setSerializationInclusion(JsonInclude.Include.NON_EMPTY);
mapper.registerModule(new JavaTimeModule());
return mapper.writeValueAsBytes(object);
}

convert object to json byte array

static byte[] convertObjecttoJsonBytes(Object object) throws IOException{
return mapper.writeValueasBytes(object);
}

     * Verifies the equals/hashcode contract on the domain object.

public static <T> void equalsVerifier(Class<T> clazz) throws Exception{
T obj2 = clazz.getConstructor().newInstance();
asserThat(obj2.toString()).isNotNull();
asserThat(obj2.isEqualto(obj2));
assertThat(obj2.hasSameHashCodeAs(obj2));

now testing with the instance of other class
Object obj4 = new Object();
assertThat(obj2).isNotEqualTo(obj4));
assertThat(obj2).isNotEqualTo(null);

T obj5 = clazz.getConstructor().newInstance();
assertThat(obj2).isNotEqualsTo(obj5));
 assertThat(domainObject1).hasSameHashCodeAs(domainObject2);

}


integration tests


package com.parolaraul.recipeapi;

import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Base composite annotation for integration tests.

@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@SpringBootTest(classes = {Application.class})
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_CLASS)
public @interface IntegrationTest {
}


for testing the valid api key and using it properly
testValidApiKey()
httpServletRequest and httpServletResponse
httpServletRequest rq = mock(httpServletRequest.class)
httpServletResponse rs = mock(httpServletResponse.class)
FilterChain same bro

when(request.getHeader("X-API_KEY")).thenReturn("valid-api-key");
when(applicationProperties.getApiKey()).thenReturn("valid-api-key");

authenticationFilter.doFilter(req,resp,filterChain);
verify(filterChain, times(1)).doFilter(request, response);


check for invaid api key
same req,res and filterchain

PrintWriter writer = mock(PrintWriter.class);
same when(request.getHeader("X-api-key")).thenReturn(null);
when(applicationProperties.getApiKey()).thenReturn("valid-api-key");
when(response.getWriter()).thenReturn(writer);

check for the test missing api key

authenticationFilter.doFilter(req,res,filerChain);
verify(res,times(1)).setStatus(HttpServletResponse.SC_AUTHORIZED);
verify(res,times(1)).setContentType("application/json");
verify(writer,times(1)).flush();
verify(writer,times(1)).close();
        verify(filterChain, times(1)).doFilter(request, response);

        


*/



class TestUtil {

    public static void main(String[] args) {
        
    }
    
}