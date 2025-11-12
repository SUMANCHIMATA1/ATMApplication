<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="com.Model.HistoryModel"%>
<%@ page import="java.util.List"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Home Page</title>

<style>
body {
	margin: 0;
	font-family: Arial, sans-serif;
	background-color: #f5f5f5;
}

.navbar {
	background-color: #333;
	color: white;
	padding: 10px 20px;
	display: flex;
	justify-content: space-between;
	align-items: center;
}

.navbar ul {
	list-style-type: none;
	margin: 0;
	padding: 0;
	display: flex;
	gap: 25px;
}

.main {
	display: flex;
	height: calc(100vh - 50px);
}

.sidebar {
	background-color: #222;
	color: white;
	width: 220px;
	padding: 20px;
	display: flex;
	flex-direction: column;
	gap: 15px;
}

.sidebar button {
	background-color: #444;
	color: white;
	border: none;
	padding: 12px;
	cursor: pointer;
	font-size: 16px;
	border-radius: 5px;
	transition: 0.3s;
}

.sidebar button:hover {
	background-color: #555;
}

.content {
	flex: 1;
	background-color: white;
	padding: 30px;
	overflow-y: auto;
}

.operation {
	display: none;
}

#homeDiv {
	display: block;
}

.back-btn {
	margin-top: 15px;
	background-color: #777;
	color: white;
	border: none;
	padding: 6px 12px;
	cursor: pointer;
	border-radius: 4px;
}

.history-table-container {
	display: flex;
	justify-content: center;
	margin-top: 20px;
}

.history-table {
	border-collapse: collapse;
	width: 60%;
	background: #fafafa;
	border-radius: 10px;
	overflow: hidden;
	box-shadow: 0 0 10px #ccc;
}

.history-table th, .history-table td {
	padding: 12px 18px;
	text-align: center;
}

.history-table th {
	background-color: #333;
	color: white;
}

.history-table tr:nth-child(even) {
	background-color: #f0f0f0;
}
</style>

