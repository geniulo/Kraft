package io.github.geniulo.kraft.core.prompt;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;

import java.sql.Timestamp;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class JdbcPromptTemplateRepository implements PromptTemplateRepository {
    private final JdbcTemplate jdbcTemplate;

    private static final RowMapper<PromptTemplate> ROW_MAPPER = (rs, rowNum) -> new PromptTemplate(
            rs.getString("id"), rs.getString("name"), rs.getString("content"),
            rs.getInt("version"), rs.getTimestamp("created_at").toInstant(), Map.of());

    public JdbcPromptTemplateRepository(JdbcTemplate jdbcTemplate) { this.jdbcTemplate = jdbcTemplate; }

    @Override
    public PromptTemplate save(PromptTemplate template) {
        String sql = "INSERT INTO prompt_template (id, name, content, version, created_at) VALUES (?, ?, ?, ?, ?) " +
                "ON CONFLICT (id) DO UPDATE SET content = EXCLUDED.content, version = EXCLUDED.version";
        jdbcTemplate.update(sql, template.id(), template.name(), template.content(),
                template.version(), Timestamp.from(template.createdAt()));
        return template;
    }

    @Override
    public Optional<PromptTemplate> findById(String id) {
        List<PromptTemplate> r = jdbcTemplate.query("SELECT id, name, content, version, created_at FROM prompt_template WHERE id = ?", ROW_MAPPER, id);
        return r.isEmpty() ? Optional.empty() : Optional.of(r.get(0));
    }

    @Override
    public Optional<PromptTemplate> findByNameAndVersion(String name, int version) {
        List<PromptTemplate> r = jdbcTemplate.query("SELECT id, name, content, version, created_at FROM prompt_template WHERE name = ? AND version = ?", ROW_MAPPER, name, version);
        return r.isEmpty() ? Optional.empty() : Optional.of(r.get(0));
    }

    @Override
    public List<PromptTemplate> findVersionsByName(String name) {
        return jdbcTemplate.query("SELECT id, name, content, version, created_at FROM prompt_template WHERE name = ? ORDER BY version", ROW_MAPPER, name);
    }

    @Override
    public List<PromptTemplate> findAll() {
        return jdbcTemplate.query("SELECT id, name, content, version, created_at FROM prompt_template ORDER BY name, version", ROW_MAPPER);
    }

    @Override
    public void delete(String id) { jdbcTemplate.update("DELETE FROM prompt_template WHERE id = ?", id); }
}
