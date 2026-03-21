package production_system_prototype.dto.response;

public record FieldErrorResponse(
   String field,
   String message
) {}
