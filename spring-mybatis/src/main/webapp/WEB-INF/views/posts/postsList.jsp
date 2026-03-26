<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>

<!DOCTYPE html>
<html>
    <head>
        <meta charset="utf-8">
        <title></title>
        <script>
            const check=()=>{
                if(!frm.findType.value  || frm.findType.value=='0'){
                    alert('검색유형을 선택하세요');
                    frm.findType.focus();
                    return false;
                }
                if(!frm.findKeyword.value.trim()){
                    alert('검색어를 입력하세요');
                    frm.findKeyword.focus();
                    return false;
                }
                return true;//true반환하면 submit된다
            }
        </script>
    </head>
    <body>
        <h1 class="text-center my-3">Post List</h1>
        <div class="wrap">
            <div class="text-center py-3">
                <a href="/posts/form">글쓰기</a>|<a href="/posts/list">글목록</a>
            </div>
            <c:if test="${page.findKeyword !=null and page.findKeyword != ''}">
                <h3 class="text-secondary text-center">검색어 : ${page.findKeyword} </h3>
            </c:if>
            <!-- 검색 form ------------------ -->
            <div class="py-3 text-center" id="divFind">
                <form name="frm" action="list" onsubmit="return check()">
                    <select name="findType">
                        <option value="0">::검색 유형::</option>
                        <option value="1">제  목</option>
                        <option value="2">작성자</option>
                        <option value="3">글내용</option>
                    </select>
                    <input type="text" name="findKeyword" required placeholder="검색어 입력하세요">
                    <button class="btn btn-info">검  색</button>
                </form>
            </div>
            <!-- -------------------------- -->
             <ul id="posts">
                   <li>글번호</li>
                   <li>글제목</li>
                   <li>작성자</li>
                   <li>작성일</li>
                   <li>조회수</li>
                  <!-- ------- -->
                  <c:if test="${ list ==null || empty list }">
                    <li style="width:100%">
                        <b>데이터가 없습니다</b>
                    </li>
                  </c:if>
                  <c:if test="${list !=null && not empty list}">
                    <c:forEach var="dto" items="${list}">
                          <li>${dto.getId()}</li>
                          <li><a href="/posts/view?id=${dto.id}">
                          <c:out value="${dto.getTitle()}" />
                          </a>
                          &nbsp;&nbsp;&nbsp;&nbsp;
                           <c:if test="${dto.fileName != null}">
                                 <img src="/images/attach.PNG" style="width:1.2em">
                           </c:if>
                          </li>
                          <li>${dto.name}</li>
                          <li>

                            <fmt:formatDate value="${dto.wdate}" pattern="yy-MM-dd"/>
                            <!-- yy: 년도 MM: 월 dd: 일 HH:시(24시간) mm:분 ss: 초 -->
                          </li>
                          <li>${dto.readNum}</li>
                    </c:forEach>
                  </c:if>
             </ul>
             <div class="clear"></div>
             <div class="total" style="display:flex;justify-content:space-around">
                <span>총 게시글 수: ${totalCount} 개</span>
                <span class="text-danger">${page.pageNum} page/ ${page.pageCount} pages</span>
             </div>
             <div class="pageNavi text-center mt-4">
                <!-- 페이지 네비 (페이징 블럭 처리 안할 경우)-->
              <%--
                    <c:forEach var="i" begin="1" end="${page.pageCount}" step="1">
                         [<a href="/posts/list?pageNum=${i}">${i}</a>]
                    </c:forEach>
                --%>
                <!-- 페이지 네비 (페이징 블럭 처리를 적용할 경우) -->
                <c:set var="qStr" value="&findType=${page.findType}&findKeyword=${page.findKeyword}" />

                <c:if test="${page.prevBlock>0}">
                    <a href="/posts/list?pageNum=${page.prevBlock}${qStr}">Prev</a>|
                </c:if>
                <c:forEach var="i" begin="${page.prevBlock+1}" end="${page.nextBlock-1}" step="1">
                    <c:if test="${i <= page.pageCount}">
                        <c:if test="${i == page.pageNum}">
                         [<a style="color:red" href="/posts/list?pageNum=${i}${qStr}">${i}</a>]
                        </c:if>
                        <c:if test="${i != page.pageNum}">
                          [<a href="/posts/list?pageNum=${i}${qStr}">${i}</a>]
                        </c:if>
                    </c:if>
                </c:forEach>
                 <c:if test="${page.nextBlock <= page.pageCount}">
                    |<a href="/posts/list?pageNum=${page.nextBlock}${qStr}">Next</a>
                </c:if>
             </div>
        </div>
    </body>
</html>