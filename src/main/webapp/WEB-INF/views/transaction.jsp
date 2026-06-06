<%@ page contentType="text/html;charset=UTF-8" %>
	<%@ taglib uri="jakarta.tags.core" prefix="c" %>

		<!DOCTYPE html>
		<html>

		<head>
			<meta charset="UTF-8">
			<title>Transaction History</title>

			<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">

			<style>
				body {
					background: #f4f6f9;
				}

				.card-custom {
					border-radius: 15px;
					box-shadow: 0 4px 15px rgba(0, 0, 0, 0.1);
				}

				.page-title {
					background: linear-gradient(135deg, #0d6efd, #198754);
					color: white;
					padding: 25px;
					border-radius: 15px;
					margin-bottom: 20px;
				}
			</style>

		</head>

		<body>

			<%@ include file="navbar.jsp" %>

				<div class="container mt-4">

					<div class="page-title">
						<h2>Transaction Management</h2>
						<p class="mb-0">View account transaction history and reports</p>
					</div>

					<!-- Transaction Buttons -->

					<div class="row g-3">

						<!-- View All Transactions -->

						<div class="col-md-6">
							<div class="card card-custom p-3">

								<h5>View All Transactions</h5>

								<form action="/viewTransactions" method="get">

									<input type="text" name="accountNumber" class="form-control mb-2"
										placeholder="Enter Account Number" required>

									<button class="btn btn-primary w-100">
										View Transactions
									</button>

								</form>

							</div>
						</div>

						<!-- Latest Transactions -->

						<div class="col-md-6">
							<div class="card card-custom p-3">

								<h5>Latest Transactions</h5>

								<form action="/latestTransactions" method="get">

									<input type="text" name="accountNumber" class="form-control mb-2"
										placeholder="Enter Account Number" required>

									<button class="btn btn-success w-100">
										Latest Transactions
									</button>

								</form>

							</div>
						</div>

						<!-- Deposit History -->

						<div class="col-md-4">

							<a href="/depositHistory" class="btn btn-success w-100 p-3">

								Deposit History

							</a>

						</div>

						<!-- Withdraw History -->

						<div class="col-md-4">

							<a href="/withdrawHistory" class="btn btn-danger w-100 p-3">

								Withdraw History

							</a>

						</div>

						<!-- Transfer History -->

						<div class="col-md-4">

							<a href="/transferHistory" class="btn btn-warning w-100 p-3">

								Transfer History

							</a>

						</div>

					</div>

					<!-- Sender / Receiver Search -->

					<div class="row mt-4">

						<div class="col-md-6">

							<div class="card card-custom p-3">

								<h5>Sender History</h5>

								<form action="/senderHistory" method="get">

									<input type="text" name="senderAccountNumber" class="form-control mb-2"
										placeholder="Sender Account Number" required>

									<button class="btn btn-info w-100">
										Search Sender History
									</button>

								</form>

							</div>

						</div>

						<div class="col-md-6">

							<div class="card card-custom p-3">

								<h5>Receiver History</h5>

								<form action="/receiverHistory" method="get">

									<input type="text" name="receiverAccountNumber" class="form-control mb-2"
										placeholder="Receiver Account Number" required>

									<button class="btn btn-secondary w-100">
										Search Receiver History
									</button>

								</form>

							</div>

						</div>

					</div>

					<!-- Results Table -->

					<div class="card card-custom mt-4">

						<div class="card-header bg-dark text-white">

							Transaction Results

						</div>

						<div class="card-body">

							<table class="table table-bordered table-hover">

								<thead class="table-dark">

									<tr>

										<th>ID</th>
										<th>Type</th>
										<th>Amount</th>
										<th>Sender</th>
										<th>Receiver</th>
										<th>Date</th>

									</tr>

								</thead>

								<tbody>

									<c:forEach items="${transactions}" var="t">

										<tr>

											<td>${t.transactionId}</td>
											<td>${t.transactionType}</td>
											<td>₹ ${t.amount}</td>
											<td>${t.senderAccountNumber}</td>
											<td>${t.receiverAccountNumber}</td>
											<td>${t.transactionDateTime}</td>

										</tr>

									</c:forEach>

								</tbody>

							</table>

						</div>

					</div>

				</div>

				<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

		</body>

		</html>