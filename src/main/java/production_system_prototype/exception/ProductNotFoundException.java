package production_system_prototype.exception;

public class ProductNotFoundException extends ResourceNotFoundException {
    public ProductNotFoundException(String resource, String field, Object value) {
        super(resource + " não encontrado com " + field + " " + value);
    }
}