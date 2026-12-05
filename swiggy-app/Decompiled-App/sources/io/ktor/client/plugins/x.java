package io.ktor.client.plugins;

import java.util.Collections;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.KVariance;

/* JADX INFO: loaded from: classes8.dex */
public abstract class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final io.ktor.util.a f86043a;

    static {
        kotlin.jvm.internal.a0 a0VarD;
        kotlin.jvm.internal.a0 a0VarC;
        kotlin.jvm.internal.a0 a0VarF;
        kotlin.jvm.internal.a0 a0VarF2;
        kotlin.jvm.internal.a0 a0VarF3;
        Class cls = Boolean.TYPE;
        Class cls2 = Integer.TYPE;
        org.slf4j.d.c("io.ktor.client.plugins.HttpRequestRetry");
        int i2 = HttpRequestRetryKt$HttpRequestRetry$1.b;
        kotlin.jvm.internal.f fVarA = kotlin.jvm.internal.q.a(io.ktor.client.plugins.api.d.class);
        kotlin.jvm.internal.a0 a0VarF4 = null;
        try {
            kotlin.reflect.m mVar = KTypeProjection.f87500c;
            kotlin.jvm.internal.f fVarA2 = kotlin.jvm.internal.q.a(io.ktor.client.plugins.api.c.class);
            KVariance kVariance = KVariance.INVARIANT;
            kotlin.jvm.internal.q.f87457a.getClass();
            kotlin.jvm.internal.x xVar = new kotlin.jvm.internal.x(fVarA2, kVariance);
            List listSingletonList = Collections.singletonList(kotlin.jvm.internal.q.c(Object.class));
            listSingletonList.getClass();
            if (xVar.f87465e != null) {
                throw new IllegalStateException(("Upper bounds of type parameter '" + xVar + "' have already been initialized.").toString());
            }
            xVar.f87465e = listSingletonList;
            kotlin.jvm.internal.a0 a0VarB = kotlin.jvm.internal.r.b(xVar, Collections.EMPTY_LIST, false);
            mVar.getClass();
            a0VarD = kotlin.jvm.internal.q.d(io.ktor.client.plugins.api.d.class, kotlin.reflect.m.a(a0VarB));
            new io.ktor.util.a("RetryFeature", new io.ktor.util.reflect.a(fVarA, a0VarD));
            kotlin.jvm.internal.f fVarA3 = kotlin.jvm.internal.q.a(Integer.class);
            try {
                a0VarC = kotlin.jvm.internal.q.c(cls2);
            } catch (Throwable unused) {
                a0VarC = null;
            }
            f86043a = new io.ktor.util.a("MaxRetriesPerRequestAttributeKey", new io.ktor.util.reflect.a(fVarA3, a0VarC));
            kotlin.jvm.internal.f fVarA4 = kotlin.jvm.internal.q.a(kotlin.jvm.functions.c.class);
            try {
                kotlin.reflect.m mVar2 = KTypeProjection.f87500c;
                kotlin.jvm.internal.a0 a0VarC2 = kotlin.jvm.internal.q.c(a0.class);
                mVar2.getClass();
                a0VarF = kotlin.jvm.internal.q.f(kotlin.jvm.functions.c.class, kotlin.reflect.m.a(a0VarC2), kotlin.reflect.m.a(kotlin.jvm.internal.q.c(io.ktor.client.request.b.class)), kotlin.reflect.m.a(kotlin.jvm.internal.q.c(io.ktor.client.call.e.class)), kotlin.reflect.m.a(kotlin.jvm.internal.q.c(cls)));
            } catch (Throwable unused2) {
                a0VarF = null;
            }
            new io.ktor.util.a("ShouldRetryPerRequestAttributeKey", new io.ktor.util.reflect.a(fVarA4, a0VarF));
            kotlin.jvm.internal.f fVarA5 = kotlin.jvm.internal.q.a(kotlin.jvm.functions.c.class);
            try {
                kotlin.reflect.m mVar3 = KTypeProjection.f87500c;
                kotlin.jvm.internal.a0 a0VarC3 = kotlin.jvm.internal.q.c(a0.class);
                mVar3.getClass();
                a0VarF2 = kotlin.jvm.internal.q.f(kotlin.jvm.functions.c.class, kotlin.reflect.m.a(a0VarC3), kotlin.reflect.m.a(kotlin.jvm.internal.q.c(io.ktor.client.request.c.class)), kotlin.reflect.m.a(kotlin.jvm.internal.q.c(Throwable.class)), kotlin.reflect.m.a(kotlin.jvm.internal.q.c(cls)));
            } catch (Throwable unused3) {
                a0VarF2 = null;
            }
            new io.ktor.util.a("ShouldRetryOnExceptionPerRequestAttributeKey", new io.ktor.util.reflect.a(fVarA5, a0VarF2));
            kotlin.jvm.internal.f fVarA6 = kotlin.jvm.internal.q.a(Function2.class);
            try {
                kotlin.reflect.m mVar4 = KTypeProjection.f87500c;
                kotlin.jvm.internal.a0 a0VarC4 = kotlin.jvm.internal.q.c(z.class);
                mVar4.getClass();
                a0VarF3 = kotlin.jvm.internal.q.f(Function2.class, kotlin.reflect.m.a(a0VarC4), kotlin.reflect.m.a(kotlin.jvm.internal.q.c(io.ktor.client.request.c.class)), kotlin.reflect.m.a(kotlin.jvm.internal.q.c(Unit.class)));
            } catch (Throwable unused4) {
                a0VarF3 = null;
            }
            new io.ktor.util.a("ModifyRequestPerRequestAttributeKey", new io.ktor.util.reflect.a(fVarA6, a0VarF3));
            kotlin.jvm.internal.f fVarA7 = kotlin.jvm.internal.q.a(Function2.class);
            try {
                kotlin.reflect.m mVar5 = KTypeProjection.f87500c;
                kotlin.jvm.internal.a0 a0VarC5 = kotlin.jvm.internal.q.c(y.class);
                mVar5.getClass();
                a0VarF4 = kotlin.jvm.internal.q.f(Function2.class, kotlin.reflect.m.a(a0VarC5), kotlin.reflect.m.a(kotlin.jvm.internal.q.c(cls2)), kotlin.reflect.m.a(kotlin.jvm.internal.q.c(Long.TYPE)));
            } catch (Throwable unused5) {
            }
            new io.ktor.util.a("RetryDelayPerRequestAttributeKey", new io.ktor.util.reflect.a(fVarA7, a0VarF4));
        } catch (Throwable unused6) {
            a0VarD = null;
        }
    }
}
