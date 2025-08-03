package com.pedago.tools.domain;

import com.pedago.tools.domain.enumutils.ToolCategory;
import com.pedago.tools.domain.enumutils.ToolOutput;
import com.pedago.tools.domain.enumutils.ToolStatus;
import org.hibernate.annotations.Type;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.io.Serializable;
import java.time.Instant;

/**
 * A Tool.
 * Represents an AI tool that can be used within the application.
 */
@Entity
@Table(name = "t_tool")
public class Tool implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id_tool", nullable = false)
    private Long id;

    @NotNull
    @Size(max = 255)
    @Column(name = "name", length = 255, nullable = false)
    private String name;

    @Size(max = 2000)
    @Column(name = "description", length = 2000)
    private String description;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "category", nullable = false)
    private ToolCategory category;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "output_type", nullable = false)
    private ToolOutput outputType;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private ToolStatus status;

    @NotNull
    @Lob
    @Column(name = "prompt", nullable = false)
    private String prompt;

    @Size(max = 50)
    @Column(name = "prompt_version", length = 50)
    private String promptVersion;

    @Lob
    @Type(type = "org.hibernate.type.TextType")
    @Column(name = "html_form")
    private String htmlForm;

    @Size(max = 255)
    @Column(name = "icon_path", length = 255)
    private String iconPath;

    @ManyToOne(optional = false)
    @NotNull
    @JoinColumn(name = "t_rc_ai_model_id")
    private TRcAiModel aiModel;

    @Column(name = "created_date", updatable = false)
    private Instant createdDate = Instant.now();

    @Column(name = "last_modified_date")
    private Instant lastModifiedDate = Instant.now();

    // Private constructor for the builder
    private Tool(Builder builder) {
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
        this.aiModel = builder.aiModel;
        this.createdDate = builder.createdDate;
        this.lastModifiedDate = builder.lastModifiedDate;
    }

    // Default constructor for JPA
    public Tool() {}

    // Static method to get the builder
    public static Builder builder() {
        return new Builder();
    }

    // Getters and Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public ToolCategory getCategory() {
        return category;
    }

    public void setCategory(ToolCategory category) {
        this.category = category;
    }

    public ToolOutput getOutputType() {
        return outputType;
    }

    public void setOutputType(ToolOutput outputType) {
        this.outputType = outputType;
    }

    public ToolStatus getStatus() {
        return status;
    }

    public void setStatus(ToolStatus status) {
        this.status = status;
    }

    public String getPrompt() {
        return prompt;
    }

    public void setPrompt(String prompt) {
        this.prompt = prompt;
    }

    public String getPromptVersion() {
        return promptVersion;
    }

    public void setPromptVersion(String promptVersion) {
        this.promptVersion = promptVersion;
    }

    public String getHtmlForm() {
        return htmlForm;
    }

    public void setHtmlForm(String htmlForm) {
        this.htmlForm = htmlForm;
    }

    public String getIconPath() {
        return iconPath;
    }

    public void setIconPath(String iconPath) {
        this.iconPath = iconPath;
    }

    public TRcAiModel getAiModel() {
        return aiModel;
    }

    public void setAiModel(TRcAiModel aiModel) {
        this.aiModel = aiModel;
    }

    public Instant getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public Instant getLastModifiedDate() {
        return lastModifiedDate;
    }

    public void setLastModifiedDate(Instant lastModifiedDate) {
        this.lastModifiedDate = lastModifiedDate;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Tool)) {
            return false;
        }
        return id != null && id.equals(((Tool) o).id);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }

    @Override
    public String toString() {
        return "Tool{" +
                "id=" + getId() +
                ", name='" + getName() + "'" +
                ", description='" + getDescription() + "'" +
                ", category='" + getCategory() + "'" +
                ", outputType='" + getOutputType() + "'" +
                ", status='" + getStatus() + "'" +
                ", prompt='" + "[PROTECTED]" + "'" +
                ", promptVersion='" + getPromptVersion() + "'" +
                ", htmlForm='" + "[PROTECTED]" + "'" +
                ", iconPath='" + getIconPath() + "'" +
                ", createdDate='" + getCreatedDate() + "'" +
                ", lastModifiedDate='" + getLastModifiedDate() + "'" +
                "}";
    }

    /**
     * The Builder class for Tool.
     */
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
        private TRcAiModel aiModel;
        private Instant createdDate = Instant.now();
        private Instant lastModifiedDate = Instant.now();

        private Builder() {}

        public Builder id(Long id) {
            this.id = id;
            return this;
        }

        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public Builder description(String description) {
            this.description = description;
            return this;
        }

        public Builder category(ToolCategory category) {
            this.category = category;
            return this;
        }

        public Builder outputType(ToolOutput outputType) {
            this.outputType = outputType;
            return this;
        }

        public Builder status(ToolStatus status) {
            this.status = status;
            return this;
        }

        public Builder prompt(String prompt) {
            this.prompt = prompt;
            return this;
        }

        public Builder promptVersion(String promptVersion) {
            this.promptVersion = promptVersion;
            return this;
        }

        public Builder htmlForm(String htmlForm) {
            this.htmlForm = htmlForm;
            return this;
        }

        public Builder iconPath(String iconPath) {
            this.iconPath = iconPath;
            return this;
        }

        public Builder aiModel(TRcAiModel aiModel) {
            this.aiModel = aiModel;
            return this;
        }

        public Builder createdDate(Instant createdDate) {
            this.createdDate = createdDate;
            return this;
        }

        public Builder lastModifiedDate(Instant lastModifiedDate) {
            this.lastModifiedDate = lastModifiedDate;
            return this;
        }

        public Tool build() {
            return new Tool(this);
        }
    }
}
