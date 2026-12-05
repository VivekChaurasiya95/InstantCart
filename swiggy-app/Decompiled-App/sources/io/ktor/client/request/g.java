package io.ktor.client.request;

import kotlin.jvm.internal.a0;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes8.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final io.ktor.util.a f86069a;

    static {
        a0 a0VarC;
        kotlin.jvm.internal.f fVarA = q.a(io.ktor.util.reflect.a.class);
        try {
            a0VarC = q.c(io.ktor.util.reflect.a.class);
        } catch (Throwable unused) {
            a0VarC = null;
        }
        f86069a = new io.ktor.util.a("BodyTypeAttributeKey", new io.ktor.util.reflect.a(fVarA, a0VarC));
    }
}
