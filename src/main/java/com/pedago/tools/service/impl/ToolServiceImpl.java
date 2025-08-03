package com.pedago.tools.service.impl;

import  com.pedago.tools.domain.TRcAiModel;
import  com.pedago.tools.domain.Tool;
import  com.pedago.tools.repository.ToolRepository;
import  com.pedago.tools.service.ToolService;
import  com.pedago.tools.service.dto.ToolDTO;
import  com.pedago.tools.service.utils.ToolMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.Optional;


@Service
@Transactional
public class ToolServiceImpl implements ToolService {

    private final Logger log = LoggerFactory.getLogger(ToolServiceImpl.class);

    private final ToolRepository toolRepository;
    private final ToolMapper toolMapper;

    public ToolServiceImpl(ToolRepository toolRepository, ToolMapper toolMapper) {
        this.toolRepository = toolRepository;
        this.toolMapper = toolMapper;
    }

    @Override
    public ToolDTO save(ToolDTO toolDTO) {
        log.debug("Request to save Tool : {}", toolDTO);
        Tool tool = toolMapper.toEntity(toolDTO);
        // Set creation/modification dates
        if (tool.getId() == null) {
            tool.setCreatedDate(Instant.now());
        }
        tool.setLastModifiedDate(Instant.now());
        tool = toolRepository.save(tool);
        return toolMapper.toDto(tool);
    }

    @Override
    public Optional<ToolDTO> partialUpdate(ToolDTO toolDTO) {
        log.debug("Request to partially update Tool : {}", toolDTO);

        return toolRepository
                .findById(toolDTO.getId())
                .map(existingTool -> {
                    // Manually map non-null fields from DTO to the existing entity
                    if (toolDTO.getName() != null) {
                        existingTool.setName(toolDTO.getName());
                    }
                    if (toolDTO.getDescription() != null) {
                        existingTool.setDescription(toolDTO.getDescription());
                    }
                    if (toolDTO.getCategory() != null) {
                        existingTool.setCategory(toolDTO.getCategory());
                    }
                    if (toolDTO.getOutputType() != null) {
                        existingTool.setOutputType(toolDTO.getOutputType());
                    }
                    if (toolDTO.getStatus() != null) {
                        existingTool.setStatus(toolDTO.getStatus());
                    }
                    if (toolDTO.getPrompt() != null) {
                        existingTool.setPrompt(toolDTO.getPrompt());
                    }
                    if (toolDTO.getPromptVersion() != null) {
                        existingTool.setPromptVersion(toolDTO.getPromptVersion());
                    }
                    if (toolDTO.getHtmlForm() != null) {
                        existingTool.setHtmlForm(toolDTO.getHtmlForm());
                    }
                    if (toolDTO.getIconPath() != null) {
                        existingTool.setIconPath(toolDTO.getIconPath());
                    }
                    if (toolDTO.getAiModelId() != null) {
                        TRcAiModel aiModel = new TRcAiModel();
                        aiModel.setId(toolDTO.getAiModelId());
                        existingTool.setAiModel(aiModel);
                    }

                    // Update modification date
                    existingTool.setLastModifiedDate(Instant.now());

                    return existingTool;
                })
                .map(toolRepository::save)
                .map(toolMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ToolDTO> findAll(Pageable pageable) {
        log.debug("Request to get all Tools");
        return toolRepository.findAll(pageable).map(toolMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ToolDTO> findOne(Long id) {
        log.debug("Request to get Tool : {}", id);
        return toolRepository.findById(id).map(toolMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        log.debug("Request to delete Tool : {}", id);
        toolRepository.deleteById(id);
    }
}
