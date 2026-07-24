package ra.doctorservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import ra.doctorservice.entity.Doctor;

import java.util.List;

@Repository
public interface DoctorRepository extends JpaRepository<Doctor, Long> {
    boolean existsByEmail(String email);
    @Query("""
        select d from Doctor d
        where d.name ilike '%' || :keyword || '%'
        order by d.id
""")
    List<Doctor> searchDoctorByKeyword(String keyword);
}
