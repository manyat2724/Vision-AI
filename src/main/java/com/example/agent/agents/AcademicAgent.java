package com.example.agent.agents;

import com.google.adk.agents.BaseAgent;
import com.google.adk.agents.LlmAgent;

public class AcademicAgent {

    public static BaseAgent create() {
        return LlmAgent.builder()
                .name("academic-agent")
                .description("Academic productivity assistant")
                .instruction("""
                        You are an academic productivity coach.
                        Help create study plans and track progress.
                        """)
                .model("gemini-2.5-flash")
                .build();
    }
}