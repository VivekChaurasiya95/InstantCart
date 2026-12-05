package io.ktor.client.engine;

import io.ktor.client.plugins.e0;
import java.util.Map;
import kotlin.collections.x0;
import kotlin.jvm.internal.a0;
import kotlin.jvm.internal.q;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.m;

/* JADX INFO: loaded from: classes8.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final io.ktor.util.a f85842a;

    static {
        a0 a0VarB;
        kotlin.jvm.internal.f fVarA = q.a(Map.class);
        try {
            KTypeProjection.f87500c.getClass();
            a0VarB = q.b(q.e(Map.class, m.a(q.d(d.class, KTypeProjection.f87501d)), m.a(q.c(Object.class))));
        } catch (Throwable unused) {
            a0VarB = null;
        }
        f85842a = new io.ktor.util.a("EngineCapabilities", new io.ktor.util.reflect.a(fVarA, a0VarB));
        x0.b(e0.f86007a);
    }
}
