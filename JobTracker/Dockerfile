
FROM tomcat:10.1-jdk17-temurin

# Remove Tomcat's default application
RUN rm -rf /usr/local/tomcat/webapps/*

# Deploy JobTracker
COPY target/JobTracker.war /usr/local/tomcat/webapps/ROOT.war

# Render provides the PORT environment variable
CMD ["sh", "-c", "sed -i 's/port=\"8080\"/port=\"${PORT:-8080}\"/' /usr/local/tomcat/conf/server.xml && catalina.sh run"]
