package com.blukflow.platform.u202314898.shared.interfaces.rest.resourcese;

/**
 * Standardized localized error response payload matching the API contract.
 *
 * @param status  the HTTP status code
 * @param message the localized error message
 * @author Mathias Joaquin Acuache Lucas
 */
public record MessageResource(int status, String message) {
}

