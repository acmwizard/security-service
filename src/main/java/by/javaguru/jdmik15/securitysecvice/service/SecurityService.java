package by.javaguru.jdmik15.securitysecvice.service;

import by.javaguru.jdmik15.security.dto.SecurityCheckRequestDto;
import by.javaguru.jdmik15.security.dto.SecurityCheckResponseDto;
import org.springframework.stereotype.Service;

@Service
public class SecurityService {

    public SecurityCheckResponseDto check(SecurityCheckRequestDto req) {
        boolean passed = req.getCvUuid() != null; // мок логика

        SecurityCheckResponseDto resp = new SecurityCheckResponseDto();
        resp.setId(10L);
        resp.setRequestId(req.getRequestId());
        resp.setPassed(passed);
        return resp;
    }
}
