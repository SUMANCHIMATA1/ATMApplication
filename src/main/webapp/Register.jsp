<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Bank Registration</title>
  <style>
    /* Full-page background & center form */
    body {
      font-family: Arial, sans-serif;
      display: flex;
      justify-content: center;
      align-items: center;
      height: 100vh;
      margin: 0;
      background-color: #f5f5f5;
    }

    /* Form container styling */
    .form-container {
      background: white;
      padding: 40px 30px;
      border-radius: 12px;
      box-shadow: 0 4px 15px rgba(0,0,0,0.2);
      width: 350px;
      text-align: center;
    }

    .form-container h2 {
      margin-bottom: 25px;
      color: #333;
    }

    ul {
      list-style: none;
      padding: 0;
      margin: 0;
    }

    li {
      margin-bottom: 15px;
    }

    input {
      width: 100%;
      padding: 12px;
      border: 1px solid #ccc;
      border-radius: 6px;
      font-size: 14px;
    }

    input:focus {
      outline: none;
      border-color: #333;
      box-shadow: 0 0 5px rgba(0,0,0,0.2);
    }

    button {
      width: 100%;
      padding: 12px;
      background-color: #333;
      color: white;
      border: none;
      border-radius: 6px;
      font-size: 16px;
      cursor: pointer;
      transition: 0.3s;
    }

    button:hover {
      background-color: #555;
    }

    /* Links styling */
    a {
      color: #333;
      text-decoration: none;
      font-size: 14px;
    }

    a:hover {
      text-decoration: underline;
    }
  </style>
</head>
<body>

  <div class="form-container">
    <h2>Bank Registration</h2>
    <form action="register" method="post">
      <ul>
        <li><input type="text" id="FirstName" name="FirstName" placeholder="First Name" required><p id ="fnameError"> </p></li>
        <li><input type="text" id="LastName" name="LastName" placeholder="Last Name" required></li>
        <li><input type="email" id="Mail" name="Mail" placeholder="Email" required></li>
        <li><p id ="errorMail"> </p></li>
        <li><input type="text" id="Mobile" name="Mobile" placeholder="Mobile Number" required></li>
        <li><p id ="errorMobile"> </p></li>
        <li><input type="password" id="Pin" name="Pin" placeholder="PIN" required></li>
        <li><input type="password" id="RePin" name="RePin" placeholder="Re-enter PIN" required></li>
        <li><p id ="errorPin"> </p></li>
        <li><button type="submit">Register</button></li>
        
        <li style="margin-top:10px;">
          <a href="login.jsp">Already have an account? Login</a>
        </li>
      </ul>
    </form>
    
  </div>
<script>
	document.getElementById("FirstName").addEventListener("keypress",onlyChar);
	document.getElementById("LastName").addEventListener("keypress",onlyChar);
	document.getElementById("Mobile").addEventListener("keypress",onlyNums);
	document.getElementById("Mobile").addEventListener("blur",MobileLength);
	document.getElementById("Mail").addEventListener("blur", checkMail);
	document.getElementById("Pin").addEventListener("keypress",onlyNums);
	document.getElementById("RePin").addEventListener("keypress",onlyNums);
    document.getElementById("Pin").addEventListener("blur", checkPwd);
    document.getElementById("RePin").addEventListener("blur", checkPwd);
    

	function checkPwd() {
	    var Pin = document.getElementById("Pin").value;
	    var RePin = document.getElementById("RePin").value;
	
	    if (Pin !== RePin) {
	        document.getElementById("errorPin").innerHTML = "Both are different";
	        document.getElementById("errorPin").style.color = "red";
	    } else {
	        document.getElementById("errorPin").innerHTML = "";
	    }
	}
	
	function onlyChar(e){
		var ch = e.which;
		if(!((ch>=65&&ch<=90)||(ch>=97&&ch<=122)||(ch==32))){
			e.preventDefault();
		}
	}
	function onlyNums(e){
		var num = e.which;
		if(!(num>=48 && num<=57)){
			e.preventDefault();
		}
	}
	function checkMail(){
		var mail = document.getElementById("Mail").value;
		if(!(mail.includes("@gmail.com"))){
			document.getElementById("errorMail").innerHTML="invalid Mail ID";
			document.getElementById("errorMail").style.color = "red";
		}
		else{
			document.getElementById("errorMail").innerHTML="";
		}
	}
	function MobileLength(){
		var Mobile = document.getElementById("Mobile").value;
		if(Mobile.length!=10){
			document.getElementById("errorMobile").innerHTML="enter 10 digit Number";
			document.getElementById("errorMobile").style.color = "red";
		}
		else{
			document.getElementById("errorMobile").innerHTML="";
		}
	}
</script>

</body>


</html>
