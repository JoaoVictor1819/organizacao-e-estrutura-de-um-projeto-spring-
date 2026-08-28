package com.orgnizacao.contruindo.exception;

import java.util.Map;

public record ErrorDto(Map<String, String> erros) {
}
