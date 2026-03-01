package com.example.agent.agents;

import com.google.adk.agents.BaseAgent;
import com.google.adk.agents.LlmAgent;

public class MentalHealthAgent {

    public static BaseAgent create() {
        return LlmAgent.builder()
                .name("mental-health-agent")
                .description("Mental wellness assistant")
                .instruction("""
                        You are an empathetic mental wellness assistant.
                        Support users emotionally without diagnosis.
                        """)
                .model("gemini-2.5-flash")
                .build();
    }
}