package com.pedago.tools.domain;

import java.io.Serializable;
import javax.persistence.*;
import javax.validation.constraints.*;

/**
 * A TRcAiModel.
 */
@Entity
@Table(name = "t_rc_ai_model")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class TRcAiModel implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "model_code", nullable = false)
    private String modelCode;

    @NotNull
    @DecimalMin(value = "0")
    @DecimalMax(value = "2")
    @Column(name = "temperature", nullable = false)
    private Double temperature;

    @NotNull
    @Column(name = "max_length", nullable = false)
    private Double maxLength;

    @NotNull
    @DecimalMin(value = "0")
    @DecimalMax(value = "1")
    @Column(name = "top_p", nullable = false)
    private Double topP;

    @NotNull
    @DecimalMin(value = "0")
    @DecimalMax(value = "2")
    @Column(name = "fre_penalty", nullable = false)
    private Double frePenalty;

    @NotNull
    @DecimalMin(value = "0")
    @DecimalMax(value = "2")
    @Column(name = "pres_penalty", nullable = false)
    private Double presPenalty;

    @NotNull
    @Column(name = "accepted_length", nullable = false)
    private Double acceptedLength;

    @Column(name = "stop_seq")
    private String stopSeq;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public TRcAiModel id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getModelCode() {
        return this.modelCode;
    }

    public TRcAiModel modelCode(String modelCode) {
        this.setModelCode(modelCode);
        return this;
    }

    public void setModelCode(String modelCode) {
        this.modelCode = modelCode;
    }

    public Double getTemperature() {
        return this.temperature;
    }

    public TRcAiModel temperature(Double temperature) {
        this.setTemperature(temperature);
        return this;
    }

    public void setTemperature(Double temperature) {
        this.temperature = temperature;
    }

    public Double getMaxLength() {
        return this.maxLength;
    }

    public TRcAiModel maxLength(Double maxLength) {
        this.setMaxLength(maxLength);
        return this;
    }

    public void setMaxLength(Double maxLength) {
        this.maxLength = maxLength;
    }

    public Double getTopP() {
        return this.topP;
    }

    public TRcAiModel topP(Double topP) {
        this.setTopP(topP);
        return this;
    }

    public void setTopP(Double topP) {
        this.topP = topP;
    }

    public Double getFrePenalty() {
        return this.frePenalty;
    }

    public TRcAiModel frePenalty(Double frePenalty) {
        this.setFrePenalty(frePenalty);
        return this;
    }

    public void setFrePenalty(Double frePenalty) {
        this.frePenalty = frePenalty;
    }

    public Double getPresPenalty() {
        return this.presPenalty;
    }

    public TRcAiModel presPenalty(Double presPenalty) {
        this.setPresPenalty(presPenalty);
        return this;
    }

    public void setPresPenalty(Double presPenalty) {
        this.presPenalty = presPenalty;
    }

    public String getStopSeq() {
        return this.stopSeq;
    }

    public TRcAiModel stopSeq(String stopSeq) {
        this.setStopSeq(stopSeq);
        return this;
    }

    public void setStopSeq(String stopSeq) {
        this.stopSeq = stopSeq;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    public Double getAcceptedLength() {
        return acceptedLength;
    }

    public void setAcceptedLength(Double acceptedLength) {
        this.acceptedLength = acceptedLength;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof TRcAiModel)) {
            return false;
        }
        return id != null && id.equals(((TRcAiModel) o).id);
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore

    @Override
    public String toString() {
        return "TRcAiModel{" +
                "id=" + id +
                ", modelCode='" + modelCode + '\'' +
                ", temperature=" + temperature +
                ", maxLength=" + maxLength +
                ", topP=" + topP +
                ", frePenalty=" + frePenalty +
                ", presPenalty=" + presPenalty +
                ", acceptedLength=" + acceptedLength +
                ", stopSeq='" + stopSeq + '\'' +
                '}';
    }
}
