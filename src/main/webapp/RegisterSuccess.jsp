<!DOCTYPE html>
<html>
<head>
    <title>Registration Successful</title>
    <style>
        body {
            display: flex;
            justify-content: center;
            align-items: center;
            height: 100vh;
            background: #f0f0f0;
            font-family: Arial, sans-serif;
        }
        .box {
            background: white;
            padding: 30px;
            border-radius: 10px;
            text-align: center;
            box-shadow: 0 0 10px rgba(0,0,0,0.2);
        }
        h2 { color: green; }
    </style>
</head>
<body>
    <div class="box">
        <h2>Registration Successful!</h2>
        <p>Your Account Number is:</p>
        <h3><%= request.getAttribute("Account_Number") %></h3>
        <!-- <a href="login.jsp">Login</a> -->
        
    </div>
</body>
</html>
