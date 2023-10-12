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

        String version = System.getProperty("project.version");

        assertThat(response.returnContent().toString(), Matchers.containsString(version));

    }


    @Test
    public void whenNotNullParameterReturnNullString() throws IOException {
        int port = Integer.getInteger("http.port", 8083);
        Response response = Request.Get("http://localhost:" +
                port +
                "/echo?echo=TestString").execute();

        assertThat(response.returnContent().toString(), Matchers.containsString("TestString"));

    }


}
