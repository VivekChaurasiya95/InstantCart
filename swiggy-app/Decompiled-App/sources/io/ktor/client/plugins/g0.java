package io.ktor.client.plugins;

import io.ktor.http.Url;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.KVariance;

/* JADX INFO: loaded from: classes8.dex */
public abstract class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f86012a = 0;

    static {
        kotlin.jvm.internal.a0 a0VarD;
        org.slf4j.d.c("io.ktor.client.plugins.HttpTimeout");
        HttpTimeoutKt$HttpTimeout$2.f85957h.getClass();
        kotlin.jvm.internal.f fVarA = kotlin.jvm.internal.q.a(io.ktor.client.plugins.api.d.class);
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
            new io.ktor.util.a("HttpTimeout", new io.ktor.util.reflect.a(fVarA, a0VarD));
        } catch (Throwable unused) {
            a0VarD = null;
        }
    }

    public static final SocketTimeoutException a(com.google.android.gms.ads.internal.client.r rVar, IOException iOException) {
        Object obj;
        rVar.getClass();
        StringBuilder sb = new StringBuilder("Socket timeout has expired [url=");
        sb.append((Url) rVar.b);
        sb.append(", socket_timeout=");
        f0 f0Var = (f0) rVar.a();
        if (f0Var == null || (obj = f0Var.f86010c) == null) {
            obj = "unknown";
        }
        SocketTimeoutException socketTimeoutException = new SocketTimeoutException(androidx.activity.a.o(sb, obj, "] ms"));
        socketTimeoutException.initCause(iOException);
        return socketTimeoutException;
    }
}
