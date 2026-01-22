package org.example.msinspectormetallica.infrastructure.client.cleintEntity;

import java.util.Objects;

public class FeignCheckResponse {

    Boolean isValid;
    Integer status;
    String decodeDocStatus;

    public FeignCheckResponse(Boolean isValid, Integer status, String decodeDocStatus) {
        this.isValid = isValid;
        this.status = status;
        this.decodeDocStatus = decodeDocStatus;
    }

    public FeignCheckResponse() {
    }

    public Boolean getValid() {
        return isValid;
    }

    public void setValid(Boolean valid) {
        isValid = valid;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public String getDecodeDocStatus() {
        return decodeDocStatus;
    }

    public void setDecodeDocStatus(String decodeDocStatus) {
        this.decodeDocStatus = decodeDocStatus;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        FeignCheckResponse that = (FeignCheckResponse) o;

        if (!Objects.equals(isValid, that.isValid)) return false;
        if (!Objects.equals(status, that.status)) return false;
        return Objects.equals(decodeDocStatus, that.decodeDocStatus);
    }

    @Override
    public int hashCode() {
        int result = isValid != null ? isValid.hashCode() : 0;
        result = 31 * result + (status != null ? status.hashCode() : 0);
        result = 31 * result + (decodeDocStatus != null ? decodeDocStatus.hashCode() : 0);
        return result;
    }

    @Override
    public String toString() {
        return "FeignCheckResponse{" +
                "isValid=" + isValid +
                ", status=" + status +
                ", decodeDocStatus='" + decodeDocStatus + '\'' +
                '}';
    }
}
