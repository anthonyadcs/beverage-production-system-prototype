package production_system_prototype.model.enums;

public enum LifecycleStatus {
    ACTIVE,
    INACTIVE,
    DELETED;

    public boolean isActive(){
        return this == ACTIVE;
    }
}
