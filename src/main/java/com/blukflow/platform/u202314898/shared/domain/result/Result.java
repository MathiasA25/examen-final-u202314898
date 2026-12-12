package com.blukflow.platform.u202314898.shared.domain.result;

/**
 * Functional Result abstraction representing either a successful domain operation
 * or a typed failure carrying an i18n message key and semantic error category.
 *
 * @param <T> the payload type when the operation succeeds
 * @author Mathias Joaquin Acuache Lucas
 */
public sealed interface Result<T> permits Result.Success, Result.Failure {

    enum ErrorType {
        BAD_REQUEST(400),
        NOT_FOUND(404),
        CONFLICT(409),
        UNPROCESSABLE_ENTITY(422);

        private final int statusCode;

        ErrorType(int statusCode) {
            this.statusCode = statusCode;
        }

        public int statusCode() {
            return statusCode;
        }
    }

    record Success<T>(T value) implements Result<T> {
    }

    record Failure<T>(String messageKey, ErrorType errorType) implements Result<T> {
    }

    static <T> Result<T> success(T value) {
        return new Success<>(value);
    }

    static <T> Result<T> failure(String messageKey, ErrorType errorType) {
        return new Failure<>(messageKey, errorType);
    }

    default boolean isSuccess() {
        return this instanceof Success<T>;
    }

    default boolean isFailure() {
        return this instanceof Failure<T>;
    }
}
