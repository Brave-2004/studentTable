<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Employee</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css" rel="stylesheet"
          integrity="sha384-EVSTQN3/azprG1Anm3QDgpJLIm9Nao0Yz1ztcQTwFspd3yD65VohhpuuCOmLASjC" crossorigin="anonymous">
</head>
<body>

<div style="width: 1200px; margin: 10px auto ">

    <!-- Table with students -->
    <table class="table table-striped table-hover align-middle mb-4">
        <thead class="table-dark">
        <tr class="text-center">
            <th>Id</th>
            <th>First Name</th>
            <th>Last Name</th>
            <th>Email</th>
            <th>Phone</th>
            <th>Group</th>
            <th>Options</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="s" items="${students}">
            <tr>
                <form action="student" method="post">
                    <td class="text-center">
                        <input type="hidden" name="id" value="${s.id}">
                            ${s.id}
                    </td>
                    <td><input type="text" name="firstName" value="${s.firstName}" class="form-control"></td>
                    <td><input type="text" name="lastName" value="${s.lastName}" class="form-control"></td>
                    <td><input type="text" name="email" value="${s.email}" class="form-control"></td>
                    <td><input type="text" name="phoneNumber" value="${s.phoneNumber}" class="form-control"></td>
                    <td>
                        <select name="groupId" class="form-select">
                            <c:forEach var="g" items="${groups}">
                                <option value="${g.id}" <c:if test="${s.group.id == g.id}">selected</c:if>>
                                        ${g.groupName}
                                </option>
                            </c:forEach>
                        </select>
                    </td>
                    <td>
                        <button type="submit" name="action" value="update" class="btn btn-sm btn-warning">Update</button>
                        <button type="submit" name="action" value="delete" class="btn btn-sm btn-danger"
                                onclick="return confirm('Are you sure?')">Delete</button>
                    </td>
                </form>
            </tr>
        </c:forEach>

        </tbody>
    </table>

    <!-- Form to add student -->
    <h4 class="mb-3">Add New Student</h4>
    <form action="student" method="post" class="row g-3">

        <div class="col-md-6">
            <label class="form-label">First Name</label>
            <input type="text" name="firstName" class="form-control" required>
        </div>

        <div class="col-md-6">
            <label class="form-label">Last Name</label>
            <input type="text" name="lastName" class="form-control" required>
        </div>

        <div class="col-md-6">
            <label class="form-label">Email</label>
            <input type="email" name="email" class="form-control" required>
        </div>

        <div class="col-md-6">
            <label class="form-label">Phone</label>
            <input type="text" name="phoneNumber" class="form-control" required>
        </div>

        <div class="col-md-6">
            <label class="form-label">Group</label>
            <select name="groupId" class="form-select" required>
                <c:forEach var="g" items="${groups}">
                    <option value="${g.id}">${g.groupName}</option>
                </c:forEach>
            </select>
        </div>

        <div class="col-12">
            <button type="submit" class="btn btn-primary">Add Student</button>
        </div>
    </form>

</div>

</body>
</html>
