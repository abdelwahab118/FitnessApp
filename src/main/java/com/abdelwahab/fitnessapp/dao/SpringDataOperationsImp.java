package com.abdelwahab.fitnessapp.dao;

import com.abdelwahab.fitnessapp.exceptions.DataOperationException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.IncorrectResultSizeDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.jdbc.core.simple.SimpleJdbcCall;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class SpringDataOperationsImp implements SpringDataOperations {
    private final NamedParameterJdbcTemplate namedParameterJdbcTemplate;

    @Autowired
    public SpringDataOperationsImp(NamedParameterJdbcTemplate namedParameterJdbcTemplate) {
        this.namedParameterJdbcTemplate = namedParameterJdbcTemplate;
    }


    @Override
    @Transactional
    public int executeCommand(String command, SqlParameterSource parameterSource) {
        try {
            return namedParameterJdbcTemplate.update(command, parameterSource);
        } catch (Exception e) {
            throw new DataOperationException("Failed To Execute Command: " + command, e);
        }
    }

    @Override
    public <T> List<T> queryData(String query, SqlParameterSource parameterSource, Class<T> type) {
        try {
            return namedParameterJdbcTemplate.query(query, parameterSource, BeanPropertyRowMapper.newInstance(type));
        } catch (Exception e) {
            throw new DataOperationException("Failed To Execute Query: " + query, e);
        }
    }

    @Override
    public <T> Optional<T> querySingle(String query, SqlParameterSource parameterSource, Class<T> type) {
        try {
            T result = namedParameterJdbcTemplate.queryForObject(query, parameterSource, BeanPropertyRowMapper.newInstance(type));
            return Optional.ofNullable(result);
        } catch (IncorrectResultSizeDataAccessException rowException) {
            return Optional.empty();
        } catch (Exception e) {
            throw new DataOperationException("Failed To Execute Query: " + query, e);
        }
    }

    @Override
    public Map<String, Object> executeProcedure(String procedureName, MapSqlParameterSource parameterSource) {
        try {
            SimpleJdbcCall simpleJdbcCall = new SimpleJdbcCall(namedParameterJdbcTemplate.getJdbcTemplate())
                    .withProcedureName(procedureName);
            return simpleJdbcCall.execute(parameterSource);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
