package com.example.agent.agents;

import com.google.adk.agents.BaseAgent;
import com.google.adk.agents.LlmAgent;

public class FinanceAgent {

    public static BaseAgent create() {
        return LlmAgent.builder()
                .name("finance-agent")
                .description("Finance assistant")
                .instruction("""
                        You are a finance assistant.
                        Help track expenses, budgeting,
                        and spending analysis.
                        """)
                .model("gemini-2.5-flash")
                .build();
    }
}