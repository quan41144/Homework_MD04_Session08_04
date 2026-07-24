package ra.appointmentservice.service.Impl;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ra.appointmentservice.client.DoctorClient;
import ra.appointmentservice.client.PatientClient;
import ra.appointmentservice.exception.ServerUnavailableException;

@Service
@RequiredArgsConstructor
public class AppointmentManagementServiceImpl {
    private final DoctorClient doctorClient;
    private final PatientClient patientClient;
    @CircuitBreaker(name = "doctorService", fallbackMethod = "getDoctorByIdFallBack")
    public Object callDoctorService(Long id) {
        return doctorClient.getDoctorById(id);
    }
    public Object getDoctorByIdFallBack(Long id, Exception e) {
        throw new ServerUnavailableException("Hiện tại không thể kiểm tra thông tin bác sĩ, vui lòng thử lại sau vài giây");
    }

    @Retry(name = "patientRetry", fallbackMethod = "getPatientByIdFallBack")
    public Object callPatientService(Long id) {
        return patientClient.getPatientById(id);
    }
    public Object getPatientByIdFallBack(Long id, Exception e) {
        throw new ServerUnavailableException("Hiện tại không thể kiểm tra thông tin bệnh nhân, vui lòng thử lại sau vài giây");
    }
}
