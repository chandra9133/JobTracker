
package com.jobtracker.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import com.jobtracker.dao.ApplicationDAO;
import com.jobtracker.model.Application;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/editApplication")
public class EditApplicationServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
                         throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        String idValue = request.getParameter("id");

        if (idValue == null || !idValue.matches("\\d+")) {
            response.sendRedirect("applications");
            return;
        }

        int id = Integer.parseInt(idValue);

        ApplicationDAO dao = new ApplicationDAO();
        Application app = dao.getApplicationById(id);

        if (app == null) {
            response.sendRedirect("applications?message=notfound");
            return;
        }

        PrintWriter out = response.getWriter();

        String appliedDate = app.getAppliedDate() == null
                ? "" : app.getAppliedDate().toString();

        String interviewDate = app.getInterviewDate() == null
                ? "" : app.getInterviewDate().toString();

        // ===== HTML DOCUMENT =====

        out.println("<!DOCTYPE html>");
        out.println("<html lang='en'>");
        out.println("<head>");

        out.println("<meta charset='UTF-8'>");
        out.println("<meta name='viewport' content='width=device-width, initial-scale=1.0'>");
        out.println("<title>Edit Application</title>");
        out.println("<link rel='stylesheet' href='css/style.css'>");

        out.println("</head>");
        out.println("<body>");

        // ===== MAIN CONTAINER =====

        out.println("<div class='form-page-container'>");

        // ===== PAGE HEADER =====

        out.println("<div class='form-header'>");
        out.println("<div>");
        out.println("<h1>Edit Application</h1>");
        out.println("<p>Update your job application details.</p>");
        out.println("</div>");

        out.println("<a href='applications' class='back-btn'>Back to Dashboard</a>");
        out.println("</div>");

        // ===== FORM CARD =====

        out.println("<div class='application-form-card'>");

        out.println("<form id='applicationForm' action='updateApplication' method='post'>");

        // Hidden application ID

        out.println("<input type='hidden' name='id' value='"
                + app.getId() + "'>");

        out.println("<div class='form-grid'>");

        // Company Name

        out.println("<div class='form-group'>");
        out.println("<label for='companyName'>Company Name *</label>");

        out.println("<input type='text' id='companyName' "
                + "name='companyName' "
                + "value='" + escapeHtml(app.getCompanyName()) + "' "
                + "placeholder='Enter company name' "
                + "maxlength='100' required>");

        out.println("</div>");

        // Job Role

        out.println("<div class='form-group'>");
        out.println("<label for='jobRole'>Job Role *</label>");

        out.println("<input type='text' id='jobRole' "
                + "name='jobRole' "
                + "value='" + escapeHtml(app.getJobRole()) + "' "
                + "placeholder='e.g. Java Developer' "
                + "maxlength='100' required>");

        out.println("</div>");

        // Location

        out.println("<div class='form-group'>");
        out.println("<label for='location'>Location</label>");

        out.println("<input type='text' id='location' "
                + "name='location' "
                + "value='" + escapeHtml(app.getLocation()) + "' "
                + "placeholder='e.g. Bengaluru'>");

        out.println("</div>");

        // Applied Date

        out.println("<div class='form-group'>");
        out.println("<label for='appliedDate'>Applied Date</label>");

        out.println("<input type='date' id='appliedDate' "
                + "name='appliedDate' "
                + "value='" + appliedDate + "'>");

        out.println("</div>");

        // Status

        out.println("<div class='form-group'>");
        out.println("<label for='status'>Application Status</label>");

        out.println("<select id='status' name='status'>");

        String[] statuses = {
            "APPLIED", "SHORTLISTED", "INTERVIEW", "SELECTED", "REJECTED"
        };

        for (String status : statuses) {

            out.println("<option value='" + status + "' "
                    + (status.equalsIgnoreCase(app.getStatus())
                            ? "selected" : "")
                    + ">" + status + "</option>");
        }

        out.println("</select>");
        out.println("</div>");

        // Interview Date

        out.println("<div class='form-group'>");
        out.println("<label for='interviewDate'>Interview Date</label>");

        out.println("<input type='date' id='interviewDate' "
                + "name='interviewDate' "
                + "value='" + interviewDate + "'>");

        out.println("</div>");

        // Job Description

        out.println("<div class='form-group full-width'>");
        out.println("<label for='jobDescription'>Job Description</label>");

        out.println("<textarea id='jobDescription' "
                + "name='jobDescription' rows='4' "
                + "placeholder='Enter job description...'>"
                + escapeHtml(app.getJobDescription())
                + "</textarea>");

        out.println("</div>");

        // Notes

        out.println("<div class='form-group full-width'>");
        out.println("<label for='notes'>Additional Notes</label>");

        out.println("<textarea id='notes' "
                + "name='notes' rows='4' "
                + "placeholder='Enter your notes...'>"
                + escapeHtml(app.getNotes())
                + "</textarea>");

        out.println("</div>");

        out.println("</div>");

        // ===== FORM ACTIONS =====

        out.println("<div class='form-actions'>");

        out.println("<a href='applications' class='cancel-btn'>Cancel</a>");

        out.println("<button type='submit' class='submit-btn'>Save Changes</button>");

        out.println("</div>");

        out.println("</form>");
        out.println("</div>");
        out.println("</div>");

        // ===== JAVASCRIPT VALIDATION =====

        out.println("<script>");

        out.println("const form = document.getElementById('applicationForm');");

        out.println("const companyName = document.getElementById('companyName');");
        out.println("const jobRole = document.getElementById('jobRole');");
        out.println("const appliedDate = document.getElementById('appliedDate');");
        out.println("const interviewDate = document.getElementById('interviewDate');");

        // Get today's date

        out.println("const today = new Date();");
        out.println("const year = today.getFullYear();");
        out.println("const month = String(today.getMonth() + 1).padStart(2, '0');");
        out.println("const day = String(today.getDate()).padStart(2, '0');");

        out.println("const todayString = `${year}-${month}-${day}`;");

        // Prevent future applied dates

        out.println("appliedDate.max = todayString;");

        // Update minimum interview date

        out.println("appliedDate.addEventListener('change', function() {");

        out.println("    interviewDate.min = appliedDate.value;");

        out.println("    if (interviewDate.value && "
                + "interviewDate.value < appliedDate.value) {");

        out.println("        interviewDate.value = '';");
        out.println("    }");

        out.println("});");

        // Form submission validation

        out.println("form.addEventListener('submit', function(event) {");

        out.println("    if (companyName.value.trim() === '') {");
        out.println("        event.preventDefault();");
        out.println("        alert('Please enter the company name.');");
        out.println("        companyName.focus();");
        out.println("        return;");
        out.println("    }");

        out.println("    if (jobRole.value.trim() === '') {");
        out.println("        event.preventDefault();");
        out.println("        alert('Please enter the job role.');");
        out.println("        jobRole.focus();");
        out.println("        return;");
        out.println("    }");

        out.println("    if (appliedDate.value && appliedDate.value > todayString) {");
        out.println("        event.preventDefault();");
        out.println("        alert('Applied date cannot be in the future.');");
        out.println("        appliedDate.focus();");
        out.println("        return;");
        out.println("    }");

        out.println("    if (appliedDate.value && interviewDate.value "
                + "&& interviewDate.value < appliedDate.value) {");

        out.println("        event.preventDefault();");
        out.println("        alert('Interview date cannot be earlier than applied date.');");
        out.println("        interviewDate.focus();");
        out.println("        return;");
        out.println("    }");

        out.println("});");

        out.println("</script>");

        out.println("</body>");
        out.println("</html>");
    }

    // ===== HTML ESCAPING =====

    private String escapeHtml(String value) {

        if (value == null) {
            return "";
        }

        return value.replace("&", "&amp;")
                    .replace("<", "&lt;")
                    .replace(">", "&gt;")
                    .replace("\"", "&quot;")
                    .replace("'", "&#39;");
    }
}
