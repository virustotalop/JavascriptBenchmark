package com.gmail.virustotalop.benchmark.runner;

import org.mozilla.javascript.engine.RhinoScriptEngine;
import org.mozilla.javascript.engine.RhinoScriptEngineFactory;

import javax.script.CompiledScript;
import javax.script.ScriptEngine;
import javax.script.ScriptException;

public class RhinoRunner extends AbstractRunner {

    private final CompiledScript compiledScript;

    public RhinoRunner(String script) throws ScriptException {
        super(script);
        RhinoScriptEngine engine = (RhinoScriptEngine) new RhinoScriptEngineFactory().getScriptEngine();
        this.compiledScript = engine.compile(this.script);
    }

    @Override
    public void runOnce() throws Exception {
        this.compiledScript.eval();
    }
}
