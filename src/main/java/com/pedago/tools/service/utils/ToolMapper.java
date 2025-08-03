package com.pedago.tools.service.utils;

import com.pedago.tools.domain.TRcAiModel;
import com.pedago.tools.domain.Tool;
import com.pedago.tools.service.dto.ToolDTO;
import org.springframework.stereotype.Component;

@Component
public class ToolMapper {

    /**
     * Converts a Tool entity to a ToolDTO.
     *
     * @param tool the entity to convert.
     * @return the converted DTO.
     */
    public ToolDTO toDto(Tool tool) {
        if (tool == null) {
            return null;
        }

        return ToolDTO.builder()
                .id(tool.getId())
                .name(tool.getName())
                .description(tool.getDescription())
                .category(tool.getCategory())
                .outputType(tool.getOutputType())
                .status(tool.getStatus())
                .prompt(tool.getPrompt())
                .promptVersion(tool.getPromptVersion())
                .htmlForm(tool.getHtmlForm())
                .iconPath(tool.getIconPath())
                .aiModelId(tool.getAiModel() != null ? tool.getAiModel().getId() : null)
                .aiModelName(tool.getAiModel() != null ? tool.getAiModel().getModelCode() : null)
                .createdDate(tool.getCreatedDate())
                .lastModifiedDate(tool.getLastModifiedDate())
                .build();
    }

    /**
     * Converts a ToolDTO to a Tool entity.
     *
     * @param toolDTO the DTO to convert.
     * @return the converted entity.
     */
    public Tool toEntity(ToolDTO toolDTO) {
        if (toolDTO == null) {
            return null;
        }

        Tool.Builder toolBuilder = Tool.builder()
                .id(toolDTO.getId())
                .name(toolDTO.getName())
                .description(toolDTO.getDescription())
                .category(toolDTO.getCategory())
                .outputType(toolDTO.getOutputType())
                .status(toolDTO.getStatus())
                .prompt(toolDTO.getPrompt())
                .promptVersion(toolDTO.getPromptVersion())
                .htmlForm(toolDTO.getHtmlForm())
                .iconPath(toolDTO.getIconPath())
                .createdDate(toolDTO.getCreatedDate())
                .lastModifiedDate(toolDTO.getLastModifiedDate());

        if (toolDTO.getAiModelId() != null) {
            TRcAiModel aiModel = new TRcAiModel();
            aiModel.setId(toolDTO.getAiModelId());
            toolBuilder.aiModel(aiModel);
        }

        return toolBuilder.build();
    }
}

