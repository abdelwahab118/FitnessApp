package com.abdelwahab.fitnessapp.dao;

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public interface SpringDataOperations {
    int executeCommand(String command, SqlParameterSource parameterSource);

    <T> List<T> queryData(String query, SqlParameterSource parameterSource, Class<T> type);

    <T> Optional<T> querySingle(String query, SqlParameterSource parameterSource, Class<T> type);

    Map<String, Object> executeProcedure(String procedureName, MapSqlParameterSource parameterSource);
}
