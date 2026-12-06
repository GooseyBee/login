# Login

Servlet과 JSP를 사용해서 로그인 기능을 단계별로 구현하기.

## Step 01
- HTML로 간단한 로그인 화면 만들기
- form을 통해 입력한 id, pwd를 info.jsp로 전달
- request.getParameter()로 입력값을 받아 화면에 출력

## Step 02
- Servlet을 추가해서 로그인 처리
- @WebServlet으로 URL 연결
- id와 pwd가 모두 입력되어 있으면 info.jsp로 forward
- 둘 중 하나라도 입력하지 않았으면 로그인 페이지로 redirect

## Step 03
- Cookie를 사용해서 ID 기억하기 기능 추가
- 체크박스를 선택하면 입력한 id를 Cookie에 저장
- Cookie의 유효기간은 24시간으로 설정
- 체크박스를 선택하지 않으면 기존 Cookie 삭제
- login.html을 login.jsp로 변경
- 저장된 Cookie가 있으면 로그인 화면에 id 자동 입력

## Step 04
- equals()를 사용해서 id, pwd가 일치하는지 확인
- null일 때 예외가 발생하지 않도록 문자열 리터럴과 참조변수의 위치를 바꿔서 비교
- 처음에는 미입력과 불일치 모두 같은 오류 메시지를 출력했는데, 두 경우를 구분하도록 조건문 수정
- redirect할 때 query string으로 error 값 전달
- login.jsp에서 error 값에 따라 다른 메시지 출력
  - empty: ID와 PWD를 입력해주세요.
  - invalid: ID 또는 PWD가 불일치합니다.
