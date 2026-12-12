package com.blukflow.platform.u202314898.shared.infrastructure.persistence.jpa.strategy;

import org.hibernate.boot.model.naming.Identifier;
import org.hibernate.boot.model.naming.PhysicalNamingStrategy;
import org.hibernate.engine.jdbc.env.spi.JdbcEnvironment;

import java.util.Locale;

/**
 * Hibernate physical naming strategy enforcing {@code snake_case} identifiers
 * and pluralized database table names without external dependencies.
 *
 * @author Mathias Joaquin Acuache Lucas
 */
public class SnakeCasePluralPhysicalNamingStrategy implements PhysicalNamingStrategy {

    @Override
    public Identifier toPhysicalCatalogName(Identifier logicalName, JdbcEnvironment jdbcEnvironment) {
        return toSnakeCase(logicalName);
    }

    @Override
    public Identifier toPhysicalSchemaName(Identifier logicalName, JdbcEnvironment jdbcEnvironment) {
        return toSnakeCase(logicalName);
    }

    @Override
    public Identifier toPhysicalTableName(Identifier logicalName, JdbcEnvironment jdbcEnvironment) {
        Identifier snake = toSnakeCase(logicalName);
        if (snake == null) {
            return null;
        }
        return Identifier.toIdentifier(pluralize(snake.getText()), snake.isQuoted());
    }

    @Override
    public Identifier toPhysicalSequenceName(Identifier logicalName, JdbcEnvironment jdbcEnvironment) {
        return toSnakeCase(logicalName);
    }

    @Override
    public Identifier toPhysicalColumnName(Identifier logicalName, JdbcEnvironment jdbcEnvironment) {
        return toSnakeCase(logicalName);
    }

    private Identifier toSnakeCase(Identifier identifier) {
        if (identifier == null || identifier.getText() == null) {
            return identifier;
        }
        String text = identifier.getText()
                .replaceAll("([a-z])([A-Z])", "$1_$2")
                .replaceAll("([A-Z])([A-Z][a-z])", "$1_$2")
                .toLowerCase(Locale.ROOT);
        return Identifier.toIdentifier(text, identifier.isQuoted());
    }

    private String pluralize(String word) {
        if (word.endsWith("s")) {
            return word;
        }
        if (word.endsWith("y") && word.length() > 1 && !"aeiou".contains(String.valueOf(word.charAt(word.length() - 2)))) {
            return word.substring(0, word.length() - 1) + "ies";
        }
        if (word.endsWith("x") || word.endsWith("z") || word.endsWith("ch") || word.endsWith("sh")) {
            return word + "es";
        }
        return word + "s";
    }
}
