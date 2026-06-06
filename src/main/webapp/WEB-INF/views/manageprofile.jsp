<%@ page contentType="text/html;charset=UTF-8" %>
	<%@ taglib prefix="c" uri="jakarta.tags.core" %>

		<!DOCTYPE html>

		<html>

		<head>
			<meta charset="UTF-8">
			<title>Manage Profile</title>

			<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">

			<style>
				body {
					background: #f4f7fc;
				}

				.profile-card {
					border-radius: 20px;
					border: none;
					box-shadow: 0px 5px 20px rgba(0, 0, 0, 0.1);
				}

				.profile-header {
					background: linear-gradient(135deg, #0d6efd, #198754);
					color: white;
					border-radius: 20px 20px 0 0;
					padding: 25px;
				}

				.btn-update {
					background: #0d6efd;
					color: white;
					font-weight: bold;
				}

				.btn-update:hover {
					background: #0b5ed7;
				}
			</style>

		</head>

		<body>

			<%@ include file="navbar.jsp" %>

				<div class="container mt-5">

					```
					<div class="row justify-content-center">

						<div class="col-md-8">

							<div class="card profile-card">

								<div class="profile-header">
									<h2>Manage Profile</h2>
									<p class="mb-0">Update your personal information securely</p>
								</div>

								<div class="card-body p-4">

									<c:if test="${not empty success}">
										<div class="alert alert-success">
											${success}
										</div>
									</c:if>

									<c:if test="${not empty error}">
										<div class="alert alert-danger">
											${error}
										</div>
									</c:if>

									<form action="updateProfile" method="post">

										<input type="hidden" name="customerId" value="${loggedInCustomer.customerId}">

										<div class="mb-3">

											<label class="form-label">
												Full Name
											</label>

											<input type="text" class="form-control" name="fullName"
												value="${loggedInCustomer.fullName}" required>

										</div>

										<div class="mb-3">

											<label class="form-label">
												Email Address
											</label>

											<input type="email" class="form-control" name="email"
												value="${loggedInCustomer.email}" required>

										</div>

										<div class="mb-3">

											<label class="form-label">
												New Password
											</label>

											<input type="password" class="form-control" name="password"
												placeholder="Enter New Password" required>

										</div>

										<div class="d-grid">

											<button type="submit" class="btn btn-update btn-lg">

												Update Profile

											</button>

										</div>

									</form>

								</div>

							</div>

						</div>

					</div>
					```

				</div>

				<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

		</body>

		</html>