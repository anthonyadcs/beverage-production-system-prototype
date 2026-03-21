package production_system_prototype.exception;

public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String resource, String field, Object value) {
        super(resource + " não encontrado com " + field + " " + value);
        //Produto não encontrado com código 133
    }
}