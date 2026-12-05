package io.github.jamsesso.jsonlogic.evaluator.expressions;

import io.github.jamsesso.jsonlogic.evaluator.JsonLogicEvaluationException;
import java.io.PrintStream;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public final class e implements j {
    public static final e b = new e(System.out);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PrintStream f85761a;

    public e(PrintStream printStream) {
        this.f85761a = printStream;
    }

    @Override // io.github.jamsesso.jsonlogic.evaluator.c
    public final String b() {
        return "log";
    }

    @Override // io.github.jamsesso.jsonlogic.evaluator.expressions.j
    public final Object c(List list, Object obj) throws JsonLogicEvaluationException {
        if (list.isEmpty()) {
            throw new JsonLogicEvaluationException("log operator requires exactly 1 argument");
        }
        Object obj2 = list.get(0);
        this.f85761a.println("JsonLogic: " + obj2);
        return obj2;
    }
}
