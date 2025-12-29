package com.custom.roster;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

@WebServlet("/agents")
public class AgentServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String name = req.getParameter("name");

        RosterStore.addAgent(new Agent(name));

        resp.sendRedirect("agents");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("text/html");

        List<Agent> agents = RosterStore.getAgents();

        PrintWriter out = resp.getWriter();

        out.println("<html>");
        out.println("<head>");
        out.println("<title>Support Agents</title>");
        out.println("<link rel=\"stylesheet\" href=\"styles.css\">");
        out.println("</head>");
        out.println("<body>");

        out.println("<div class=\"container\">");
        out.println("<h2>Support Agents</h2>");

        for (Agent a : agents) {
            out.println("<p>" + a.getName() + "</p>");
        }

        out.println("<a href=\"index.html\">Back</a>");
        out.println("</div>");

        out.println("</body>");
        out.println("</html>");
    }
}
