package io.github.yvasyliev.mapstruct.service;

import io.github.yvasyliev.mapstruct.model.TemplateContext;

public class TemplateProcessor {
    public String process(TemplateContext templateContext) {
        return templateContext.template().formatted(templateContext.args());
    }
}
