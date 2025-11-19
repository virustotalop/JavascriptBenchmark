package com.gmail.virustotalop.benchmark.runner;

import org.openjdk.nashorn.api.scripting.NashornScriptEngineFactory;

import javax.script.Compilable;
import javax.script.CompiledScript;
import javax.script.ScriptEngine;
import javax.script.ScriptException;

public class NashornRunner extends AbstractRunner {

    private final CompiledScript compiled;

    public NashornRunner(String script) throws ScriptException {
        super(script);
        ClassLoader cl = this.getClass().getClassLoader();
        Thread.currentThread().setContextClassLoader(cl);
        System.setProperty("nashorn.args", "--language=es6");
        ScriptEngine engine = new NashornScriptEngineFactory().getScriptEngine();
        Compilable compilable = (Compilable) engine;
        this.compiled = compilable.compile(this.script);
    }

    @Override
    public void runOnce() throws Exception {
        this.compiled.eval();
    }
}
