package by.javaguru.jdmik15.securitysecvice.controller;

import by.javaguru.jdmik15.security.api.SecurityApi;
import by.javaguru.jdmik15.security.dto.SecurityCheckRequestDto;
import by.javaguru.jdmik15.security.dto.SecurityCheckResponseDto;
import by.javaguru.jdmik15.securitysecvice.service.SecurityService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class SecurityController implements SecurityApi {

    private final SecurityService securityService;

    @Override
    public ResponseEntity<SecurityCheckResponseDto> checkSecurity(SecurityCheckRequestDto dto) {
        SecurityCheckResponseDto resp = securityService.check(dto);
        return ResponseEntity.status(201).body(resp);
    }
}
