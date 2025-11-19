package com.gmail.virustotalop.benchmark.runner;

import com.caoccao.javet.exceptions.JavetException;
import com.caoccao.javet.interception.logging.JavetStandardConsoleInterceptor;
import com.caoccao.javet.interop.V8Host;
import com.caoccao.javet.interop.V8Runtime;
import com.caoccao.javet.values.reference.V8Script;

public class JavetRunner extends AbstractRunner {

    private final V8Script executor;

    public JavetRunner(String script) throws JavetException {
        super(script);
        V8Runtime runtime = V8Host.getV8Instance().createV8Runtime();
        JavetStandardConsoleInterceptor javetStandardConsoleInterceptor = new JavetStandardConsoleInterceptor(runtime);
        javetStandardConsoleInterceptor.register(runtime.getGlobalObject());
        this.executor = runtime.getExecutor(this.script).compileV8Script();
    }

    @Override
    public void runOnce() throws JavetException {
        this.executor.execute(false);
    }
}