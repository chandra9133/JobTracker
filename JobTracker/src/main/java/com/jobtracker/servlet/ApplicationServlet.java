
package com.jobtracker.servlet;

import java.io.IOException;
import java.sql.Date;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import com.jobtracker.model.Application;
import com.jobtracker.dao.ApplicationDAO;

@WebServlet("/addApplication")
public class ApplicationServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        // Receive form data
        String companyName = request.getParameter("companyName");
        String jobRole = request.getParameter("jobRole");
        String location = request.getParameter("location");
        String appliedDate = request.getParameter("appliedDate");
        String status = request.getParameter("status");
        String interviewDate = request.getParameter("interviewDate");
        String jobDescription = request.getParameter("jobDescription");
        String notes = request.getParameter("notes");

        // 1. Validate required fields
        if (companyName == null || companyName.isBlank()) {
            sendValidationError(response, "Company name is required.");
            return;
        }

        if (jobRole == null || jobRole.isBlank()) {
            sendValidationError(response, "Job role is required.");
            return;
        }

        // 2. Validate company name and job role length
        if (companyName.trim().length() > 100) {
            sendValidationError(response,
                    "Company name cannot exceed 100 characters.");
            return;
        }

        if (jobRole.trim().length() > 100) {
            sendValidationError(response,
                    "Job role cannot exceed 100 characters.");
            return;
        }

        // 3. Validate and convert dates
        Date sqlAppliedDate = null;
        Date sqlInterviewDate = null;

        try {

            if (appliedDate != null && !appliedDate.isBlank()) {
                LocalDate applied = LocalDate.parse(appliedDate);

                if (applied.isAfter(LocalDate.now())) {
                    sendValidationError(response,
                            "Applied date cannot be in the future.");
                    return;
                }

                sqlAppliedDate = Date.valueOf(applied);
            }

            if (interviewDate != null && !interviewDate.isBlank()) {
                LocalDate interview = LocalDate.parse(interviewDate);

                if (sqlAppliedDate != null &&
                        interview.isBefore(sqlAppliedDate.toLocalDate())) {

                    sendValidationError(response,
                            "Interview date cannot be earlier than applied date.");
                    return;
                }

                sqlInterviewDate = Date.valueOf(interview);
            }

        } catch (DateTimeParseException | IllegalArgumentException e) {

            sendValidationError(response,
                    "Invalid date format. Please enter valid dates.");
            return;
        }

        // 4. Create Application object
        Application app = new Application();

        app.setCompanyName(companyName.trim());
        app.setJobRole(jobRole.trim());
        app.setLocation(location);
        app.setAppliedDate(sqlAppliedDate);
        app.setStatus(status);
        app.setInterviewDate(sqlInterviewDate);
        app.setJobDescription(jobDescription);
        app.setNotes(notes);

        // 5. Call DAO only after validation succeeds
        ApplicationDAO dao = new ApplicationDAO();

        boolean result = dao.addApplication(app);

        if (result) {
            response.sendRedirect("applications?message=added");
        } else {
            response.sendRedirect("applications?message=addfailed");
        }
    }

    // Display validation error
    private void sendValidationError(HttpServletResponse response,
                                     String message) throws IOException {

        response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
        response.setContentType("text/html;charset=UTF-8");

        response.getWriter().println("<!DOCTYPE html>");
        response.getWriter().println("<html lang='en'>");
        response.getWriter().println("<head>");
        response.getWriter().println("<meta charset='UTF-8'>");
        response.getWriter().println("<title>Validation Error</title>");
        response.getWriter().println("</head>");
        response.getWriter().println("<body>");

        response.getWriter().println("<h2>Validation Error</h2>");
        response.getWriter().println("<p>" + message + "</p>");
        response.getWriter().println(
                "<a href='add-application.html'>Go Back to Add Application</a>");

        response.getWriter().println("</body>");
        response.getWriter().println("</html>");
    }
}
