<%-- Add this block after </div> of page-header --%>
<form action="${pageContext.request.contextPath}/contacts" method="get"
      style="margin-bottom:2rem; display:flex; gap:.6rem;">
    <input type="text" name="search"
           value="${fn:escapeXml(search)}"
           placeholder="Search by name or email..."
           style="flex:1; padding:.7rem 1rem; border:1.5px solid #e2e8f0;
                  border-radius:8px; font-size:1rem; outline:none;">
    <button type="submit"
            style="background:#4f46e5; color:#fff; border:none;
                   padding:.7rem 1.4rem; border-radius:8px;
                   font-weight:600; cursor:pointer;">
        Search
    </button>
    <c:if test="${not empty search}">
        <a href="${pageContext.request.contextPath}/contacts"
           style="background:#e2e8f0; color:#333; text-decoration:none;
                  padding:.7rem 1rem; border-radius:8px; font-weight:600;">
            Clear
        </a>
    </c:if>
</form>