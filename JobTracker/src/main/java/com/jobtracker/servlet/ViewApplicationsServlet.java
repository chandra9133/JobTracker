
package com.jobtracker.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import java.util.Collections;

import com.jobtracker.dao.ApplicationDAO;
import com.jobtracker.model.Application;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/applications")
public class ViewApplicationsServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
                         throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        ApplicationDAO dao = new ApplicationDAO();
        List<Application> applications = dao.getAllApplications();

        if (applications == null) {
            applications = Collections.emptyList();
        }

        // ===== DASHBOARD STATISTICS =====

        int totalApplications = applications.size();

        int interviewCount = 0;
        int selectedCount = 0;
        int rejectedCount = 0;

        for (Application app : applications) {

            if ("INTERVIEW".equalsIgnoreCase(app.getStatus())) {
                interviewCount++;
            }

            if ("SELECTED".equalsIgnoreCase(app.getStatus())) {
                selectedCount++;
            }

            if ("REJECTED".equalsIgnoreCase(app.getStatus())) {
                rejectedCount++;
            }
        }

        PrintWriter out = response.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html>");

        // ===== HEAD SECTION =====

        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<meta name='viewport' content='width=device-width, initial-scale=1.0'>");
        out.println("<title>Job Application Tracker</title>");
        out.println("<link rel='stylesheet' href='css/style.css'>");
        out.println("</head>");

        // ===== BODY SECTION =====

        out.println("<body>");

        out.println("<div class='dashboard-container'>");

        // ===== DASHBOARD HEADER =====

        out.println("<div class='page-header'>");

        out.println("<div>");
        out.println("<h1>Job Application Tracker</h1>");
        out.println("<p>Manage and track all your job applications in one place.</p>");
        out.println("</div>");

        out.println("<a href='add-application.html' class='primary-btn'>+ Add Application</a>");

        out.println("</div>");

        // ===== DASHBOARD STATISTICS =====

        out.println("<div class='stats-container'>");

        out.println("<div class='stat-card'>");
        out.println("<p>Total Applications</p>");
        out.println("<h2>" + totalApplications + "</h2>");
        out.println("</div>");

        out.println("<div class='stat-card'>");
        out.println("<p>Interviews</p>");
        out.println("<h2>" + interviewCount + "</h2>");
        out.println("</div>");

        out.println("<div class='stat-card'>");
        out.println("<p>Selected</p>");
        out.println("<h2>" + selectedCount + "</h2>");
        out.println("</div>");

        out.println("<div class='stat-card'>");
        out.println("<p>Rejected</p>");
        out.println("<h2>" + rejectedCount + "</h2>");
        out.println("</div>");

        out.println("</div>");

        // ===== SUCCESS AND ERROR MESSAGES =====

        String message = request.getParameter("message");

        if (message != null) {

            out.println("<div class='alert'>");

            switch (message) {

                case "added":
                    out.println("<p class='success-message'>Application added successfully!</p>");
                    break;

                case "updated":
                    out.println("<p class='success-message'>Application updated successfully!</p>");
                    break;

                case "deleted":
                    out.println("<p class='success-message'>Application deleted successfully!</p>");
                    break;

                case "notfound":
                    out.println("<p class='error-message'>Application not found!</p>");
                    break;

                case "updatefailed":
                    out.println("<p class='error-message'>Unable to update application!</p>");
                    break;

                case "addfailed":
                    out.println("<p class='error-message'>Failed to add application. Please try again!</p>");
                    break;

                default:
                    break;
            }

            out.println("</div>");
        }

        // ===== APPLICATIONS TABLE =====

        out.println("<div class='table-container'>");

        out.println("<h2>My Applications</h2>");

        // Search input
        out.println("<input type='text' id='searchInput' "
                + "placeholder='Search by company or job role...' "
                + "class='search-input'>");

        // Status filter
        out.println("<select id='statusFilter' class='status-filter'>");

        out.println("<option value=''>All Statuses</option>");
        out.println("<option value='applied'>Applied</option>");
        out.println("<option value='interview'>Interview</option>");
        out.println("<option value='selected'>Selected</option>");
        out.println("<option value='rejected'>Rejected</option>");

        out.println("</select>");

        // ===== RESPONSIVE TABLE WRAPPER =====

        out.println("<div class='table-responsive'>");

        out.println("<table>");

        out.println("<thead>");
        out.println("<tr>");
        out.println("<th>ID</th>");
        out.println("<th>Company</th>");
        out.println("<th>Job Role</th>");
        out.println("<th>Location</th>");
        out.println("<th>Applied Date</th>");
        out.println("<th>Status</th>");
        out.println("<th>Interview Date</th>");
        out.println("<th>Action</th>");
        out.println("</tr>");
        out.println("</thead>");

        out.println("<tbody>");

        if (applications.isEmpty()) {

            out.println("<tr>");
            out.println("<td colspan='8' class='empty-message'>");
            out.println("No applications found. Add your first application!");
            out.println("</td>");
            out.println("</tr>");

        } else {

            for (Application app : applications) {

                out.println("<tr>");

                out.println("<td>" + app.getId() + "</td>");
                out.println("<td>" + app.getCompanyName() + "</td>");
                out.println("<td>" + app.getJobRole() + "</td>");
                out.println("<td>" + app.getLocation() + "</td>");
                out.println("<td>" + app.getAppliedDate() + "</td>");

                // ===== STATUS BADGE =====

                String status = app.getStatus();

                String statusClass = "status-default";

                if (status != null) {

                    switch (status.toUpperCase()) {

                        case "APPLIED":
                            statusClass = "status-applied";
                            break;

                        case "INTERVIEW":
                            statusClass = "status-interview";
                            break;

                        case "SELECTED":
                            statusClass = "status-selected";
                            break;

                        case "REJECTED":
                            statusClass = "status-rejected";
                            break;
                    }
                }

                out.println("<td><span class='status-badge " + statusClass + "'>"
                        + (status == null ? "N/A" : status)
                        + "</span></td>");

                out.println("<td>" + app.getInterviewDate() + "</td>");

                // ===== ACTION COLUMN =====

                out.println("<td class='action-buttons'>");

                // Edit button
                out.println("<a href='editApplication?id=" + app.getId()
                        + "' class='edit-btn'>Edit</a>");

                // Delete form with confirmation
                out.println("<form action='deleteApplication' method='post' "
                        + "onsubmit='return confirm(\"Are you sure you want to delete this application?\");'>");

                out.println("<input type='hidden' name='id' value='"
                        + app.getId() + "'>");

                out.println("<button type='submit' class='delete-btn'>Delete</button>");

                out.println("</form>");

                out.println("</td>");

                out.println("</tr>");
            }
        }

        out.println("</tbody>");
        out.println("</table>");

        // Close responsive wrapper
        out.println("</div>");

        // Close table container
        out.println("</div>");

        // Close dashboard container
        out.println("</div>");

        // ===== SEARCH AND STATUS FILTER JAVASCRIPT =====

        out.println("<script>");

        out.println("function filterApplications() {");

        out.println("    let searchValue = document.getElementById('searchInput').value.toLowerCase();");
        out.println("    let statusValue = document.getElementById('statusFilter').value.toLowerCase();");

        out.println("    let rows = document.querySelectorAll('table tbody tr');");

        out.println("    rows.forEach(function(row) {");

        out.println("        let company = row.cells[1]?.textContent.toLowerCase() || '';");
        out.println("        let role = row.cells[2]?.textContent.toLowerCase() || '';");
        out.println("        let status = row.cells[5]?.textContent.toLowerCase() || '';");

        out.println("        let matchesSearch = company.includes(searchValue) || role.includes(searchValue);");
        out.println("        let matchesStatus = statusValue === '' || status === statusValue;");

        out.println("        row.style.display = (matchesSearch && matchesStatus) ? '' : 'none';");

        out.println("    });");

        out.println("}");

        out.println("document.getElementById('searchInput').addEventListener('keyup', filterApplications);");
        out.println("document.getElementById('statusFilter').addEventListener('change', filterApplications);");

        out.println("</script>");

        out.println("</body>");
        out.println("</html>");
    }
}
