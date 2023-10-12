package lsz.servlet;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class Echo extends HttpServlet {

    private final Properties versionProperties;
    public Echo() throws IOException {
        InputStream stream = this.getClass().getResourceAsStream("version.properties");
        Properties props = new Properties();
        props.load(stream);
        this.versionProperties = props;
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {

        String echo = req.getParameter("echo");
        resp.getWriter().println((echo!=null)
                        ? echo
                        : "Versión: " + versionProperties.get("project.version"));
        resp.setStatus(HttpServletResponse.SC_OK);

    }
}
