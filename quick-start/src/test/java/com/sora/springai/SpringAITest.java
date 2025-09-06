package com.sora.springai;

import com.alibaba.cloud.ai.dashscope.chat.DashScopeChatModel;
import org.junit.jupiter.api.Test;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.prompt.DefaultChatOptions;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.deepseek.DeepSeekAssistantMessage;
import org.springframework.ai.deepseek.DeepSeekChatModel;
import org.springframework.ai.deepseek.DeepSeekChatOptions;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.ai.ollama.api.OllamaOptions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Arrays;
import java.util.List;

@SpringBootTest
public class SpringAITest {

    @Test
    public void deepseekTest1(@Autowired DeepSeekChatModel deepSeekChatModel){
        String call = deepSeekChatModel.call("介绍spring ai spring ai alibaba");
        System.out.println(call);
    }

    @Test
    public void deepseekTest2(@Autowired DeepSeekChatModel deepSeekChatModel){
        DeepSeekChatOptions options = DeepSeekChatOptions.builder()
//                .maxTokens(10)
                .stop(Arrays.asList("政治"))
                .temperature(1.0).build();

        Prompt prompt = new Prompt("介绍spring ai spring ai alibaba",options);
        ChatResponse call = deepSeekChatModel.call(prompt);
        System.out.println(call.getResult().getOutput().getText());
    }

    @Test
    public void deepseekReasoningTest(@Autowired DeepSeekChatModel deepSeekChatModel){
        Prompt prompt = new Prompt("介绍spring ai spring ai alibaba");
        ChatResponse call = deepSeekChatModel.call(prompt);
        DeepSeekAssistantMessage output = (DeepSeekAssistantMessage) call.getResult().getOutput();
        System.out.println(output.getReasoningContent());  //深度思考内容
        System.out.println(output.getText());
    }


    @Test
    public void qwenTest1(@Autowired DashScopeChatModel dashScopeChatModel){
        String call = dashScopeChatModel.call("介绍spring ai spring ai alibaba");
        System.out.println(call);
    }


    //生成语音，图片，视频


    @Test
    public void ollamaTest1(@Autowired OllamaChatModel ollamaChatModel){  //no stop settings provided
        String call = ollamaChatModel.call("介绍spring ai spring ai alibaba/no_think"); //soft stop
        System.out.println(call);
    }
}
