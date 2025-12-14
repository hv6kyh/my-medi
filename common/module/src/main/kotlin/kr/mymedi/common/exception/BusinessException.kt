package kr.mymedi.common.exception

open class BusinessException(
    val errorCode: ErrorCode,
    override val message: String = errorCode.message,
) : RuntimeException(message)

enum class ErrorCode(
    val code: String,
    val message: String,
) {
    // Common
    INVALID_INPUT("C001", "Invalid input"),
    RESOURCE_NOT_FOUND("C002", "Resource not found"),
    INTERNAL_SERVER_ERROR("C003", "Internal server error"),

    // Consultation
    CONSULTATION_NOT_FOUND("CONS001", "Consultation not found"),
    CONSULTATION_ALREADY_COMPLETED("CONS002", "Consultation already completed"),

    // Payment
    PAYMENT_NOT_FOUND("PAY001", "Payment not found"),
    PAYMENT_ALREADY_PROCESSED("PAY002", "Payment already processed"),

    // Dispensing
    DISPENSING_NOT_FOUND("DISP001", "Dispensing not found"),

    // Delivery
    DELIVERY_NOT_FOUND("DEL001", "Delivery not found"),

    // User
    USER_NOT_FOUND("USER001", "User not found"),
    USER_ALREADY_EXISTS("USER002", "User already exists"),
}
