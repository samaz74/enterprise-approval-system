package io.github.samaz74.approval.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
public class ExceptionFormat {
    private String message;
    private int code;
    private String path;
}
