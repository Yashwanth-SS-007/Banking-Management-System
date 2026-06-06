<%@ include file="navbar.jsp" %>


	<!DOCTYPE html>
	<html>

	<head>
		<title>Amount Deposit</title>
		<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
	</head>

	<body class="bg-light">
		<div class="container mt-5">
			<div class="card col-md-4 mx-auto p-4 shadow">
				<h4>Deposit Money</h4>

				<form action="depositMoney" method="post">
					<input type="number" name="amount" class="form-control mb-3" placeholder="Enter amount" required>
					<button class="btn btn-success w-100">Deposit</button>
				</form>
			</div>
		</div>
	</body>

	</html>