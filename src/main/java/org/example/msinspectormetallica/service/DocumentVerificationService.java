package org.example.msinspectormetallica.service;

import org.example.msinspectormetallica.infrastructure.client.CheckDocumentClient;
import org.example.msinspectormetallica.infrastructure.client.cleintEntity.FeignCheckRequest;
import org.example.msinspectormetallica.infrastructure.client.cleintEntity.FeignCheckResponse;
import org.example.msinspectormetallica.model.dto.SingleCheckRequestDto;
import org.springframework.stereotype.Service;

@Service
public class DocumentVerificationService {

    private final CheckDocumentClient checkDocumentClient;

    public DocumentVerificationService(CheckDocumentClient checkDocumentClient) {
        this.checkDocumentClient = checkDocumentClient;
    }

    public void check(SingleCheckRequestDto dto) {

        System.out.println("Я СЕРВИС DocumentVerificationService И ЕГО МЕТОД check");

        // ЗДЕСЬ МЫ ДОЛЖНЫ ОБРАТИТЬСЯ К НАШЕМУ МОК-у ДЛЯ РЕАЛЬНОЙ ПРОВЕРКИ
        // НАМ НУЖНО ОТПРАВИТЬ ЗАПРОС НА ЭТОТ МОК - ГДЕ ЗАПРОС ВЗЯТЬ И КТО ЕГО ОТПРАВИТ?

        String xToken = "Sample-x-token";

        FeignCheckRequest feignCheckRequest = new FeignCheckRequest();
        feignCheckRequest.setLastName(dto.getPersonLastName());
        feignCheckRequest.setFirstName(dto.getPersonFirstName());
        feignCheckRequest.setPatronymic(dto.getPersonMiddleName());
        feignCheckRequest.setSeries(dto.getDocSeriesNo());
        feignCheckRequest.setNumber(dto.getDocNo());

        FeignCheckResponse feignCheckResponse = checkDocumentClient.checkDocument(xToken, feignCheckRequest);
        System.out.println(feignCheckResponse);

    }
}
