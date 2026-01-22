package org.example.msinspectormetallica.infrastructure.client.cleintEntity;

import java.util.Objects;

public class FeignCheckRequest {
    private String lastName;
    private String firstName;
    private String patronymic;
    private String series;
    private String number;

    public FeignCheckRequest(String lastName, String firstName, String patronymic, String series, String number) {
        this.lastName = lastName;
        this.firstName = firstName;
        this.patronymic = patronymic;
        this.series = series;
        this.number = number;
    }

    public FeignCheckRequest() {
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getPatronymic() {
        return patronymic;
    }

    public void setPatronymic(String patronymic) {
        this.patronymic = patronymic;
    }

    public String getSeries() {
        return series;
    }

    public void setSeries(String series) {
        this.series = series;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        FeignCheckRequest that = (FeignCheckRequest) o;

        if (!Objects.equals(lastName, that.lastName)) return false;
        if (!Objects.equals(firstName, that.firstName)) return false;
        if (!Objects.equals(patronymic, that.patronymic)) return false;
        if (!Objects.equals(series, that.series)) return false;
        return Objects.equals(number, that.number);
    }

    @Override
    public int hashCode() {
        int result = lastName != null ? lastName.hashCode() : 0;
        result = 31 * result + (firstName != null ? firstName.hashCode() : 0);
        result = 31 * result + (patronymic != null ? patronymic.hashCode() : 0);
        result = 31 * result + (series != null ? series.hashCode() : 0);
        result = 31 * result + (number != null ? number.hashCode() : 0);
        return result;
    }

    @Override
    public String toString() {
        return "FeignCheckRequest{" +
                "lastName='" + lastName + '\'' +
                ", firstName='" + firstName + '\'' +
                ", patronymic='" + patronymic + '\'' +
                ", series='" + series + '\'' +
                ", number='" + number + '\'' +
                '}';
    }
}

