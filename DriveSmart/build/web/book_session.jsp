<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="bean.SessionBean"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Session Booking</title>
    </head>
    <body>
        <h2>Book New Session</h2>
        <form action="BookSessionServlet" method="POST">
            <input type="hidden" name="action" value="add">
            Name:
            <input type="text" id="student_name" name="student_name" required=>
            <br>
            Branch:
            <input type="text" id="branch_location" name="branch_location" required=>
            <br>
            Lesson:
            <input type="text" id="lesson_type" name="lessson_type" required=>
            <br>
            <input type="submit" value="Book Session">
        </form>
    </body>
</html>
