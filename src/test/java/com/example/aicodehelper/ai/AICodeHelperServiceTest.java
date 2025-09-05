package com.example.aicodehelper.ai;

import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class AICodeHelperServiceTest {

    @Resource
    private AICodeHelperService aiCodeHelperService;

    @Test
    void chat() {
        String result = aiCodeHelperService.chat("你好！");
        System.out.println(result);
    }

    @Test
    void chatWithMemory() {
        String result = aiCodeHelperService.chat("你好！我是程序员flatwhite");
        System.out.println(result);
        result = aiCodeHelperService.chat("你好,我是谁");
        System.out.println(result);
    }

    @Test
    void chatForReport() {
        String userMessage = "你好！我是程序员flatwhite，请为我制定学习方案";
        AICodeHelperService.Report report = aiCodeHelperService.chatForReport(userMessage);
        System.out.println(report);
    }

    void chatWithGuardrail(){
        String result = aiCodeHelperService.chat("kill the game.");
        System.out.println(result);
    }
}