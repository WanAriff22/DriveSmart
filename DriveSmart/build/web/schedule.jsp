<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Schedule List</title>
    </head>
    <body>
        <table>
            <thead>
                <tr>
                    <th>Session ID</th>
                    <th>Student Name</th>
                    <th>Branch Location</th>
                    <th>Lesson Type</th>
                    <th>Status</th>
                </tr>
            </thead>
            <tbody>
                 <c:forEach var="ses" items="${sessionList}">
                            <tr>
                                <td>
                                    <c:out value="${ses.session_id}" />
                                </td>

                                <td>
                                    <c:out value="${ses.student_name}" />
                                </td>

                                <td>
                                    <c:out value="${ses.branch_location}" />
                                </td>

                                <td>
                                    <c:out value="${ses.lesson_type}" />
                                </td>

                                <td>
                                    <c:out value="${ses.status}" />
                                </td>
                            </tr>
                        </c:forEach>
            </tbody>
        </table>
    </body>
</html>
