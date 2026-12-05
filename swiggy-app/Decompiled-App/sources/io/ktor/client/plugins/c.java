package io.ktor.client.plugins;

import kotlin.Unit;

/* JADX INFO: loaded from: classes8.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final io.ktor.util.a f85998a;
    public static final org.slf4j.b b;

    static {
        kotlin.jvm.internal.a0 a0VarC;
        kotlin.jvm.internal.f fVarA = kotlin.jvm.internal.q.a(Unit.class);
        try {
            a0VarC = kotlin.jvm.internal.q.c(Unit.class);
        } catch (Throwable unused) {
            a0VarC = null;
        }
        f85998a = new io.ktor.util.a("ValidateMark", new io.ktor.util.reflect.a(fVarA, a0VarC));
        b = org.slf4j.d.c("io.ktor.client.plugins.DefaultResponseValidation");
    }
}
