package lsz.servlet;

import org.apache.http.client.fluent.Request;
import org.apache.http.client.fluent.Response;
import org.hamcrest.Matchers;
import org.junit.*;

import java.io.IOException;
import java.util.Date;

import static org.junit.Assert.assertThat;


public class EchoIT {


    @Test
    public void whenNullParameterReturnNullString() throws IOException {
        int port = Integer.getInteger("http.port", 8083);
        Response response = Request.Get("http://localhost:" +
                port +
                "/echo").execute();

        assertThat(response.returnContent().toString(), Matchers.containsString("null"));

    }

    public static void main(String[] args) {
        float num1 = 20F, num2 = 10F, result;
        result = num1 * num2;
        System.out.println(result);
    }
}
