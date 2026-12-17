package com.example.weather_monitor.repository;

import com.example.weather_monitor.dto.AlertRuleRequest;
import com.example.weather_monitor.model.AlertRule;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class AlertRuleRepository {
    private final JdbcClient jdbc;

    public AlertRuleRepository(JdbcClient jdbc) {
        this.jdbc = jdbc;
    }

    public List<AlertRule> findAll() {
        return jdbc.sql("""
                        SELECT * FROM alert_rule
                        ORDER BY alert_rule_id
                        """)
                .query(AlertRule.class)
                .list();
    }

    public Optional<AlertRule> findById(long id) {
        return jdbc.sql("""
                        SELECT * FROM alert_rule
                        WHERE alert_rule_id = :id
                        """)
                .param("id", id)
                .query(AlertRule.class)
                .optional();
    }

    public AlertRule insert(AlertRuleRequest alertRuleRequest) {
        return jdbc.sql("""
                INSERT INTO alert_rule(city_id, metric, operator, threshold)
                VALUES(:city_id, :metric, :operator, :threshold)
                RETURNING * """)
                .param("city_id", alertRuleRequest.cityId())
                .param("metric", alertRuleRequest.metric())
                .param("operator", alertRuleRequest.operator())
                .param("threshold", alertRuleRequest.threshold())
                .query(AlertRule.class)
                .single();
    }

    public Optional<AlertRule> update(long id, AlertRuleRequest alertRuleRequest) {
        return jdbc.sql("""
                        UPDATE alert_rule
                        SET city_id = :city_id, metric = :metric,
                            operator = :operator, threshold = :threshold
                        WHERE alert_rule_id = :id
                        RETURNING *
                        """)
                .param("id", id)
                .param("city_id", alertRuleRequest.cityId())
                .param("metric", alertRuleRequest.metric())
                .param("operator", alertRuleRequest.operator())
                .param("threshold", alertRuleRequest.threshold())
                .query(AlertRule.class)
                .optional();
    }

    public int delete(long id) {
        return jdbc.sql("""
                        DELETE FROM alert_rule
                        WHERE alert_rule_id = :id
                        """)
                .param("id", id)
                .update();
    }

    public List<AlertRule> findByCityId(long cityId) {
        return jdbc.sql("""
                        SELECT * FROM alert_rule
                        WHERE city_id = :cityId
                        """)
                .param("cityId", cityId)
                .query(AlertRule.class)
                .list();
    }
}
