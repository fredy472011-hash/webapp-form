<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import ="java.util.List"%>
<%
List<String> errores = (List<String>)request.getAttribute("errores");
%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Formulario de Usuarios</title>
    <style>
        body {
             font-family: Arial, sans-serif;
             background-image: url('https://wallpapers.com/images/featured/1920-x-1080-hd-1qq8r4pnn8cmcew4.webp');
             background-size: cover;
             background-repeat: no-repeat;
             background-position: center;
             min-height: 100vh;
             margin: 0;
             padding-top: 0px;
             overflow-y: scroll;
        }
        h3 {
            color:  white;
            font-size: 25px;
            text-align: center;
            text-transform: uppercase;
            margin-top: 20px;
            margin-bottom: 10px;
            text-shadow: 1px 1px 3px #000;
        }

        form {
            width: 620px;
            overflow: visible;
            margin: 20px auto;
            padding: 30px 50px;
            border: 2px solid #D82822;
            border-radius: 8px;
            background-color: rgba(255, 255, 255, 0.93);
            box-shadow: 0 8px 16px rgba(0,0,0,0.15);
        }
        form:hover {
            transform: translateY(-4px);
            box-shadow: 0 12px 24px rgba(0, 0, 0, 0.15);
            transition: all 0.3s ease;
        }

        .form-group {
            margin-bottom: 12px;
        }
        .form-group div {
            display: flex;
            align-items: center;
            gap: 6px;
        }
        label {
            display: block;
            margin-bottom: 4px;
            font-weight: bold;
            margin: 0;
        }
        select {
            width: 100%;
            padding: 6px;
            border-radius: 6px;
            border: 1px solid #ccc;
            font-family: "Segoe UI", Tahoma, Geneva, Verdana, sans-serif;
            font-size: 14px;
            box-sizing: border-box;
        }
        .errores {
            background-color: #f44336;
            color: white;
            font-size: 14px;
            text-align: left;
            text-transform: uppercase;
            margin-top: -15px;
            margin-bottom: 15px;
            padding: 12px 16px;
            list-style: none;
            border-radius: 6px;
            text-shadow: 1px 1px 3px #000;
            position: relative;
            animation: fadeIn 0.6s ease-in-out;
        }
        @keyframes fadeIn {
            from { opacity: 0; transform: translateY(-8px); }
            to { opacity: 1; transform: translateY(0); }
        }
        .errores li {
            margin-bottom: 4px;
        }
        .errores li::before {
            content: "⚠️ ";
            margin-right: 6px;
        }
        select[multiple] {
            height: 100px;
        }

        input[type="text"],
        input[type="password"],
        input[type="submit"] {
            font-family: "Segoe UI", Tahoma, Geneva, Verdana, sans-serif;
            font-size: 14px;
            color: #222;
            background-color: #fff;
            width: 100%;
            padding: 6px;
            box-sizing: border-box;
            border-radius: 6px;
            border: 1px solid #ccc;
        }


        input[type="submit"] {
            background-color: #D82822;
            color: white;
            border: none;
            padding: 10px;
            font-size: 16px;
            border-radius: 4px;
            cursor: pointer;
            transition: background-color 0.3s ease;
        }

        input[type="submit"]:hover {
            background-color: #a61d19;
        }

        input[type="checkbox"] {
            vertical-align: middle;
            margin-right: 6px;
        }

        .checkbox-group {
            display: flex;
            align-items: center;
            gap: 6px;
            margin-bottom: 6px;
        }

    </style>
</head>

<body>
<h3>Formulario de Usuarios</h3>
<form action="registro" method="post">
<%
if(errores!=null && errores.size()>0){
%>
<ul class="errores">
<% for(String error: errores){%>
<li><%=error%></li>
<%}%>
</ul>
<%}%>
    <div class="form-group">
        <label for="username">Usuario</label>
        <input type="text" name="username" id="username" required>
    </div>

    <div class="form-group">
        <label for="password">Password</label>
        <input type="password" name="password" id="password" required>
    </div>

    <div class="form-group">
        <label for="email">Email</label>
        <input type="text" name="email" id="email" required>
    </div>

    <div class="form-group">
        <label for="pais">Pais</label>
        <div>
            <select name="pais" id="pais">
                <option value="">-- seleccionar --</option>
                <option value="ES">España</option>
                <option value="MX">México</option>
                <option value="CL">Chile</option>
                <option value="AR">Argentina</option>
                <option value="PY">Paraguay</option>
                <option value="PE">Perú</option>
                <option value="CO">Colombia</option>
                <option value="VE">Venezuela</option>
            </select>
        </div>
    </div>

    <div class="form-group">
        <label for="lenguajes">Lenguajes de programacion</label>
        <div>
            <select name="lenguajes" id="lenguajes" multiple>
                <option value="java" selected>Java SE</option>
                <option value="jakartaee">Jakarta EE9</option>
                <option value="spring">Spring Boot</option>
                <option value="js" selected>JavaScript</option>
                <option value="angular">Angular</option>
                <option value="react">React</option>

            </select>
        </div>
    </div>

    <div class="form-group">
        <label>Roles</label>
        <div  class="checkbox-group">
            <input type="checkbox" name="roles" value="ROLE_ADMIN">
            <label>Administrador</label>
        </div>
        <div class="checkbox-group">
            <input type="checkbox" name="roles" value="ROLE_USER" checked>
            <label>Usuario</label>
        </div>
        <div class="checkbox-group">
            <input type="checkbox" name="roles" value="ROLE_MODERATOR">
            <label>Moderador</label>
        </div>
    </div>

    <div class="form-group">
        <label>Idiomas</label>
        <div class="checkbox-group">
            <input type="radio" name="idioma" value="Español">
            <label>Español</label>
        </div>
        <div class="checkbox-group">
            <input type="radio" name="idioma" value="Inglés">
            <label>Inglés</label>
        </div>
        <div class="checkbox-group">
            <input type="radio" name="idioma" value="Francés">
            <label>Frances</label>
        </div>
    </div>

    <div class="form-group">
        <label for="habilitar">Habilitar</label>
        <div class="checkbox-group">
            <input type="checkbox" name="habilitar" id="habilitar" checked>
        </div>
    </div>

    <div>
        <input type="submit" value="Enviar">
    </div>

    <input type="hidden" name="secreto"  value="12345">

</form>

</body>
</html>
