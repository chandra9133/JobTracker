
package com.jobtracker.servlet;

import java.io.IOException;
import java.sql.Date;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

import com.jobtracker.dao.ApplicationDAO;
import com.jobtracker.model.Application;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/updateApplication")
public class UpdateApplicationServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        // Step 1: Validate application ID

        String idValue = request.getParameter("id");

        if (idValue == null || !idValue.matches("\\d+")) {
            response.sendError(
                HttpServletResponse.SC_BAD_REQUEST,
                "Invalid application ID"
            );
            return;
        }

        try {

            int id = Integer.parseInt(idValue);

            // Step 2: Read form data

            String companyName = request.getParameter("companyName");
            String jobRole = request.getParameter("jobRole");
            String location = request.getParameter("location");
            String status = request.getParameter("status");
            String appliedDate = request.getParameter("appliedDate");
            String interviewDate = request.getParameter("interviewDate");
            String jobDescription = request.getParameter("jobDescription");
            String notes = request.getParameter("notes");

            // Step 3: Validate required fields

            if (companyName == null || companyName.isBlank()) {
                sendValidationError(response,
                        "Company name is required.");
                return;
            }

            if (jobRole == null || jobRole.isBlank()) {
                sendValidationError(response,
                        "Job role is required.");
                return;
            }

            // Step 4: Validate field lengths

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

            // Step 5: Validate and convert dates

            Date sqlAppliedDate = null;
            Date sqlInterviewDate = null;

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

            // Step 6: Validate application status

            String[] validStatuses = {
                "APPLIED", "SHORTLISTED", "INTERVIEW",
                "SELECTED", "REJECTED"
            };

            boolean validStatus = false;

            if (status != null) {
                for (String valid : validStatuses) {
                    if (valid.equals(status)) {
                        validStatus = true;
                        break;
                    }
                }
            }

            if (!validStatus) {
                sendValidationError(response,
                        "Invalid application status.");
                return;
            }

            // Step 7: Create Application object

            Application app = new Application();

            app.setId(id);
            app.setCompanyName(companyName.trim());
            app.setJobRole(jobRole.trim());
            app.setLocation(location);
            app.setStatus(status);
            app.setAppliedDate(sqlAppliedDate);
            app.setInterviewDate(sqlInterviewDate);
            app.setJobDescription(jobDescription);
            app.setNotes(notes);

            // Step 8: Call DAO only after validation

            ApplicationDAO dao = new ApplicationDAO();

            boolean updated = dao.updateApplication(app);

            // Step 9: Handle result

            if (updated) {

                response.sendRedirect(
                    request.getContextPath()
                    + "/applications?message=updated"
                );

            } else {

                response.sendRedirect(
                    request.getContextPath()
                    + "/applications?message=updatefailed"
                );
            }

        } catch (DateTimeParseException | IllegalArgumentException e) {

            sendValidationError(response,
                    "Invalid application details or date format.");
        }
    }

    // Display validation error

    private void sendValidationError(HttpServletResponse response,
                                     String message)
                                     throws IOException {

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
            "<a href='" + response.encodeURL("applications")
            + "'>Go Back to Dashboard</a>"
        );

        response.getWriter().println("</body>");
        response.getWriter().println("</html>");
    }
}
