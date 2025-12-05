package io.github.yvasyliev.mapstruct.service;

import lombok.experimental.Delegate;
import org.mapstruct.Named;

@Named(LombokDelegatingTemplateProcessor.NAME)
public class LombokDelegatingTemplateProcessor {
    public static final String NAME = "lombokDelegatingTemplateProcessor";

    @Delegate
    private final TemplateProcessor templateProcessor;

    public LombokDelegatingTemplateProcessor() {
        this.templateProcessor = new TemplateProcessor();
    }
}
