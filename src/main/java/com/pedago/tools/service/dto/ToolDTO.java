package com.pedago.tools.service.dto;



import com.pedago.tools.domain.enumutils.ToolCategory;
import com.pedago.tools.domain.enumutils.ToolOutput;
import com.pedago.tools.domain.enumutils.ToolStatus;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;

/**
 * A DTO for the Tool entity.
 */
public class ToolDTO implements Serializable {

    private Long id;

    @NotNull
    @Size(max = 255)
    private String name;

    @Size(max = 2000)
    private String description;

    @NotNull
    private ToolCategory category;

    @NotNull
    private ToolOutput outputType;

    @NotNull
    private ToolStatus status;

    @NotNull
    private String prompt;

    @Size(max = 50)
    private String promptVersion;

    private String htmlForm;

    @Size(max = 255)
    private String iconPath;

    @NotNull
    private Long aiModelId;

    private String aiModelName;

    private Instant createdDate;

    private Instant lastModifiedDate;

    // Default constructor for frameworks
    public ToolDTO() {}

    // Private constructor to be used by the builder
    private ToolDTO(Builder builder) {
        this.id = builder.id;
        this.name = builder.name;
        this.description = builder.description;
        this.category = builder.category;
        this.outputType = builder.outputType;
        this.status = builder.status;
        this.prompt = builder.prompt;
        this.promptVersion = builder.promptVersion;
        this.htmlForm = builder.htmlForm;
        this.iconPath = builder.iconPath;
        this.aiModelId = builder.aiModelId;
        this.aiModelName = builder.aiModelName;
        this.createdDate = builder.createdDate;
        this.lastModifiedDate = builder.lastModifiedDate;
    }

    // Static method to get the builder
    public static Builder builder() {
        return new Builder();
    }

    // Getters
    public Long getId() { return id; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public ToolCategory getCategory() { return category; }
    public ToolOutput getOutputType() { return outputType; }
    public ToolStatus getStatus() { return status; }
    public String getPrompt() { return prompt; }
    public String getPromptVersion() { return promptVersion; }
    public String getHtmlForm() { return htmlForm; }
    public String getIconPath() { return iconPath; }
    public Long getAiModelId() { return aiModelId; }
    public String getAiModelName() { return aiModelName; }
    public Instant getCreatedDate() { return createdDate; }
    public Instant getLastModifiedDate() { return lastModifiedDate; }

    // Setters
    public void setId(Long id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setDescription(String description) { this.description = description; }
    public void setCategory(ToolCategory category) { this.category = category; }
    public void setOutputType(ToolOutput outputType) { this.outputType = outputType; }
    public void setStatus(ToolStatus status) { this.status = status; }
    public void setPrompt(String prompt) { this.prompt = prompt; }
    public void setPromptVersion(String promptVersion) { this.promptVersion = promptVersion; }
    public void setHtmlForm(String htmlForm) { this.htmlForm = htmlForm; }
    public void setIconPath(String iconPath) { this.iconPath = iconPath; }
    public void setAiModelId(Long aiModelId) { this.aiModelId = aiModelId; }
    public void setAiModelName(String aiModelName) { this.aiModelName = aiModelName; }
    public void setCreatedDate(Instant createdDate) { this.createdDate = createdDate; }
    public void setLastModifiedDate(Instant lastModifiedDate) { this.lastModifiedDate = lastModifiedDate; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        ToolDTO toolDTO = (ToolDTO) o;
        return Objects.equals(id, toolDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "ToolDTO{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", category=" + category +
                ", outputType=" + outputType +
                ", status=" + status +
                ", prompt='" + prompt + '\'' +
                ", promptVersion='" + promptVersion + '\'' +
                ", htmlForm='" + htmlForm + '\'' +
                ", iconPath='" + iconPath + '\'' +
                ", aiModelId=" + aiModelId +
                ", aiModelName='" + aiModelName + '\'' +
                ", createdDate=" + createdDate +
                ", lastModifiedDate=" + lastModifiedDate +
                '}';
    }

    // Builder class
    public static final class Builder {
        private Long id;
        private String name;
        private String description;
        private ToolCategory category;
        private ToolOutput outputType;
        private ToolStatus status;
        private String prompt;
        private String promptVersion;
        private String htmlForm;
        private String iconPath;
        private Long aiModelId;
        private String aiModelName;
        private Instant createdDate;
        private Instant lastModifiedDate;

        private Builder() {}

        public Builder id(Long id) { this.id = id; return this; }
        public Builder name(String name) { this.name = name; return this; }
        public Builder description(String description) { this.description = description; return this; }
        public Builder category(ToolCategory category) { this.category = category; return this; }
        public Builder outputType(ToolOutput outputType) { this.outputType = outputType; return this; }
        public Builder status(ToolStatus status) { this.status = status; return this; }
        public Builder prompt(String prompt) { this.prompt = prompt; return this; }
        public Builder promptVersion(String promptVersion) { this.promptVersion = promptVersion; return this; }
        public Builder htmlForm(String htmlForm) { this.htmlForm = htmlForm; return this; }
        public Builder iconPath(String iconPath) { this.iconPath = iconPath; return this; }
        public Builder aiModelId(Long aiModelId) { this.aiModelId = aiModelId; return this; }
        public Builder aiModelName(String aiModelName) { this.aiModelName = aiModelName; return this; }
        public Builder createdDate(Instant createdDate) { this.createdDate = createdDate; return this; }
        public Builder lastModifiedDate(Instant lastModifiedDate) { this.lastModifiedDate = lastModifiedDate; return this; }

        public ToolDTO build() {
            return new ToolDTO(this);
        }
    }
}

