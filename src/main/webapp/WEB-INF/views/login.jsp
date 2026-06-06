<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
	<!DOCTYPE html>
	<html>

	<head>
		<title>Login</title>

		<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">

		<style>
			body {
				background: linear-gradient(135deg, #0f2027, #203a43, #2c5364);
			}

			.card {
				border-radius: 20px;
				padding: 30px;
			}
		</style>

	</head>

	<body>

		<div class="container d-flex justify-content-center align-items-center vh-100">
			<div class="card shadow col-md-4">
				<h3 class="text-center mb-4">Secure Bank Login</h3>

				<form action="loginUser" method="post">
					<input type="email" name="email" class="form-control mb-3" placeholder="Email" required>
					<input type="password" name="password" class="form-control mb-3" placeholder="Password" required>

					<button class="btn btn-success w-100">Login</button>
				</form>

				<p class="text-center mt-3">
					New user? <a href="register">Register</a>
				</p>
			</div>
		</div>

	</body>
	
	<c:if test="${not empty error}">
	    <script>
	        alert("${error}");
	    </script>
	</c:if>

	</html>