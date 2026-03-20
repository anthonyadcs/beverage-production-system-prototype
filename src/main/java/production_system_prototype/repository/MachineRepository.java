package production_system_prototype.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import production_system_prototype.model.Machine;

@Repository
public interface MachineRepository extends JpaRepository<Machine, Long> {
}
