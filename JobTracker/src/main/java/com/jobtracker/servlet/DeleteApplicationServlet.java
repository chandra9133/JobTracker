
package com.jobtracker.servlet;

import java.io.IOException;

import com.jobtracker.dao.ApplicationDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/deleteApplication")
public class DeleteApplicationServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        // Step 1: Get and validate ID
        String idValue = request.getParameter("id");

        if (idValue == null || !idValue.matches("\\d+")) {
            response.sendError(
                HttpServletResponse.SC_BAD_REQUEST,
                "Invalid application ID"
            );
            return;
        }

        // Step 2: Convert ID
        int id = Integer.parseInt(idValue);

        // Step 3: Call DAO
        ApplicationDAO dao = new ApplicationDAO();

        boolean result = dao.deleteApplication(id);

        // Step 4: Redirect based on result
        if (result) {

            response.sendRedirect(
                request.getContextPath() + "/applications?message=deleted"
            );

        } else {

            response.sendRedirect(
                request.getContextPath() + "/applications?message=notfound"
            );
        }
    }
}
