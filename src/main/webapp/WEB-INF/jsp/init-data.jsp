<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en" xmlns:c="http://www.w3.org/1999/XSL/Transform">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Tennis Scoreboard | Initialize Data</title>
    <link rel="preconnect" href="https://fonts.googleapis.com">
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
    <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;500;700&display=swap" rel="stylesheet">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    <script src="${pageContext.request.contextPath}/js/app.js"></script>
    <style>
        /* Стили для сообщения */
        .alert {
            padding: 15px;
            margin: 15px 0;
            border-radius: 6px;
            font-size: 14px;
            text-align: center;
        }

        .alert-info {
            background-color: #e7f3ff;
            border: 1px solid #b3d7ff;
            color: #0066cc;
        }

        /* Стили для заблокированной кнопки */
        .form-button.disabled {
            background-color: #cccccc;
            cursor: not-allowed;
            opacity: 0.7;
        }

        .form-button.disabled:hover {
            background-color: #cccccc;
            transform: none;
        }

        /* Дополнительно можно добавить тултип при наведении */
        .form-button[disabled] {
            position: relative;
        }

        .form-button[disabled]:hover::after {
            content: "Данные уже инициализированы";
            position: absolute;
            bottom: 100%;
            left: 50%;
            transform: translateX(-50%);
            background-color: #333;
            color: white;
            padding: 5px 10px;
            border-radius: 4px;
            font-size: 12px;
            white-space: nowrap;
            margin-bottom: 5px;
        }
    </style>
</head>
<body>
<header class="header">
    <section class="nav-header">
        <div class="brand">
            <div class="nav-toggle">
                <img src="${pageContext.request.contextPath}/images/menu.png" alt="Logo" class="logo">
            </div>
            <span class="logo-text">TennisScoreboard</span>
        </div>
        <div>
            <nav class="nav-links">
                <a class="nav-link" href="${pageContext.request.contextPath}/index">Home</a>
                <a class="nav-link" href="${pageContext.request.contextPath}/matches">Matches</a>
            </nav>
        </div>
    </section>
</header>
<main>
    <div class="container">
        <h1>Add Data</h1>
        <div class="init-data-image"></div>

        <!-- Сообщение, если данные уже инициализированы -->
        <c:if test="${not canInitialize}">
            <div class="alert alert-info">
                <p>Завершённых матчей уже достаточно. Новые данные не могут быть сгенерированы.</p>
            </div>
        </c:if>

        <div class="form-container center">
            <form method="post" action="${pageContext.request.contextPath}/init-data">
                <div class="form-group">
                    <label class="label-player" for="matchCount">Number of Matches</label>
                    <input class="input-player" type="number" id="matchCount" name="matchCount"
                           min="1" max="100" value="10" required>
                </div>

                <div class="form-group">
                    <label class="label-player" for="nameSet">Name Set</label>
                    <select class="input-player" id="nameSet" name="nameSet" required>
                        <option value="REAL">Real Tennis Players</option>
                        <option value="COMICS" selected>Comics Characters</option>
                    </select>
                </div>

                <!-- Условное отображение кнопки -->
                <c:choose>
                    <c:when test="${canInitialize}">
                        <input class="form-button" type="submit" value="Generate Data">
                    </c:when>
                    <c:otherwise>
                        <input class="form-button disabled" type="button" value="Generate Data" disabled>
                    </c:otherwise>
                </c:choose>
            </form>
        </div>
    </div>
</main>
<footer>
    <div class="footer">
        <p>&copy; Tennis Scoreboard, project from <a href="https://zhukovsd.github.io/java-backend-learning-course/">zhukovsd/java-backend-learning-course</a>
            roadmap.</p>
    </div>
</footer>
</body>
</html>