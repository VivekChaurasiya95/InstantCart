package io.ktor.client.plugins;

import java.util.Collections;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.KVariance;

/* JADX INFO: loaded from: classes8.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final io.ktor.util.a f86019a;
    public static final io.ktor.util.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Lazy f86020c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final io.ktor.client.plugins.api.c f86021d;

    static {
        kotlin.jvm.internal.a0 a0VarC;
        kotlin.jvm.internal.a0 a0VarC2;
        kotlin.jvm.internal.f fVarA = kotlin.jvm.internal.q.a(Unit.class);
        kotlin.jvm.internal.a0 a0VarD = null;
        try {
            a0VarC = kotlin.jvm.internal.q.c(Unit.class);
        } catch (Throwable unused) {
            a0VarC = null;
        }
        f86019a = new io.ktor.util.a("SkipSaveBody", new io.ktor.util.reflect.a(fVarA, a0VarC));
        kotlin.jvm.internal.f fVarA2 = kotlin.jvm.internal.q.a(Unit.class);
        try {
            a0VarC2 = kotlin.jvm.internal.q.c(Unit.class);
        } catch (Throwable unused2) {
            a0VarC2 = null;
        }
        b = new io.ktor.util.a("ResponseBodySaved", new io.ktor.util.reflect.a(fVarA2, a0VarC2));
        f86020c = LazyKt.lazy(new h());
        f86021d = new io.ktor.client.plugins.api.c("SaveBody", new in.swiggy.klytics.transformer.b(25), new a(2));
        int i2 = DoubleReceivePluginKt$SaveBodyPlugin$1.b;
        kotlin.jvm.internal.f fVarA3 = kotlin.jvm.internal.q.a(io.ktor.client.plugins.api.d.class);
        try {
            kotlin.reflect.m mVar = KTypeProjection.f87500c;
            kotlin.jvm.internal.f fVarA4 = kotlin.jvm.internal.q.a(io.ktor.client.plugins.api.c.class);
            KVariance kVariance = KVariance.INVARIANT;
            kotlin.jvm.internal.q.f87457a.getClass();
            kotlin.jvm.internal.x xVar = new kotlin.jvm.internal.x(fVarA4, kVariance);
            List listSingletonList = Collections.singletonList(kotlin.jvm.internal.q.c(Object.class));
            listSingletonList.getClass();
            if (xVar.f87465e != null) {
                throw new IllegalStateException(("Upper bounds of type parameter '" + xVar + "' have already been initialized.").toString());
            }
            xVar.f87465e = listSingletonList;
            kotlin.jvm.internal.a0 a0VarB = kotlin.jvm.internal.r.b(xVar, Collections.EMPTY_LIST, false);
            mVar.getClass();
            a0VarD = kotlin.jvm.internal.q.d(io.ktor.client.plugins.api.d.class, kotlin.reflect.m.a(a0VarB));
            new io.ktor.util.a("DoubleReceivePlugin", new io.ktor.util.reflect.a(fVarA3, a0VarD));
        } catch (Throwable unused3) {
        }
    }

    public static final org.slf4j.b a() {
        return (org.slf4j.b) f86020c.getF87262a();
    }
}
