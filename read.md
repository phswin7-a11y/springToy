스프링부트, jpa, mysql 기준으로 restapi 서버생성해줘 
table
t_board
t_user
t_Comment

1. t_board (게시판 글 테이블)
컬럼명	타입	설명
board_id	INT (PK, AUTO_INCREMENT)	게시글 고유 ID
user_id	INT (FK)	작성자 ID (t_user 참조)
title	VARCHAR(200)	글 제목
content	TEXT	글 내용
created_at	DATETIME	작성일시
updated_at	DATETIME	수정일시


2. t_user (사용자 테이블)
컬럼명	타입	설명
user_id	INT (PK, AUTO_INCREMENT)	사용자 고유 ID
username	VARCHAR(50)	사용자 이름(닉네임)
email	VARCHAR(100)	이메일
password	VARCHAR(255)	비밀번호(암호화 저장)
created_at	DATETIME	가입일시
last_login	DATETIME	마지막 로그인 일시


3. t_comment (댓글 테이블)
컬럼명	타입	설명
comment_id	INT (PK, AUTO_INCREMENT)	댓글 고유 ID
board_id	INT (FK)	게시글 ID (t_board 참조)
user_id	INT (FK)	작성자 ID (t_user 참조)
content	TEXT	댓글 내용
created_at	DATETIME	작성일시
updated_at	DATETIME	수정일시
step	INT	댓글 단계(0=원댓글, 1=대댓글, 2=대대댓글…)


3개의 테이블을 기준으로 CRUD 만들어줘
구조는
컨틀롤러
엔티티
디티오
서비스
서비스임플
레파지스토리

이렇게 해주고 최신트랜드가아니라면 변경가능하다