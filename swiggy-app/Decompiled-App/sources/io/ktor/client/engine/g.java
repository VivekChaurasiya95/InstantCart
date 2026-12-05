package io.ktor.client.engine;

import kotlin.jvm.internal.a0;
import kotlin.jvm.internal.q;
import kotlin.reflect.KTypeProjection;
import kotlinx.coroutines.c0;

/* JADX INFO: loaded from: classes8.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c0 f85843a = new c0("call-context");
    public static final io.ktor.util.a b;

    static {
        a0 a0VarD;
        kotlin.jvm.internal.f fVarA = q.a(io.ktor.client.c.class);
        try {
            KTypeProjection.f87500c.getClass();
            a0VarD = q.d(io.ktor.client.c.class, KTypeProjection.f87501d);
        } catch (Throwable unused) {
            a0VarD = null;
        }
        b = new io.ktor.util.a("client-config", new io.ktor.util.reflect.a(fVarA, a0VarD));
    }
}
