package com.novabank;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
public class Main {

    // Login status
    static boolean loggedIn = false;

    // Account balances
    static double savingsBalance = 10000.00;
    static double currentBalance = 0.00;

    static double balance = 10000.00;

    // Selected account
    static String selectedAccount = "Savings";

    static String transactions = "";
    public static void main(String[] args) throws Exception {

        HttpServer server = HttpServer.create(
                new InetSocketAddress(8081), 0);

        // HOME
        server.createContext("/", exchange -> {

         String html =
        "<html>" +
        "<head>" +
"<meta charset='UTF-8'>" +
        "<title>NovaBank - Secure Login</title>" +

        "<meta name='viewport' " +
        "content='width=device-width, initial-scale=1'>" +

        "<style>" +
".logo{" +
"width:90px;" +
"height:90px;" +
"margin:auto;" +
"border-radius:24px;" +
"background:linear-gradient(135deg,#075985,#06b6d4);" +
"color:white;" +
"display:flex;" +
"align-items:center;" +
"justify-content:center;" +
"font-size:42px;" +
"font-weight:bold;" +
"box-shadow:0 10px 25px rgba(6,182,212,.35);" +
"}" +

".brand-name{" +
"font-size:32px;" +
"font-weight:bold;" +
"color:#0f172a;" +
"margin-top:18px;" +
"}" +

".tagline{" +
"color:#64748b;" +
"margin-top:6px;" +
"}" +
".logo{" +
"width:90px;" +
"height:90px;" +
"margin:auto;" +
"border-radius:24px;" +
"background:linear-gradient(135deg,#075985,#06b6d4);" +
"color:white;" +
"display:flex;" +
"align-items:center;" +
"justify-content:center;" +
"font-size:42px;" +
"font-weight:bold;" +
"box-shadow:0 10px 25px rgba(6,182,212,.35);" +
"}" +

".brand-name{" +
"font-size:32px;" +
"font-weight:bold;" +
"color:#0f172a;" +
"margin-top:18px;" +
"}" +

".tagline{" +
"color:#64748b;" +
"margin-top:6px;" +
"}" +

        "body{" +
        "margin:0;" +
        "font-family:Arial,sans-serif;" +
        "background:linear-gradient(135deg,#071a3d,#0b4f8a,#12a4a6);" +
        "min-height:100vh;" +
        "display:flex;" +
        "align-items:center;" +
        "justify-content:center;" +
        "padding:20px;" +
        "}" +

        ".login-box{" +
        "width:100%;" +
        "max-width:420px;" +
        "background:white;" +
        "border-radius:22px;" +
        "padding:35px;" +
        "box-shadow:0 15px 45px rgba(0,0,0,.25);" +
        "}" +

        ".brand{" +
        "text-align:center;" +
        "margin-bottom:25px;" +
        "}" +

        ".brand-icon{" +
        "width:65px;" +
        "height:65px;" +
        "margin:auto;" +
        "border-radius:18px;" +
        "background:linear-gradient(135deg,#075985,#06b6d4);" +
        "color:white;" +
        "display:flex;" +
        "align-items:center;" +
        "justify-content:center;" +
        "font-size:32px;" +
        "}" +

        ".brand h1{" +
        "margin:12px 0 4px;" +
        "color:#082f49;" +
        "}" +

        ".brand p{" +
        "margin:0;" +
        "color:#64748b;" +
        "font-size:14px;" +
        "}" +

        ".secure{" +
        "background:#ecfdf5;" +
        "color:#047857;" +
        "padding:10px;" +
        "border-radius:10px;" +
        "text-align:center;" +
        "font-size:13px;" +
        "margin-bottom:22px;" +
        "}" +

        ".field{" +
        "margin-bottom:18px;" +
        "}" +

        ".field label{" +
        "display:block;" +
        "font-size:14px;" +
        "font-weight:bold;" +
        "color:#334155;" +
        "margin-bottom:7px;" +
        "}" +

        ".field input{" +
        "width:100%;" +
        "padding:14px;" +
        "border:1px solid #cbd5e1;" +
        "border-radius:10px;" +
        "font-size:16px;" +
        "outline:none;" +
        "}" +

        ".field input:focus{" +
        "border-color:#0891b2;" +
        "box-shadow:0 0 0 3px rgba(8,145,178,.12);" +
        "}" +

        ".options{" +
        "display:flex;" +
        "justify-content:space-between;" +
        "align-items:center;" +
        "font-size:13px;" +
        "margin-bottom:22px;" +
        "color:#475569;" +
        "}" +

        ".login-btn{" +
        "width:100%;" +
        "padding:15px;" +
        "border:0;" +
        "border-radius:11px;" +
        "background:linear-gradient(135deg,#075985,#0891b2);" +
        "color:white;" +
        "font-size:16px;" +
        "font-weight:bold;" +
        "cursor:pointer;" +
        "}" +

        ".login-btn:hover{" +
        "background:linear-gradient(135deg,#064e78,#0e7490);" +
        "}" +

        ".footer{" +
        "text-align:center;" +
        "margin-top:22px;" +
        "font-size:12px;" +
        "color:#64748b;" +
        "}" +

        ".back{" +
        "display:block;" +
        "text-align:center;" +
        "margin-top:18px;" +
        "text-decoration:none;" +
        "color:#0369a1;" +
        "font-size:14px;" +
        "}" +

        "</style>" +
        "</head>" +

        "<body>" +
"<div class='login-box'>" +

"<div class='logo'>🏦</div>" +
"<div class='brand-name'>NovaBank</div>" +
"<div class='tagline'>Secure Online Banking</div>" +

        "<div class='login-box'>" +

        "<div class='brand'>" +

        "<div class='brand-icon'>🏦</div>" +

        "<h1>NovaBank</h1>" +

        "<p>Secure Online Banking</p>" +

        "</div>" +

        "<div class='secure'>" +
        "🔒 Secure &amp; Protected Connection" +
        "</div>" +

        "<form method='post' action='/login'>" +

        "<div class='field'>" +
        "<label>Username</label>" +
        "<input type='text' name='username' " +
        "placeholder='Enter your username' required>" +
        "</div>" +

        "<div class='field'>" +
        "<label>Password</label>" +
        "<input type='password' name='password' " +
        "placeholder='Enter your password' required>" +
        "</div>" +

        "<div class='options'>" +
        "<label><input type='checkbox'> Remember me</label>" +
        "<span>Secure Login</span>" +
        "</div>" +

        "<button class='login-btn' type='submit'>" +
        "🔐 Sign In Securely" +
        "</button>" +

        "</form>" +

        "<a class='back' href='/'>" +
        "← Back to NovaBank Home" +
        "</a>" +

        "<div class='footer'>" +
        "NovaBank • Online Banking Simulation System" +
        "</div>" +

        "</div>" +

        "</body>" +
        "</html>";

            send(exchange, html);
        });
// PROFILE
server.createContext("/profile", exchange -> {

    String html =
            "<html>" +
            "<head>" +
"<meta charset='UTF-8'>" +
            "<title>NovaBank - My Profile</title>" +
            "<meta name='viewport' content='width=device-width, initial-scale=1'>" +

            "<style>" +
            "body{font-family:Arial;background:#f4f6f8;padding:30px;}" +
            ".card{max-width:500px;margin:auto;background:white;padding:30px;" +
            "border-radius:12px;box-shadow:0 2px 10px rgba(0,0,0,.12);}" +
            ".info{background:#f8fafc;padding:15px;margin:12px 0;border-radius:8px;}" +
            ".label{color:#666;font-size:14px;}" +
            "</style>" +

            "</head>" +

            "<body>" +

            "<div class='card'>" +

            "<h1 style='text-align:center'>NovaBank</h1>" +
            "<h2 style='text-align:center'>My Profile</h2>" +

            "<div class='info'>" +
            "<div class='label'>Name</div>" +
            "<b>Admin</b>" +
            "</div>" +

            "<div class='info'>" +
            "<div class='label'>Username</div>" +
            "<b>admin</b>" +
            "</div>" +

            "<div class='info'>" +
            "<div class='label'>Account Number</div>" +
            "<b>NB100001</b>" +
            "</div>" +

            "<div class='info'>" +
            "<div class='label'>Account Type</div>" +
            "<b>Savings Account</b>" +
            "</div>" +

            "<div class='info'>" +
            "<div class='label'>Available Balance</div>" +
            "<h2>₹" +
            String.format("%.2f", balance) +
            "</h2>" +
            "</div>" +

            "<p style='text-align:center'>" +
            "<a href='/dashboard'>Back to Dashboard</a>" +
            "</p>" +

            "</div>" +
            "</body>" +
            "</html>";

    send(exchange, html);
});
   // LOGOUT
loggedIn = false;server.createContext("/logout", exchange -> {

    String html =
            "<html>" +
            "<head>" +
"<meta charset='UTF-8'>" +
            "<title>NovaBank - Logout</title>" +
            "</head>" +

            "<body style='font-family:Arial;text-align:center;padding:60px'>" +

            "<h1>NovaBank</h1>" +

            "<h2>You have been logged out.</h2>" +

            "<p>Thank you for banking with NovaBank.</p>" +

            "<br>" +

            "<a href='/login'>Login Again</a>" +

            "</body>" +
            "</html>";

    send(exchange, html);
});
     // LOGIN
        server.createContext("/login", exchange -> {

            if ("GET".equalsIgnoreCase(exchange.getRequestMethod())) {

                String html =
                        "<html>" +
                          "<head>" +
                          "<meta charset='UTF-8'>" +
                          "<title>NovaBank Login</title>" +
                          "</head>" +
                        "<body style='font-family:Arial;text-align:center;padding:40px'>" +
                        "<h1>NovaBank</h1>" +
                        "<h2>Login</h2>" +

                        "<form method='post' action='/login'>" +

                        "<input type='text' name='username' " +
                        "placeholder='Username' required>" +

                        "<br><br>" +

                        "<input type='password' name='password' " +
                        "placeholder='Password' required>" +

                        "<br><br>" +

                        "<button type='submit'>Login</button>" +

                        "</form>" +

                        "<br>" +
                        "<a href='/'>Back to Home</a>" +

                        "</body>" +
                        "</html>";

                send(exchange, html);

            } else if ("POST".equalsIgnoreCase(
                    exchange.getRequestMethod())) {

                String body = new String(
                        exchange.getRequestBody().readAllBytes());

                boolean valid =
                        body.contains("username=admin") &&
                        body.contains("password=1234");

                String response;

                if (valid) {

    loggedIn = true; 

                  response =
        "<html>" +
        "<head>" +
"<meta charset='UTF-8'>" +
        "<title>NovaBank - Login Successful</title>" +

        "<meta name='viewport' " +
        "content='width=device-width, initial-scale=1'>" +

        "<style>" +

        "*{box-sizing:border-box;}" +

        "body{" +
        "margin:0;" +
        "font-family:Arial,sans-serif;" +
        "background:linear-gradient(135deg,#061a40,#0b5ed7);" +
        "min-height:100vh;" +
        "display:flex;" +
        "align-items:center;" +
        "justify-content:center;" +
        "padding:20px;" +
        "}" +

        ".card{" +
        "width:100%;" +
        "max-width:450px;" +
        "background:white;" +
        "padding:40px 30px;" +
        "border-radius:24px;" +
        "text-align:center;" +
        "box-shadow:0 20px 50px rgba(0,0,0,.25);" +
        "}" +

        ".logo{" +
        "width:80px;" +
        "height:80px;" +
        "margin:auto;" +
        "border-radius:22px;" +
        "background:linear-gradient(135deg,#10b981,#059669);" +
        "display:flex;" +
        "align-items:center;" +
        "justify-content:center;" +
        "color:white;" +
        "font-size:36px;" +
        "font-weight:bold;" +
        "box-shadow:0 8px 20px rgba(5,150,105,.3);" +
        "}" +

        ".brand{" +
        "font-size:30px;" +
        "font-weight:bold;" +
        "color:#0f172a;" +
        "margin-top:16px;" +
        "}" +

        ".subtitle{" +
        "color:#64748b;" +
        "margin-top:5px;" +
        "}" +

        ".success{" +
        "margin-top:28px;" +
        "padding:16px;" +
        "background:#ecfdf5;" +
        "border-radius:12px;" +
        "color:#047857;" +
        "font-size:21px;" +
        "font-weight:bold;" +
        "}" +

        ".welcome{" +
        "color:#475569;" +
        "margin:18px 0;" +
        "line-height:1.6;" +
        "}" +

        ".dashboard{" +
        "display:block;" +
        "background:linear-gradient(135deg,#2563eb,#0b5ed7);" +
        "color:white;" +
        "padding:15px;" +
        "border-radius:12px;" +
        "text-decoration:none;" +
        "font-weight:bold;" +
        "font-size:16px;" +
        "box-shadow:0 6px 15px rgba(37,99,235,.3);" +
        "}" +

        ".secure{" +
        "margin-top:20px;" +
        "padding:12px;" +
        "background:#f8fafc;" +
        "border-radius:10px;" +
        "color:#64748b;" +
        "font-size:13px;" +
        "}" +

        "</style>" +
        "</head>" +

        "<body>" +

        "<div class='card'>" +

        "<div class='logo'>N</div>" +

        "<div class='brand'>NovaBank</div>" +

        "<div class='subtitle'>Secure Online Banking</div>" +

        "<div class='success'>✓ Login Successful</div>" +

        "<p class='welcome'>" +
        "Welcome to NovaBank, <b>Admin</b>.<br>" +
        "Your banking session is ready." +
        "</p>" +

        "<a class='dashboard' href='/dashboard'>" +
        "Open Dashboard →" +
        "</a>" +

        "<div class='secure'>" +
        "🔒 Secure &amp; Protected Connection" +
        "</div>" +

        "</div>" +

        "</body>" +
        "</html>";

                } else {

                    response =
                            "<html>" +
                            "<body style='font-family:Arial;text-align:center;padding:40px'>" +
                            "<h1>NovaBank</h1>" +
                            "<h2>Login Failed</h2>" +
                            "<p>Invalid username or password.</p>" +
                            "<a href='/login'>Try Again</a>" +
                            "</body>" +
                            "</html>";
                }

                send(exchange, response);
            }
        });
server.createContext("/savings", exchange -> {

    if (!loggedIn) {
        exchange.getResponseHeaders().set("Location", "/login");
        exchange.sendResponseHeaders(302, -1);
        return;
    }

    String html =
        "<!DOCTYPE html>" +
        "<html><head><title>NovaBank - Savings Account</title>" +
        "<style>" +
        "body{font-family:Arial;background:#f4f7fb;margin:0;padding:30px;}" +
        ".container{max-width:900px;margin:auto;}" +
        ".card{background:white;padding:30px;border-radius:15px;box-shadow:0 4px 15px rgba(0,0,0,.1);}" +
        "h1{color:#1565c0;}" +
        ".balance{font-size:32px;font-weight:bold;color:#16803c;margin:20px 0;}" +
        "a{display:inline-block;margin-top:20px;padding:12px 20px;background:#1565c0;color:white;text-decoration:none;border-radius:8px;}" +
        "</style></head>" +
        "<body><div class='container'>" +
        "<div class='card'>" +
        "<h1>💰 Savings Account</h1>" +
        "<p>Your NovaBank savings account</p>" +
        "<p>Available Balance</p>" +
"<div class='balance'>₹" +
String.format("%.2f", savingsBalance) +
"</div>" +
        "<p>Use the Deposit option to add money to your account.</p>" +
        "<a href='/dashboard'>← Back to Dashboard</a>" +
        "</div></div></body></html>";

    send(exchange, html);
});
server.createContext("/current", exchange -> {

    if (!loggedIn) {
        exchange.getResponseHeaders().set("Location", "/login");
        exchange.sendResponseHeaders(302, -1);
        return;
    }

    String html =
        "<!DOCTYPE html>" +
        "<html><head><title>NovaBank - Current Account</title>" +
        "<style>" +
        "body{font-family:Arial;background:#f4f7fb;margin:0;padding:30px;}" +
        ".container{max-width:900px;margin:auto;}" +
        ".card{background:white;padding:30px;border-radius:15px;box-shadow:0 4px 15px rgba(0,0,0,.1);}" +
        "h1{color:#6a1b9a;}" +
        ".balance{font-size:32px;font-weight:bold;color:#16803c;margin:20px 0;}" +
        "a{display:inline-block;margin-top:20px;padding:12px 20px;background:#6a1b9a;color:white;text-decoration:none;border-radius:8px;}" +
        "</style></head>" +
        "<body><div class='container'>" +
        "<div class='card'>" +
        "<h1>🏦 Current Account</h1>" +
        "<p>Your NovaBank current account</p>" +
        "<p>Available Balance</p>" +
"<div class='balance'>₹" +
String.format("%.2f", currentBalance) +
"</div>" +
        "<p>Manage your current account transactions from NovaBank.</p>" +
        "<a href='/dashboard'>← Back to Dashboard</a>" +
        "</div></div></body></html>";

    send(exchange, html);
});
// DASHBOARD

// DASHBOARD
server.createContext("/dashboard", exchange -> {
String query = exchange.getRequestURI().getQuery();

if (query != null && query.contains("account=current")) {
    selectedAccount = "Current";
} else if (query != null && query.contains("account=savings")) {
    selectedAccount = "Savings";
}
    String html =
            "<html>" +

            "<head>" +
"<meta charset='UTF-8'>" +
            "<title>NovaBank Dashboard</title>" +

            "<meta name='viewport' content='width=device-width, initial-scale=1'>" +

            "<style>" +

            "*{box-sizing:border-box;}" +

            "body{" +
            "margin:0;" +
            "font-family:Arial,sans-serif;" +
            "background:linear-gradient(135deg,#e0f2fe,#ede9fe,#dcfce7);" +
            "min-height:100vh;" +
            "padding:20px;" +
            "color:#172554;" +
            "}" +

            ".container{" +
            "max-width:700px;" +
            "margin:auto;" +
            "}" +

            ".header{" +
            "background:linear-gradient(135deg,#1e3a8a,#7c3aed);" +
            "color:white;" +
            "padding:25px;" +
            "border-radius:20px;" +
            "text-align:center;" +
            "box-shadow:0 8px 25px rgba(30,58,138,.25);" +
            "}" +

            ".logo{" +
            "font-size:32px;" +
            "font-weight:bold;" +
            "letter-spacing:1px;" +
            "}" +

            ".welcome{" +
            "margin-top:8px;" +
            "opacity:.9;" +
            "}" +

            ".balance{" +
            "background:linear-gradient(135deg,#059669,#10b981);" +
            "color:white;" +
            "margin-top:20px;" +
            "padding:30px;" +
            "border-radius:20px;" +
            "text-align:center;" +
            "box-shadow:0 8px 25px rgba(5,150,105,.25);" +
            "}" +

            ".balance-title{" +
            "font-size:14px;" +
            "letter-spacing:2px;" +
            "opacity:.9;" +
            "}" +

            ".balance h1{" +
            "font-size:36px;" +
            "margin:10px 0 0;" +
            "}" +

            ".grid{" +
            "display:grid;" +
            "grid-template-columns:1fr 1fr;" +
            "gap:16px;" +
            "margin-top:20px;" +
            "}" +

            ".button{" +
            "display:block;" +
            "background:white;" +
            "padding:22px 15px;" +
            "border-radius:18px;" +
            "text-decoration:none;" +
            "color:#172554;" +
            "text-align:center;" +
            "font-weight:bold;" +
            "box-shadow:0 5px 18px rgba(0,0,0,.10);" +
            "transition:.2s;" +
            "}" +

            ".button:hover{" +
            "transform:translateY(-4px);" +
            "box-shadow:0 10px 25px rgba(0,0,0,.16);" +
            "}" +

            ".icon{" +
            "font-size:30px;" +
            "display:block;" +
            "margin-bottom:8px;" +
            "}" +

            ".deposit{" +
            "border-top:5px solid #10b981;" +
            "}" +

            ".withdraw{" +
            "border-top:5px solid #f59e0b;" +
            "}" +

            ".transfer{" +
            "border-top:5px solid #3b82f6;" +
            "}" +

            ".transactions{" +
            "border-top:5px solid #8b5cf6;" +
            "}" +

            ".profile{" +
            "border-top:5px solid #ec4899;" +
            "}" +

            ".logout{" +
            "border-top:5px solid #ef4444;" +
            "}" +

            ".small{" +
            "display:block;" +
            "font-size:13px;" +
            "font-weight:normal;" +
            "color:#64748b;" +
            "margin-top:5px;" +
            "}" +

            ".footer{" +
            "text-align:center;" +
            "margin-top:25px;" +
            "color:#64748b;" +
            "font-size:13px;" +
            "}" +
".account-selector-box{" +
"background:white;" +
"padding:22px;" +
"border-radius:20px;" +
"margin-top:18px;" +
"box-shadow:0 6px 22px rgba(0,0,0,.10);" +
"}" +

".account-selector-box label{" +
"display:block;" +
"font-weight:bold;" +
"margin-bottom:8px;" +
"color:#172554;" +
"}" +

".account-selector-box select{" +
"width:100%;" +
"padding:14px;" +
"border:2px solid #dbeafe;" +
"border-radius:12px;" +
"font-size:16px;" +
"font-weight:bold;" +
"background:#f8fafc;" +
"color:#172554;" +
"outline:none;" +
"}" +

".selected-account-box{" +
"margin-top:18px;" +
"padding:22px;" +
"border-radius:18px;" +
"text-align:center;" +
"border:2px solid #e2e8f0;" +
"}" +

".savings-box{" +
"background:linear-gradient(135deg,#ecfdf5,#f0fdf4);" +
"}" +

".current-box{" +
"background:linear-gradient(135deg,#eff6ff,#eef2ff);" +
"}" +

".selected-icon{" +
"width:55px;" +
"height:55px;" +
"line-height:55px;" +
"margin:auto;" +
"border-radius:50%;" +
"background:#1e3a8a;" +
"color:white;" +
"font-size:25px;" +
"font-weight:bold;" +
"}" +

".selected-account-box h2{" +
"margin:12px 0 5px;" +
"}" +

".selected-account-box p{" +
"color:#64748b;" +
"margin:5px 0 18px;" +
"}" +

".available-label{" +
"font-size:12px;" +
"letter-spacing:1.5px;" +
"font-weight:bold;" +
"color:#64748b;" +
"}" +

".account-balance{" +
"font-size:30px;" +
"font-weight:bold;" +
"margin:8px 0 18px;" +
"color:#047857;" +
"}" +

".account-action{" +
"display:inline-block;" +
"padding:11px 18px;" +
"border-radius:10px;" +
"background:#1e3a8a;" +
"color:white;" +
"text-decoration:none;" +
"font-weight:bold;" +
"font-size:13px;" +
"}" +
            "</style>" +
"<script>" +
"function showAccount() {" +
"var account = document.getElementById('accountSelect').value;" +
"var savings = document.getElementById('savingsBox');" +
"var current = document.getElementById('currentBox');" +

"if(account === 'savings') {" +
"savings.style.display='block';" +
"current.style.display='none';" +
"} else {" +
"savings.style.display='none';" +
"current.style.display='block';" +
"}" +
"}" +
"</script>" +
            "</head>" +

            "<body>" +

            "<div class='container'>" +

            "<div class='header'>" +
            "<div class='logo'>NovaBank</div>" +
            "<div class='welcome'>Welcome back, Admin 👋</div>" +
            "</div>" +
"<div class='account-title'>ACCOUNT TYPES</div>" +
"<div class='account-subtitle'>Select an account to view its available balance</div>" +

"<div class='account-selector-box'>" +

"<label for='accountSelect'>Choose Account</label>" +

"<select id='accountSelect' onchange='showAccount()'>" +
"<option value='savings'>Savings Account</option>" +
"<option value='current'>Current Account</option>" +
"</select>" +

"<div id='savingsBox' class='selected-account-box savings-box'>" +
"<div class='selected-icon'>S</div>" +
"<h2>Savings Account</h2>" +
"<p>Personal banking account</p>" +
"<div class='available-label'>AVAILABLE BALANCE</div>" +
"<div class='account-balance'>₹" +
String.format("%.2f", savingsBalance) +
"</div>" +
"<a href='/savings' class='account-action'>OPEN SAVINGS ACCOUNT →</a>" +
"</div>" +

"<div id='currentBox' class='selected-account-box current-box' style='display:none;'>" +
"<div class='selected-icon'>C</div>" +
"<h2>Current Account</h2>" +
"<p>Everyday banking account</p>" +
"<div class='available-label'>AVAILABLE BALANCE</div>" +
"<div class='account-balance'>₹" +
String.format("%.2f", currentBalance) +
"</div>" +
"<a href='/current' class='account-action'>OPEN CURRENT ACCOUNT →</a>" +
"</div>" +

"</div>" +

// NEW INFOGRAPHICS HERE

       

// NEW INFOGRAPHICS HERE

"<div class='grid'>" +
           "<a class='button deposit' href='/deposit'>" +
            
            "Deposit" +
            "<span class='small'>Add money to account</span>" +
            "</a>" +

            "<a class='button withdraw' href='/withdraw'>" +
           
            "Withdraw" +
            "<span class='small'>Withdraw money</span>" +
            "</a>" +

            "<a class='button transfer' href='/transfer'>" +
            
            "Transfer" +
            "<span class='small'>Send money</span>" +
            "</a>" +

            "<a class='button transactions' href='/transactions'>" +
           
            "Transactions" +
            "<span class='small'>View statement</span>" +
            "</a>" +

            "<a class='button profile' href='/profile'>" +
            
            "My Profile" +
            "<span class='small'>Account details</span>" +
            "</a>" +

            "<a class='button logout' href='/logout'>" +
           
            "Logout" +
            "<span class='small'>Sign out safely</span>" +
            "</a>" +

            "</div>" +

            "<div class='footer'>" +
            "NovaBank • Online Banking Simulation System" +
            "</div>" +

            "</div>" +

            "</body>" +
            "</html>";

    send(exchange, html);
});
        // DEPOSIT
        server.createContext("/deposit", exchange -> {

            if ("GET".equalsIgnoreCase(exchange.getRequestMethod())) {

                String html =
                        "<html>" +
                          "<head>" +
                          "<meta charset='UTF-8'>" +
                          "<title>NovaBank - Deposit</title>" +
                          "</head>" +

                   "<body style='font-family:Arial;background:linear-gradient(135deg,#ecfdf5,#d1fae5);padding:30px'>" +

                   "<div style='max-width:500px;margin:auto;background:white;padding:35px;text-align:center;border-radius:22px;box-shadow:0 10px 30px rgba(5,150,105,.18);border-top:7px solid #10b981'>" +

                        "<h1>NovaBank</h1>" +
                        "<h2 style='color:#047857'>💰 Deposit Money</h2>" +

                        "<p>Current Balance</p>" +
                        "<h2>₹" + String.format("%.2f", balance) + "</h2>" +

                        "<form method='post' action='/deposit'>" +

                        "<input type='number' name='amount' " +
                        "placeholder='Enter amount' min='1' required " +
                        "style='padding:12px;width:80%;margin:10px'>" +

                        "<br><br>" +

                "<button type='submit' style='padding:14px 45px;background:#10b981;color:white;border:none;border-radius:10px;font-size:16px;font-weight:bold;box-shadow:0 5px 15px rgba(16,185,129,.3)'>" +
"💰 Deposit</button>" +

                        "</form>" +

                        "<br>" +
                        "<a href='/dashboard'>Back to Dashboard</a>" +

                        "</div>" +
                        "</body>" +
                        "</html>";

                send(exchange, html);

            } else if ("POST".equalsIgnoreCase(
                    exchange.getRequestMethod())) {

                String body = new String(
                        exchange.getRequestBody().readAllBytes());

                String amountText =
                        body.replace("amount=", "");

                double amount =
                        Double.parseDouble(amountText);

                balance = balance + amount;

            String transactionId =
        "NB" + System.currentTimeMillis();
transactions +=
        "<div style='background:white;padding:20px;margin:15px 0;border-radius:8px'>" +
        "<h3>Deposit</h3>" +
        "<p><b>Transaction ID:</b> " + transactionId + "</p>" +
        "<p><b>Amount:</b> ₹" + String.format("%.2f", amount) + "</p>" +
        "<p><b>Balance:</b> ₹" + String.format("%.2f", balance) + "</p>" +
        "<p><b>Status:</b> SUCCESSFUL</p>" +
        "</div>";

String response =
        "<html>" +
        "<head>" +
"<meta charset='UTF-8'>" +
        "<title>NovaBank - Transaction Receipt</title>" +
        "<meta name='viewport' content='width=device-width, initial-scale=1'>" +
        "</head>" +

        "<body style='font-family:Arial;background:#f4f6f8;padding:20px'>" +

        "<div style='max-width:500px;margin:auto;background:white;padding:30px;box-shadow:0 2px 10px rgba(0,0,0,0.15)'>" +

        "<div style='text-align:center'>" +
        "<h1>NovaBank</h1>" +
        "<p>TRANSACTION RECEIPT</p>" +
        "</div>" +

        "<hr>" +

        "<p><b>Transaction Type:</b> Deposit</p>" +

        "<p><b>Transaction ID:</b><br>" +
        transactionId +
        "</p>" +

        "<p><b>Account:</b> Admin</p>" +

        "<hr>" +

        "<p>Amount Deposited</p>" +
        "<h1 style='text-align:center'>₹" +
        String.format("%.2f", amount) +
        "</h1>" +

        "<hr>" +

        "<p><b>Previous Balance:</b> ₹" +
        String.format("%.2f", balance - amount) +
        "</p>" +

        "<p><b>New Balance:</b> ₹" +
        String.format("%.2f", balance) +
        "</p>" +

        "<p><b>Status:</b> SUCCESSFUL</p>" +

        "<hr>" +

        "<p style='text-align:center'>Thank you for banking with NovaBank.</p>" +

        "<div style='text-align:center'>" +

        "<button onclick='window.print()' " +
        "style='padding:12px 30px;margin:5px'>" +
        "Print Receipt</button>" +

        "<br><br>" +

        "<a href='/dashboard'>Back to Dashboard</a>" +

        "</div>" +

        "</div>" +

        "</body>" +
        "</html>";

                send(exchange, response);
            }
        });
server.createContext("/transactions", exchange -> {

    String html =
            "<html>" +
            "<head>" +
"<meta charset='UTF-8'>" +
            "<title>NovaBank - Bank Statement</title>" +
            "<meta name='viewport' content='width=device-width, initial-scale=1'>" +

            "<style>" +
            "body{font-family:Arial;background:#f4f6f8;padding:20px;}" +
            ".card{max-width:700px;margin:auto;background:white;padding:25px;" +
            "border-radius:12px;box-shadow:0 2px 10px rgba(0,0,0,.12);}" +
            ".header{text-align:center;}" +
            ".balance{text-align:center;background:#f1f5f9;padding:18px;" +
            "border-radius:10px;margin:20px 0;}" +
            ".transaction{background:#fafafa;border:1px solid #ddd;" +
            "padding:18px;margin:15px 0;border-radius:10px;}" +
            ".buttons{text-align:center;margin-top:25px;}" +
            "button{padding:12px 25px;margin:5px;border:0;border-radius:6px;" +
            "cursor:pointer;}" +
            "</style>" +

            "</head>" +

            "<body>" +

            "<div class='card'>" +

            "<div class='header'>" +
            "<h1>NovaBank</h1>" +
            "<p>ONLINE BANKING</p>" +
            "<h2>Transaction History</h2>" +
            "</div>" +

            "<div class='balance'>" +
            "<p>Current Balance</p>" +
            "<h1>₹" +
            String.format("%.2f", balance) +
            "</h1>" +
            "</div>" +

            "<h3>Recent Transactions</h3>" +

            transactions +

            "<div class='buttons'>" +

            "<button onclick='window.print()'>" +
            "Print Statement</button>" +

            "<br>" +

            "<a href='/dashboard'>" +
            "Back to Dashboard" +
            "</a>" +

            "</div>" +

            "</div>" +

            "</body>" +
            "</html>";

    send(exchange, html);
});
// WITHDRAW
server.createContext("/withdraw", exchange -> {

    if ("GET".equalsIgnoreCase(exchange.getRequestMethod())) {

        String html =
                "<html>" +
                "<head>" +
"<meta charset='UTF-8'>" +
                "<title>NovaBank - Withdraw</title>" +
                "<meta name='viewport' content='width=device-width, initial-scale=1'>" +
                "</head>" +

                "<body style='font-family:Arial;background:#f4f6f8;padding:30px'>" +

                "<div style='max-width:500px;margin:auto;background:white;padding:30px;text-align:center'>" +

                "<h1>NovaBank</h1>" +
                "<h2>Withdraw Money</h2>" +

               "<p style='color:#64748b;margin-bottom:5px'>CURRENT BALANCE</p>" +
"<h2 style='color:#059669;font-size:30px;margin-top:5px'>₹" +
String.format("%.2f", balance) +
"</h2>" +

                "<form method='post' action='/withdraw'>" +

                "<input type='number' name='amount' " +
                "placeholder='Enter amount' min='1' required " +
          "style='padding:14px;width:80%;margin:10px;border:2px solid #a7f3d0;border-radius:10px;font-size:16px'>" +

                "<br><br>" +

                "<button type='submit' style='padding:12px 40px'>" +
                "Withdraw</button>" +

                "</form>" +

                "<br>" +
                "<a href='/dashboard'>Back to Dashboard</a>" +

                "</div>" +
                "</body>" +
                "</html>";

        send(exchange, html);

    } else if ("POST".equalsIgnoreCase(
            exchange.getRequestMethod())) {

        String body = new String(
                exchange.getRequestBody().readAllBytes());

        String amountText =
                body.replace("amount=", "");

        double amount =
                Double.parseDouble(amountText);

        if (amount <= 0) {

            send(exchange,
                    "<html><body style='font-family:Arial;text-align:center;padding:40px'>" +
                    "<h1>NovaBank</h1>" +
                    "<h2>Invalid Amount</h2>" +
                    "<p>Please enter a valid amount.</p>" +
                    "<a href='/withdraw'>Try Again</a>" +
                    "</body></html>");

            return;
        }

        if (amount > balance) {

            send(exchange,
                    "<html><body style='font-family:Arial;text-align:center;padding:40px'>" +
                    "<h1>NovaBank</h1>" +
                    "<h2>Insufficient Balance</h2>" +
                    "<p>You cannot withdraw more than your available balance.</p>" +
                    "<p>Available Balance: ₹" +
                    String.format("%.2f", balance) +
                    "</p>" +
                    "<a href='/withdraw'>Try Again</a>" +
                    "</body></html>");

            return;
        }

        double previousBalance = balance;

        balance = balance - amount;

        String transactionId =
                "NB" + System.currentTimeMillis();

        transactions +=
                "<div style='background:white;padding:20px;margin:15px 0;border-radius:8px'>" +
                "<h3>Withdrawal</h3>" +
                "<p><b>Transaction ID:</b> " +
                transactionId + "</p>" +
                "<p><b>Amount:</b> ₹" +
                String.format("%.2f", amount) + "</p>" +
                "<p><b>Balance:</b> ₹" +
                String.format("%.2f", balance) + "</p>" +
                "<p><b>Status:</b> SUCCESSFUL</p>" +
                "</div>";

        String response =
                "<html>" +
                "<head>" +
"<meta charset='UTF-8'>" +
                "<title>NovaBank - Withdrawal Receipt</title>" +
                "</head>" +

                "<body style='font-family:Arial;background:#f4f6f8;padding:20px'>" +

                "<div style='max-width:500px;margin:auto;background:white;padding:30px;box-shadow:0 2px 10px rgba(0,0,0,0.15)'>" +

                "<div style='text-align:center'>" +
                "<h1>NovaBank</h1>" +
                "<p>TRANSACTION RECEIPT</p>" +
                "</div>" +

                "<hr>" +

                "<p><b>Transaction Type:</b> Withdrawal</p>" +

                "<p><b>Transaction ID:</b><br>" +
                transactionId + "</p>" +

                "<p><b>Account:</b> Admin</p>" +

                "<hr>" +

                "<p>Amount Withdrawn</p>" +

                "<h1 style='text-align:center'>₹" +
                String.format("%.2f", amount) +
                "</h1>" +

                "<hr>" +

                "<p><b>Previous Balance:</b> ₹" +
                String.format("%.2f", previousBalance) +
                "</p>" +

                "<p><b>New Balance:</b> ₹" +
                String.format("%.2f", balance) +
                "</p>" +

                "<p><b>Status:</b> SUCCESSFUL</p>" +

                "<hr>" +

                "<p style='text-align:center'>" +
                "Thank you for banking with NovaBank." +
                "</p>" +

                "<div style='text-align:center'>" +

                "<button onclick='window.print()' " +
                "style='padding:12px 30px'>" +
                "Print Receipt</button>" +

                "<br><br>" +

                "<a href='/dashboard'>Back to Dashboard</a>" +

                "</div>" +

                "</div>" +
                "</body>" +
                "</html>";

        send(exchange, response);
    }
});
// TRANSFER
server.createContext("/transfer", exchange -> {

    if ("GET".equalsIgnoreCase(exchange.getRequestMethod())) {

        String html =
                "<html>" +
                "<head>" +
"<meta charset='UTF-8'>" +
                "<title>NovaBank - Transfer</title>" +
                "<meta name='viewport' content='width=device-width, initial-scale=1'>" +
                "</head>" +

                "<body style='font-family:Arial;background:#f4f6f8;padding:30px'>" +

                "<div style='max-width:500px;margin:auto;background:white;padding:30px;text-align:center'>" +

                "<h1>NovaBank</h1>" +
                "<h2>Transfer Money</h2>" +

                "<p>Available Balance</p>" +
                "<h2>₹" + String.format("%.2f", balance) + "</h2>" +

                "<form method='post' action='/transfer'>" +

                "<input type='text' name='recipient' " +
                "placeholder='Recipient Name' required " +
                "style='padding:12px;width:80%;margin:10px'>" +

                "<br>" +

                "<input type='text' name='account' " +
                "placeholder='Account Number' required " +
                "style='padding:12px;width:80%;margin:10px'>" +

                "<br>" +

                "<input type='number' name='amount' " +
                "placeholder='Enter amount' min='1' required " +
                "style='padding:12px;width:80%;margin:10px'>" +

                "<br><br>" +

                "<button type='submit' style='padding:12px 40px'>" +
                "Transfer</button>" +

                "</form>" +

                "<br>" +
                "<a href='/dashboard'>Back to Dashboard</a>" +

                "</div>" +
                "</body>" +
                "</html>";

        send(exchange, html);

    } else if ("POST".equalsIgnoreCase(
            exchange.getRequestMethod())) {

        String body = new String(
                exchange.getRequestBody().readAllBytes());

        String[] parts = body.split("&");

        String recipient =
                parts[0].replace("recipient=", "");

        String account =
                parts[1].replace("account=", "");

        String amountText =
                parts[2].replace("amount=", "");

        double amount =
                Double.parseDouble(amountText);

        if (amount <= 0) {

            send(exchange,
                    "<html><body style='font-family:Arial;text-align:center;padding:40px'>" +
                    "<h1>NovaBank</h1>" +
                    "<h2>Invalid Amount</h2>" +
                    "<p>Please enter a valid amount.</p>" +
                    "<a href='/transfer'>Try Again</a>" +
                    "</body></html>");

            return;
        }

        if (amount > balance) {

            send(exchange,
                    "<html><body style='font-family:Arial;text-align:center;padding:40px'>" +
                    "<h1>NovaBank</h1>" +
                    "<h2>Transfer Failed</h2>" +
                    "<p>Insufficient balance.</p>" +
                    "<p>Available Balance: ₹" +
                    String.format("%.2f", balance) +
                    "</p>" +
                    "<a href='/transfer'>Try Again</a>" +
                    "</body></html>");

            return;
        }

        double previousBalance = balance;

        balance = balance - amount;

        String transactionId =
                "NB" + System.currentTimeMillis();

        transactions +=
                "<div style='background:white;padding:20px;margin:15px 0;border-radius:8px'>" +
                "<h3>Transfer</h3>" +
                "<p><b>Transaction ID:</b> " +
                transactionId + "</p>" +
                "<p><b>Recipient:</b> " +
                recipient + "</p>" +
                "<p><b>Account:</b> " +
                account + "</p>" +
                "<p><b>Amount:</b> ₹" +
                String.format("%.2f", amount) + "</p>" +
                "<p><b>Balance:</b> ₹" +
                String.format("%.2f", balance) + "</p>" +
                "<p><b>Status:</b> SUCCESSFUL</p>" +
                "</div>";

        String response =
                "<html>" +
                "<head>" +
"<meta charset='UTF-8'>" +
                "<title>NovaBank - Transfer Receipt</title>" +
                "</head>" +

                "<body style='font-family:Arial;background:#f4f6f8;padding:20px'>" +

                "<div style='max-width:500px;margin:auto;background:white;padding:30px;box-shadow:0 2px 10px rgba(0,0,0,0.15)'>" +

                "<div style='text-align:center'>" +
                "<h1>NovaBank</h1>" +
                "<p>TRANSACTION RECEIPT</p>" +
                "</div>" +

                "<hr>" +

                "<p><b>Transaction Type:</b> Transfer</p>" +

                "<p><b>Transaction ID:</b><br>" +
                transactionId + "</p>" +

                "<p><b>Recipient:</b> " +
                recipient + "</p>" +

                "<p><b>Account Number:</b> " +
                account + "</p>" +

                "<hr>" +

                "<p>Amount Transferred</p>" +

                "<h1 style='text-align:center'>₹" +
                String.format("%.2f", amount) +
                "</h1>" +

                "<hr>" +

                "<p><b>Previous Balance:</b> ₹" +
                String.format("%.2f", previousBalance) +
                "</p>" +

                "<p><b>New Balance:</b> ₹" +
                String.format("%.2f", balance) +
                "</p>" +

                "<p><b>Status:</b> SUCCESSFUL</p>" +

                "<hr>" +

                "<p style='text-align:center'>" +
                "Thank you for banking with NovaBank." +
                "</p>" +

                "<div style='text-align:center'>" +

                "<button onclick='window.print()' " +
                "style='padding:12px 30px'>" +
                "Print Receipt</button>" +

                "<br><br>" +

                "<a href='/dashboard'>Back to Dashboard</a>" +

                "</div>" +

                "</div>" +
                "</body>" +
                "</html>";

        send(exchange, response);
    }
});
        server.start();

        System.out.println("NovaBank server started!");
        System.out.println("Open http://localhost:8081");
    }

    private static void send(
            HttpExchange exchange,
            String html) throws IOException {

      byte[] data = html.getBytes(StandardCharsets.UTF_8);

exchange.getResponseHeaders().set(
        "Content-Type", "text/html; charset=UTF-8");

        exchange.sendResponseHeaders(
                200, data.length);

        try (OutputStream output =
                     exchange.getResponseBody()) {

            output.write(data);
        }
    }
}
