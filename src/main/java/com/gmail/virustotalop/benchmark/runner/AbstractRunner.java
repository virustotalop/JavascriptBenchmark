package com.gmail.virustotalop.benchmark.runner;

public abstract class AbstractRunner {

    protected final String script;

    public AbstractRunner(String script) {
        this.script = script;
    }

    public final long run(int iterations) throws Exception {
        //Warmup
        for (int i = 0; i < iterations * 2; i++) {
            this.runOnce();
        }
        long start = System.currentTimeMillis();
        for (int i = 0; i < iterations; i++) {
            this.runOnce();
        }
        return System.currentTimeMillis() - start;
    }

    public abstract void runOnce() throws Exception;

}
