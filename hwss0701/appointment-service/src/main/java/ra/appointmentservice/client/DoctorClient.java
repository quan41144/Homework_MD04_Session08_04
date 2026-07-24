package ra.appointmentservice.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "doctorService", url = "http://localhost:8082")
public interface DoctorClient {
    @GetMapping("/api/v1/doctors/{id}")
    String getDoctorById(@PathVariable Long id);
}
