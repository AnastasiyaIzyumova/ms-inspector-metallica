package org.example.msinspectormetallica.cotroller;

import jakarta.validation.Valid;
import org.example.msinspectormetallica.model.dto.SingleCheckRequestDto;
import org.example.msinspectormetallica.service.DocumentVerificationService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/validation/clients/document")
public class DocumentVerificationController {

    private final DocumentVerificationService documentVerificationService;

    public DocumentVerificationController(DocumentVerificationService documentVerificationService) {
        this.documentVerificationService = documentVerificationService;
    }

    //    // ИНИЦИАЛИЗАЦИЯ ПАКЕТНОЙ ПРОВЕРКИ
//    @PostMapping("/check/batch") // POST -> localhost:8080/v1/validation/clients/document/check/batch
//    public void checkBatch(@RequestParam("file") MultipartFile file) {
//    }
//
//    // УТОЧНЕНИЕ СТАТУСА ЗАВРЕШЕННОСТИ ПАКЕТНОЙ ПРОВЕРКИ ДОКУМЕНТОВ
//    @GetMapping("/check/batch/{jobId}")
//    // GET -> localhost:8080/v1/validation/clients/document/check/batch/bd4bd11f-e8a5-41e4-8933-d192af36a0e7
//    public void checkBatchResult(@PathVariable UUID jobId) {
//    }

    @PostMapping("/check") // POST -> localhost:8080/v1/validation/clients/document/check
    public void check(@RequestBody @Valid SingleCheckRequestDto singleCheckRequestDto) {

        System.out.println("Я КОНТРОЛЛЕР DocumentVerificationController И ЕГО МЕТОД check");

        documentVerificationService.check(singleCheckRequestDto);

    }

//    @GetMapping("/check/{jobId}")
//    // GET -> localhost:8080/v1/validation/clients/document/check/55858905-345c-43bc-b11b-42b435ca6225
//    public void checkResult(@PathVariable UUID jobId) {
//    }

}
