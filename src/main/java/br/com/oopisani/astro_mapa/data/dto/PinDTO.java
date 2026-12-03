package br.com.oopisani.astro_mapa.data.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.*;
import org.springframework.hateoas.RepresentationModel;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Objects;

public class PinDTO extends RepresentationModel<PinDTO> implements Serializable {
    private Long id;
    @NotNull(message = "A latitude é obrigatória.")
    @DecimalMin(value = "-33.75", message = "Latitude fora dos limites do Brasil.")
    @DecimalMax(value = "5.27", message = "Latitude fora dos limites do Brasil.")
    private Double latitude;
    @NotNull(message = "A longitude é obrigatória.")
    @DecimalMin(value = "-73.99", message = "Longitude fora dos limites do Brasil.")
    @DecimalMax(value = "-28.84", message = "Longitude fora dos limites do Brasil.")
    private Double longitude;
    @Size(max = 80, message = "O nome deve ter no máximo 80 caracteres.")
    private String name;
    @Pattern(
            regexp = "Morro|Planície|Planalto|Montanha/Serra|Vale|Praia/Litoral|Mirante|Campo Aberto|Área Urbana|Outro",
            message = "Tipo de localização inválido."
    )
    private String locationType;
    private Boolean isSafe;
    private Boolean easyAccess;
    @NotBlank(message = "A visibilidade das estrelas é obrigatória.")
    @Pattern(
            regexp = "Excelente|Boa|Moderada|Baixa|Muito Baixa|Não sei informar",
            message = "Visibilidade das estrelas inválida."
    )
    private String starVisibility;
    private Boolean uapSighting;
    private LocalDateTime uapSightingDateTime;
    @Size(max = 300, message = "O momento significante deve ter no máximo 300 caracteres.")
    private String significantMoment;
    private LocalDateTime createdAt;
    private LocalDateTime observedAt;


    // Impede informar uma data de avistamento quando não houve confirmação de UAP.
    // Se o método retornar true, a validação passa e a mensagem não aparece.
    // Se o método retornar false, a validação falha e a mensagem aparece.
    @JsonIgnore
    @AssertTrue(message = "A data do avistamento deve ser informada somente quando houver avistamento de UAP.")
    public boolean isUapDateConsistent() {
        return Boolean.TRUE.equals(uapSighting)
                ? uapSightingDateTime != null
                : uapSightingDateTime == null;
    }

    public LocalDateTime getObservedAt() {
        return observedAt;
    }
    public void setObservedAt(LocalDateTime observedAt) {
        this.observedAt = observedAt;
    }
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public Boolean getEasyAccess() {
        return easyAccess;
    }

    public void setEasyAccess(Boolean easyAccess) {
        this.easyAccess = easyAccess;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    @JsonProperty("isSafe")
    public Boolean getSafe() {
        return isSafe;
    }

    @JsonProperty("isSafe")
    public void setSafe(Boolean safe) {
        isSafe = safe;
    }

    public Double getLatitude() {
        return latitude;
    }

    public void setLatitude(Double latitude) {
        this.latitude = latitude;
    }

    public String getLocationType() {
        return locationType;
    }

    public void setLocationType(String locationType) {
        this.locationType = locationType;
    }

    public Double getLongitude() {
        return longitude;
    }

    public void setLongitude(Double longitude) {
        this.longitude = longitude;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSignificantMoment() {
        return significantMoment;
    }

    public void setSignificantMoment(String significantMoment) {
        this.significantMoment = significantMoment;
    }

    public String getStarVisibility() {
        return starVisibility;
    }

    public void setStarVisibility(String starVisibility) {
        this.starVisibility = starVisibility;
    }

    public Boolean getUapSighting() {
        return uapSighting;
    }

    public void setUapSighting(Boolean uapSighting) {
        this.uapSighting = uapSighting;
    }

    public LocalDateTime getUapSightingDateTime() {
        return uapSightingDateTime;
    }

    public void setUapSightingDateTime(LocalDateTime uapSightingDateTime) {
        this.uapSightingDateTime = uapSightingDateTime;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof PinDTO pinDTO)) return false;
        if (!super.equals(o)) return false;
        return Objects.equals(getId(), pinDTO.getId()) && Objects.equals(getLatitude(), pinDTO.getLatitude()) && Objects.equals(getLongitude(), pinDTO.getLongitude()) && Objects.equals(getName(), pinDTO.getName()) && Objects.equals(getLocationType(), pinDTO.getLocationType()) && Objects.equals(isSafe, pinDTO.isSafe) && Objects.equals(getEasyAccess(), pinDTO.getEasyAccess()) && Objects.equals(getStarVisibility(), pinDTO.getStarVisibility()) && Objects.equals(getUapSighting(), pinDTO.getUapSighting()) && Objects.equals(getUapSightingDateTime(), pinDTO.getUapSightingDateTime()) && Objects.equals(getSignificantMoment(), pinDTO.getSignificantMoment()) && Objects.equals(getCreatedAt(), pinDTO.getCreatedAt());
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), getId(), getLatitude(), getLongitude(), getName(), getLocationType(), isSafe, getEasyAccess(), getStarVisibility(), getUapSighting(), getUapSightingDateTime(), getSignificantMoment(), getCreatedAt());
    }
}
