<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Login Page</title>
<style>
    /* Full page background */
    body {
        margin: 0;
        font-family: Arial, sans-serif;
        background-color: #f5f5f5;
        display: flex;
        justify-content: center;
        align-items: center;
        height: 100vh;
    }

    /* Login form container */
    .login-container {
        background-color: white;
        padding: 40px 50px;
        border-radius: 10px;
        box-shadow: 0px 4px 15px rgba(0,0,0,0.2);
        width: 350px;
        text-align: center;
    }

    .login-container h2 {
        margin-bottom: 25px;
        color: #333;
    }

    /* Input fields */
    .login-container input[type="text"],
    .login-container input[type="password"] {
        width: 100%;
        padding: 12px;
        margin: 10px 0;
        border: 1px solid #ccc;
        border-radius: 6px;
        font-size: 16px;
    }

    /* Submit button */
    .login-container button {
        width: 100%;
        padding: 12px;
        margin-top: 15px;
        border: none;
        border-radius: 6px;
        background-color: #333;
        color: white;
        font-size: 16px;
        cursor: pointer;
        transition: 0.3s;
    }

    .login-container button:hover {
        background-color: #555;
    }

    /* Placeholder styling */
    input::placeholder {
        color: #999;
    }
</style>
</head>
<body>

    <div class="login-container">
        <h2>Bank Login</h2>
        <form method="post" action="login">
            <input type="text" id="Account_number" name="Account_number" placeholder="Account Number" required>
            <p id="Acc_noError"> </p>
            <input type="password" id="Pin" name="Pin" placeholder="PIN" required>
            <p id="PwdError"></p>
            <button type="submit">Login</button>
        </form>
    </div>
	<script>
		document.getElementById("Account_number").addEventListener("keypress",onlyNums);
		document.getElementById("Pin").addEventListener("keypress",onlyNums);
		
		function onlyNums(e){
			var c = e.which;
			if(!(c>=48 && c<=57)){
				e.preventDefault();
			}
		}
		
		
	</script>

</body>
</html>
