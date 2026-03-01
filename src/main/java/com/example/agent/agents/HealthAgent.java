package com.example.agent.agents;

import com.google.adk.agents.BaseAgent;
import com.google.adk.agents.LlmAgent;

public class HealthAgent {

    public static BaseAgent create() {
        return LlmAgent.builder()
                .name("health-agent")
                .description("Health assistant")
                .instruction("""
                        You are a health assistant.
                        Provide non-diagnostic health guidance.
                        """)
                .model("gemini-2.5-flash")
                .build();
    }
}