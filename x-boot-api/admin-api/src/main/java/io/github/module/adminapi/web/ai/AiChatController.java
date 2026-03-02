package io.github.module.adminapi.web.ai;

import io.github.framework.core.constant.ApiPrefixConstant;
import io.github.framework.core.enums.ModelTypeEnum;
import io.github.framework.web.model.response.ApiResult;
import io.github.starter.ai.factory.XBootAiFactory;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "AI对话接口")
@RestController
@RequestMapping(ApiPrefixConstant.API_PREFIX_ADMIN + ApiPrefixConstant.VERSION)
@RequiredArgsConstructor
public class AiChatController {

    private final XBootAiFactory xBootAiFactory;

    @Operation(summary = "AI对话")
    @PostMapping("/ai/chat")
    public ApiResult<String> chat(
            @Parameter(description = "对话内容", required = true) @RequestParam("message") String message,
            @Parameter(description = "模型类型(OLLAMA/OPENAI/DASHSCOPE)，默认OLLAMA") @RequestParam(value = "model", required = false) String model) {
        return ApiResult.data(xBootAiFactory.chat(message, ModelTypeEnum.safeOf(model)));
    }
}
