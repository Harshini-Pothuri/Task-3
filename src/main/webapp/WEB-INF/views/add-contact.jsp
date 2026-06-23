<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c"  uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Add Contact</title>
  <style>
    * { box-sizing: border-box; margin: 0; padding: 0; }
    body { font-family: 'Segoe UI', sans-serif; background: #f4f6fb; color: #1a1a2e; min-height: 100vh; }
    nav { background: #1a1a2e; color: #fff; padding: 1rem 2rem;
          display: flex; align-items: center; justify-content: space-between; }
    nav .brand { font-size: 1.2rem; font-weight: 700; }
    nav a { color: #a0aec0; text-decoration: none; margin-left: 1.5rem; font-size: .9rem; }
    nav a:hover { color: #fff; }
    main { max-width: 520px; margin: 3rem auto; padding: 0 1rem; }
    h1 { font-size: 1.8rem; margin-bottom: .3rem; }
    .subtitle { color: #666; margin-bottom: 2rem; }
    .card { background: #fff; border-radius: 12px; padding: 2rem;
            box-shadow: 0 2px 12px rgba(0,0,0,.08); }
    .field { margin-bottom: 1.25rem; }
    label { display: block; font-size: .8rem; font-weight: 600;
            text-transform: uppercase; letter-spacing: .06em;
            color: #666; margin-bottom: .4rem; }
    input { width: 100%; padding: .75rem 1rem; border: 1.5px solid #e2e8f0;
            border-radius: 8px; font-size: 1rem; font-family: inherit;
            outline: none; transition: border-color .2s; }
    input:focus { border-color: #4f46e5; box-shadow: 0 0 0 3px rgba(79,70,229,.12); }
    .field.error input { border-color: #e53e3e; }
    .error-msg { color: #e53e3e; font-size: .83rem; margin-top: .3rem; }
    .btn { background: #4f46e5; color: #fff; border: none; border-radius: 8px;
           padding: .85rem 2rem; font-size: 1rem; font-weight: 600;
           cursor: pointer; width: 100%; margin-top: .5rem; transition: background .2s; }
    .btn:hover { background: #4338ca; }
  </style>
</head>
<body>
<nav>
  <span class="brand">&#9749; ContactBook</span>
  <div>
    <a href="${pageContext.request.contextPath}/add">Add Contact</a>
    <a href="${pageContext.request.contextPath}/contacts">View All</a>
  </div>
</nav>
<main>
  <h1>Add Contact</h1>
  <p class="subtitle">Fill in the details below to save a new contact.</p>
  <div class="card">
    <form action="${pageContext.request.contextPath}/add" method="POST">

      <div class="field ${not empty errors['name'] ? 'error' : ''}">
        <label for="name">Full Name</label>
        <input id="name" name="name" type="text"
               value="${fn:escapeXml(name)}"
               placeholder="e.g. Priya Sharma">
        <c:if test="${not empty errors['name']}">
          <div class="error-msg">&#9888; ${errors['name']}</div>
        </c:if>
      </div>

      <div class="field ${not empty errors['email'] ? 'error' : ''}">
        <label for="email">Email Address</label>
        <input id="email" name="email" type="email"
               value="${fn:escapeXml(email)}"
               placeholder="e.g. priya@gmail.com">
        <c:if test="${not empty errors['email']}">
          <div class="error-msg">&#9888; ${errors['email']}</div>
        </c:if>
      </div>

      <div class="field ${not empty errors['phone'] ? 'error' : ''}">
        <label for="phone">Phone Number</label>
        <input id="phone" name="phone" type="tel"
               value="${fn:escapeXml(phone)}"
               placeholder="e.g. +91 98765 43210">
        <c:if test="${not empty errors['phone']}">
          <div class="error-msg">&#9888; ${errors['phone']}</div>
        </c:if>
      </div>

      <button type="submit" class="btn">&#10003; Save Contact</button>
    </form>
  </div>
</main>
</body>
</html>