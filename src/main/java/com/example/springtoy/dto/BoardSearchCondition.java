package com.example.springtoy.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BoardSearchCondition {
    private String title;
    private String content;
    private String writerName;
}
