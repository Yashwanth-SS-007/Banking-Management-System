<%@ include file="navbar.jsp" %>

	<!DOCTYPE html>
	<html>

	<head>
		<title>Dashboard</title>
		<meta charset="UTF-8">
		<meta name="viewport" content="width=device-width, initial-scale=1">

		<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">

		<style>
			body {
				background: linear-gradient(135deg, #141e30, #243b55);
				min-height: 100vh;
				font-family: 'Segoe UI', sans-serif;
			}

			.welcome-section {
				background: rgba(255, 255, 255, 0.12);
				backdrop-filter: blur(10px);
				border-radius: 20px;
				padding: 30px;
				color: white;
				box-shadow: 0 8px 32px rgba(0, 0, 0, 0.3);
			}

			.balance-card {
				background: linear-gradient(135deg, #00b09b, #96c93d);
				color: white;
				border: none;
				border-radius: 20px;
				transition: 0.3s ease-in-out;
			}

			.balance-card:hover {
				transform: translateY(-8px);
				box-shadow: 0 10px 25px rgba(0, 0, 0, 0.3);
			}

			.action-card {
				border: none;
				border-radius: 20px;
				transition: 0.3s;
				overflow: hidden;
			}

			.action-card:hover {
				transform: scale(1.05);
				box-shadow: 0 10px 20px rgba(0, 0, 0, 0.25);
			}

			.btn-custom {
				padding: 25px;
				font-size: 20px;
				font-weight: 600;
				border-radius: 15px;
			}

			.section-title {
				color: white;
				font-weight: 700;
			}

			.quick-stats {
				background: rgba(255, 255, 255, 0.08);
				color: white;
				border-radius: 20px;
				padding: 20px;
				text-align: center;
				box-shadow: 0 4px 20px rgba(0, 0, 0, 0.2);
			}
		</style>
	</head>

	<body>

		<div class="container py-5">

			<!-- Welcome Section -->
			<div class="welcome-section mb-5 text-center">
				<h1 class="fw-bold">Welcome, ${user.name}</h1>
				<p class="mb-0">Manage your banking activities securely and efficiently.</p>
			</div>

			<!-- Main Dashboard Row -->
			<div class="row g-4">

				<!-- Balance Card -->
				<div class="col-lg-3 col-md-6">
					<div class="card balance-card p-4 shadow-lg text-center h-100">
						<h5>Available Balance</h5>
						<h2 class="fw-bold mt-3">0.000</h2>
						<p class="mt-2">Your current account balance</p>
					</div>
				</div>

				<!-- Deposit -->
				<div class="col-lg-3 col-md-6">
					<div class="card action-card shadow h-100">
						<div class="card-body text-center">
							<h4 class="mb-3">Deposit</h4>
							<p>Add money securely to your account.</p>
							<a href="/deposit" class="btn btn-success w-100 btn-custom">Deposit Money</a>
						</div>
					</div>
				</div>

				<!-- Withdraw -->
				<div class="col-lg-3 col-md-6">
					<div class="card action-card shadow h-100">
						<div class="card-body text-center">
							<h4 class="mb-3">Withdraw</h4>
							<p>Withdraw funds instantly.</p>
							<a href="/withdraw" class="btn btn-danger w-100 btn-custom">Withdraw Money</a>
						</div>
					</div>
				</div>

				<!-- Transfer -->
				<div class="col-lg-3 col-md-6">
					<div class="card action-card shadow h-100">
						<div class="card-body text-center">
							<h4 class="mb-3">Transfer</h4>
							<p>Send money to another account.</p>
							<a href="/transfer" class="btn btn-warning w-100 btn-custom">Transfer Funds</a>
						</div>
					</div>
				</div>

			</div>

			<!-- Extra Quick Actions -->
			<div class="mt-5">
				<h3 class="section-title mb-4">Quick Access</h3>

				<div class="row g-4">

					<div class="col-md-4">
						<div class="quick-stats">
							<h5>Transaction History</h5>
							<p>View all deposits, withdrawals & transfers</p>
							<a href="/transaction" class="btn btn-outline-light">View Transactions</a>
						</div>
					</div>

					<div class="col-md-4">
						<div class="quick-stats">
							<h5>Profile Settings</h5>
							<p>Update account details securely</p>
							<a href="/manageprofile" class="btn btn-outline-light">Manage Profile</a>
						</div>
					</div>

					<div class="col-md-4">
						<div class="quick-stats">
							<h5>Customer Support</h5>
							<p>Need help? Reach support instantly</p>
							<a href="support" class="btn btn-outline-light">Get Help</a>
						</div>
					</div>

				</div>
			</div>

		</div>

	</body>

	</html>