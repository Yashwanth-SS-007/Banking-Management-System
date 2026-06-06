<%@ page contentType="text/html;charset=UTF-8" %>
	<!DOCTYPE html>
	<html>

	<head>
		<title>Register</title>

		<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">

		<style>
			body {
				background: linear-gradient(135deg, #1e3c72, #2a5298);
				font-family: 'Segoe UI';
			}

			.card {
				border-radius: 20px;
				padding: 30px;
			}
		</style>

	</head>

	<body>

		<div class="container d-flex justify-content-center align-items-center vh-100">
			<div class="card shadow-lg col-md-5">
				<h3 class="text-center mb-4">Create Account</h3>

				<form action="registerUser" method="post">
					<input type="text" name="fullName" class="form-control mb-3" placeholder="Full Name" required>
					<input type="email" name="email" class="form-control mb-3" placeholder="Email" required>
					<input type="password" name="password" class="form-control mb-3" placeholder="Password" required>

					<button class="btn btn-primary w-100">Register</button>
				</form>

				<p class="text-center mt-3">
					Already have account? <a href="login">Login</a>
				</p>
			</div>
		</div>

	</body>

	</html>