</head>
<body>

	<div class="navbar">
		<ul>
			<li><label>Account No:</label> <%=session.getAttribute("Account_Number")%></li>
			<li><label>Name:</label> <%=session.getAttribute("FirstName")%>
				<%=session.getAttribute("LastName")%></li>
		</ul>
	</div>

	<div class="main">

		<div class="sidebar">
			<button onclick="showDiv('depositDiv')">Deposit</button>
			<button onclick="showDiv('withdrawDiv')">Withdraw</button>
			<button onclick="showDiv('checkBalanceDiv')">Check Balance</button>
			<button onclick="showDiv('changePinDiv')">Change PIN</button>
			<button onclick="showDiv('historyDiv')">Transaction History</button>
			<button onclick="showDiv('detailsDiv')">Get Details</button>

			<form method="post" action="homepage">
				<button type="submit" name="action" value="Logout">Logout</button>
			</form>
		</div>

		<div class="content">

			<div id="homeDiv" class="operation">
				<h2>
					Welcome,
					<%=session.getAttribute("FirstName")%>!
				</h2>
				<p>Select an option from the left menu to continue.</p>
			</div>

			<div id="depositDiv" class="operation">
				<h2>Deposit Amount</h2>
				<form action="Transaction" method="post">
					<label>Enter Amount:</label><br> <input type="number"
						name="amount" required><br>
					<br>
					<button type="submit" name="action" value="deposit">Deposit</button>
				</form>
				<button class="back-btn" onclick="goHome()">Back</button>

				<% if (request.getAttribute("message") != null) { %>
				<p style="color: green"><%=request.getAttribute("message")%></p>
				<% } %>
			</div>

			<div id="withdrawDiv" class="operation">
				<h2>Withdraw Amount</h2>
				<form action="Transaction" method="post">
					<label>Enter Amount:</label><br> <input type="number"
						name="amount" required><br>
					<br>
					<button type="submit" name="action" value="withdraw">Withdraw</button>
				</form>
				<button class="back-btn" onclick="goHome()">Back</button>

				<% if (request.getAttribute("message") != null) { %>
				<p style="color: green"><%=request.getAttribute("message")%></p>
				<% } %>
			</div>

			<div id="checkBalanceDiv" class="operation">
				<h2>Check Balance</h2>
				<p>
					Your Current Balance: ₹<%=session.getAttribute("Balance")%></p>
				<button class="back-btn" onclick="goHome()">Back</button>
			</div>

			<div id="changePinDiv" class="operation">
				<h2>Change PIN</h2>
				<form action="Transaction" method="post">
					<label>Old PIN:</label><br> <input type="password"
						name="oldPin" required><br>
					<br> <label>New PIN:</label><br> <input type="password"
						name="newPin" id="newPin" required><br>
					<br> <label>Confirm New PIN:</label><br> <input
						type="password" name="confirmPin" id="confirmPin" required><br>
					<br>

					<p id="errorId"></p>

					<button type="submit" name="action" value="pinchange">Change
						PIN</button>
				</form>

				<button class="back-btn" onclick="goHome()">Back</button>
			</div>

			<div id="historyDiv" class="operation">
				<h2>Transaction History</h2>

				<form action="History" method="post">
					<button type="submit">Get Transaction History</button>
				</form>

				<%
            List<HistoryModel> hist = (List<HistoryModel>) request.getAttribute("history");
            if (hist != null && !hist.isEmpty()) {
            %>

				<div class="history-table-container">
					<table class="history-table">
						<tr>
							<th>Date</th>
							<th>Amount</th>
							<th>Type</th>
							<th>Balance</th>
						</tr>

						<% for (HistoryModel h : hist) { %>
						<tr>
							<td><%=h.getDate()%></td>
							<td><%=h.getAmount()%></td>
							<td><%=h.getType()%></td>
							<td><%=h.getBalance()%></td>
						</tr>
						<% } %>

					</table>
				</div>

				<% } %>

				<button class="back-btn" onclick="goHome()">Back</button>
			</div>

			<div id="detailsDiv" class="operation">
				<h2>Account Details</h2>
				<ul>
					<li><strong>Name:</strong> <%=session.getAttribute("FirstName")%>
						<%=session.getAttribute("LastName")%></li>
					<li><strong>Email:</strong> <%=session.getAttribute("Mail")%></li>
					<li><strong>Mobile:</strong> <%=session.getAttribute("Mobile")%></li>
				</ul>
				<button class="back-btn" onclick="goHome()">Back</button>
			</div>

		</div>
	</div>


	<script>
		function showDiv(divId) {
		    const divs = [
		        "homeDiv", "depositDiv", "withdrawDiv",
		        "checkBalanceDiv", "changePinDiv",
		        "historyDiv", "detailsDiv"
		    ];
		    divs.forEach(id => document.getElementById(id).style.display = "none");
		    document.getElementById(divId).style.display = "block";
		}
		
		document.getElementById("newPin").addEventListener("blur", checkPin);
		document.getElementById("confirmPin").addEventListener("blur", checkPin);
		
		function checkPin() {
		    var newPin = document.getElementById("newPin").value;
		    var confirmPin = document.getElementById("confirmPin").value;
		
		    if (newPin !== confirmPin) {
		        document.getElementById("errorId").innerHTML = "DIFFERENT";
		        document.getElementById("errorId").style.color = "red";
		    } else {
		        document.getElementById("errorId").innerHTML = "";
		    }
		}
		
		<%
		boolean showHistory = request.getAttribute("history") != null;
		String openDiv = (String) request.getAttribute("openDiv");
		%>
		
		<% if (showHistory) { %>
		    showDiv('historyDiv');
		<% } %>
		
		<% if (openDiv != null) { %>
		    showDiv('<%=openDiv%>');
		<% } %>
		
		function goHome() {
		    window.location.href = "HomePage1.jsp";
		}
</script>

</body>
</html>
