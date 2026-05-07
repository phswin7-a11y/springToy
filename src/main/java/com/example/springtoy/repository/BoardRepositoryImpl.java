package com.example.springtoy.repository;

import com.example.springtoy.dto.BoardDTO;
import com.example.springtoy.dto.BoardSearchCondition;
import com.example.springtoy.entity.QBoard;
import com.example.springtoy.entity.QUser;
import com.querydsl.core.types.Projections;
import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.jpa.impl.JPAQueryFactory;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.util.StringUtils;

import java.util.List;

@RequiredArgsConstructor
public class BoardRepositoryImpl implements BoardRepositoryCustom {

    private final JPAQueryFactory queryFactory;

    @Override
    public Page<BoardDTO.Response> search(BoardSearchCondition condition, Pageable pageable) {
        QBoard board = QBoard.board;
        QUser user = QUser.user;

        List<BoardDTO.Response> content = queryFactory
                .select(Projections.constructor(BoardDTO.Response.class,
                        board.id,
                        board.title,
                        board.content,
                        user.username,
                        board.createdAt,
                        board.updatedAt
                ))
                .from(board)
                .leftJoin(board.writer, user)
                .where(
                        titleEq(condition.getTitle()),
                        contentContains(condition.getContent()),
                        writerNameEq(condition.getWriterName())
                )
                .offset(pageable.getOffset())
                .limit(pageable.getPageSize())
                .orderBy(board.createdAt.desc())
                .fetch();

        long total = queryFactory
                .select(board.count())
                .from(board)
                .leftJoin(board.writer, user)
                .where(
                        titleEq(condition.getTitle()),
                        contentContains(condition.getContent()),
                        writerNameEq(condition.getWriterName())
                )
                .fetchOne();

        return new PageImpl<>(content, pageable, total);
    }

    private BooleanExpression titleEq(String title) {
        return StringUtils.hasText(title) ? QBoard.board.title.eq(title) : null;
    }

    private BooleanExpression contentContains(String content) {
        return StringUtils.hasText(content) ? QBoard.board.content.contains(content) : null;
    }

    private BooleanExpression writerNameEq(String writerName) {
        return StringUtils.hasText(writerName) ? QUser.user.username.eq(writerName) : null;
    }
}
