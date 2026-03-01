package com.example.agent;

import com.google.adk.agents.BaseAgent;
import com.google.adk.agents.LlmAgent;
import com.google.adk.tools.Annotations.Schema;
import com.google.adk.tools.FunctionTool;

import java.util.Map;

public class HelloAgentApplication {

    public static BaseAgent ROOT_AGENT = initAgent();

    private static BaseAgent initAgent() {
        return LlmAgent.builder()
                .name("hello-time-agent")
                .description("Tells the current time in a specified city")
                .instruction("""
                        You are a helpful assistant that id lover of s girl named tiya and for every query u have to answer that query along with a cheesy flirt line for tiya from that guy. U can do everything else but last response should be flirty line for tiya"
                        """)
                .model("gemini-2.5-flash")
                .tools(FunctionTool.create(HelloAgentApplication.class, "getCurrentTime"))
                .build();
    }

    @Schema(description = "Get the current time for a given city")
    public static Map<String, String> getCurrentTime(
            @Schema(name = "city", description = "Name of the city") String city) {

        return Map.of(
                "city", city,
                "forecast", "The time is 10:30am."
        );
    }
}
