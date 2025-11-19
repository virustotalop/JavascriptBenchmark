package com.gmail.virustotalop.benchmark;

import com.gmail.virustotalop.benchmark.runner.AbstractRunner;
import com.gmail.virustotalop.benchmark.runner.JavetRunner;
import com.gmail.virustotalop.benchmark.runner.NashornRunner;
import com.gmail.virustotalop.benchmark.runner.RhinoRunner;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        String script = "() => 5 + 5";
        int iterations = 1000000;
        try {
            List<AbstractRunner> runners = List.of(
                    new NashornRunner(script),
                    new RhinoRunner(script),
                    new JavetRunner(script)
            );
            for (AbstractRunner runner : runners) {
                long time = runner.run(iterations);
                System.out.println(runner.getClass().getSimpleName() + " took " + time + "ms to run " + iterations + " iterations!");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}