package io.github.yvasyliev.mapstruct.service;

import io.github.yvasyliev.mapstruct.model.TemplateContext;
import org.mapstruct.Named;

@Named(ExplicitDelegatingTemplateProcessor.NAME)
public class ExplicitDelegatingTemplateProcessor {
    public static final String NAME = "explicitDelegatingTemplateProcessor";

    private final TemplateProcessor templateProcessor;

    public ExplicitDelegatingTemplateProcessor() {
        this.templateProcessor = new TemplateProcessor();
    }

    public String process(TemplateContext templateContext) {
        return templateProcessor.process(templateContext);
    }
}
