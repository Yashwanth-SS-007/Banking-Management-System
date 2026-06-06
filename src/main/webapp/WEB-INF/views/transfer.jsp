<!DOCTYPE html>
<html>

<head>
	<title>Amount Transfer</title>
	<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>

<body class="bg-light">
	<div class="container mt-5">
		<div class="card col-md-5 mx-auto p-4 shadow">
			<h4>Transfer Money</h4>

			<form action="transferMoney" method="post">
				<input type="text" name="toAccount" class="form-control mb-3" placeholder="Receiver Account ID"
					required>
				<input type="number" name="amount" class="form-control mb-3" placeholder="Amount" required>

				<button class="btn btn-warning w-100">Transfer</button>
			</form>
		</div>
	</div>
</body>

</html>