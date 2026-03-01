package com.example.agent;

import com.example.agent.agents.*;
import com.google.adk.agents.BaseAgent;
import com.google.adk.agents.RunConfig;
import com.google.adk.events.Event;
import com.google.adk.runner.InMemoryRunner;
import com.google.adk.sessions.Session;
import com.google.genai.types.Content;
import com.google.genai.types.Part;
import io.reactivex.rxjava3.core.Flowable;

import java.util.Scanner;

public class AgentCliRunner {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("""
                Select Agent:
                1 - Finance
                2 - Health
                3 - Academic
                4 - Mental Health
                """);

        int choice = Integer.parseInt(scanner.nextLine());

        BaseAgent selectedAgent;

        switch (choice) {
            case 1 -> selectedAgent = FinanceAgent.create();
            case 2 -> selectedAgent = HealthAgent.create();
            case 3 -> selectedAgent = AcademicAgent.create();
            case 4 -> selectedAgent = MentalHealthAgent.create();
            default -> {
                System.out.println("Invalid choice!");
                return;
            }
        }

        RunConfig runConfig = RunConfig.builder().build();
        InMemoryRunner runner = new InMemoryRunner(selectedAgent);

        Session session = runner.sessionService()
                .createSession(runner.appName(), "user123")
                .blockingGet();

        while (true) {

            System.out.print("\nYou > ");
            String input = scanner.nextLine();

            if ("quit".equalsIgnoreCase(input))
                break;

            Content msg = Content.fromParts(Part.fromText(input));

            Flowable<Event> events =
                    runner.runAsync(
                            session.userId(),
                            session.id(),
                            msg,
                            runConfig
                    );

            System.out.print("\nAgent > ");

            events.blockingForEach(event -> {
                if (event.finalResponse()) {
                    System.out.println(event.stringifyContent());
                }
            });
        }
    }
}