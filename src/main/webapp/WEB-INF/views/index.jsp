<%@ page contentType="text/html;charset=UTF-8" language="java" %>
	<!DOCTYPE html>
	<html lang="en">

	<head>
		<meta charset="UTF-8">
		<meta name="viewport" content="width=device-width, initial-scale=1.0">
		<title>Banking Management System</title>

		<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">

		<style>
			body {
				margin: 0;
				padding: 0;
				font-family: 'Segoe UI', sans-serif;
				background: linear-gradient(135deg, #0f2027, #203a43, #2c5364);
				min-height: 100vh;
				color: white;
			}

			.hero-section {
				display: flex;
				justify-content: center;
				align-items: center;
				min-height: 100vh;
				text-align: center;
			}

			.hero-card {
				background: rgba(255, 255, 255, 0.1);
				backdrop-filter: blur(12px);
				padding: 50px;
				border-radius: 20px;
				box-shadow: 0 8px 32px rgba(0, 0, 0, 0.3);
				width: 90%;
				max-width: 700px;
			}

			.hero-card h1 {
				font-size: 3rem;
				font-weight: 700;
			}

			.hero-card p {
				font-size: 1.2rem;
				margin: 20px 0;
				color: #ddd;
			}

			.btn-custom {
				padding: 12px 30px;
				border-radius: 30px;
				font-size: 18px;
				margin: 10px;
			}
		</style>
	</head>

	<body>

		<div class="hero-section">
			<div class="hero-card">
				<h1>Welcome to Secure Bank</h1>
				<p>Your trusted Banking Management System for secure transactions, deposits, withdrawals and fund
					transfers.</p>

				<a href="register" class="btn btn-success btn-custom">Register</a>
				<a href="login" class="btn btn-outline-light btn-custom">Login</a>
			</div>
		</div>

	</body>

	</html>