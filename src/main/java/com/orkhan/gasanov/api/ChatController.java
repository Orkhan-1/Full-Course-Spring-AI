package com.orkhan.gasanov.api;

import java.util.Map;

import jakarta.validation.Valid;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class ChatController {

    private static final String INLINE_TEMPLATE = """
            You are an experienced Java and Spring instructor.
            Explain {topic} to {audience}.
            Use a {tone} tone.
            Organize the answer into:
            1. A concise definition
            2. Why the concept matters
            3. A practical Java or Spring example, when relevant
            4. A short recap
            Avoid unexplained jargon.
            """;

    private final ChatClient chatClient;
    private final PromptTemplate resourceTemplate;

    public ChatController(
            ChatClient chatClient,
            @Value("classpath:/prompt-templates/topic-explainer.st") Resource templateResource) {
        this.chatClient = chatClient;
        this.resourceTemplate = new PromptTemplate(templateResource);
    }

    @PostMapping("/chat")
    public ChatResponse chat(@Valid @RequestBody ChatRequest request) {
        String reply = chatClient.prompt()
                .user(request.message())
                .call()
                .content();

        return new ChatResponse(safeReply(reply));
    }

    @PostMapping("/chat/inline-template")
    public PromptResponse chatWithInlineTemplate(@Valid @RequestBody PromptRequest request) {
        Map<String, Object> variables = variables(request);

        String renderedPrompt = new PromptTemplate(INLINE_TEMPLATE).render(variables);

        // ChatClient also supports template variables directly in its fluent API.
        String reply = chatClient.prompt()
                .user(user -> user
                        .text(INLINE_TEMPLATE)
                        .param("topic", request.topic())
                        .param("audience", request.audience())
                        .param("tone", request.tone()))
                .call()
                .content();

        return new PromptResponse(renderedPrompt, safeReply(reply));
    }

    @PostMapping("/chat/template")
    public PromptResponse chatWithResourceTemplate(@Valid @RequestBody PromptRequest request) {
        String renderedPrompt = resourceTemplate.render(variables(request));
        String reply = chatClient.prompt()
                .user(renderedPrompt)
                .call()
                .content();

        return new PromptResponse(renderedPrompt, safeReply(reply));
    }

    private Map<String, Object> variables(PromptRequest request) {
        return Map.of(
                "topic", request.topic(),
                "audience", request.audience(),
                "tone", request.tone());
    }

    private String safeReply(String reply) {
        return reply == null || reply.isBlank()
                ? "The model returned an empty response."
                : reply;
    }
}
