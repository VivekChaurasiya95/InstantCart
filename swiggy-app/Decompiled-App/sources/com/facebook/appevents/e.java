package com.facebook.appevents;

import android.content.Intent;
import android.os.Bundle;
import com.bumptech.glide.load.model.y;
import com.facebook.FacebookRequestError;
import com.facebook.LoggingBehavior;
import com.facebook.internal.q;
import com.facebook.internal.r;
import com.facebook.p;
import com.facebook.s;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static ScheduledFuture f16023c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile y f16022a = new y(1);
    public static final ScheduledExecutorService b = Executors.newSingleThreadScheduledExecutor();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final androidx.compose.ui.platform.m f16024d = new androidx.compose.ui.platform.m(4);

    public static final p a(final AccessTokenAppIdPair accessTokenAppIdPair, final m mVar, boolean z, final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.p pVar) {
        Set set = com.facebook.internal.instrument.crashshield.a.f16296a;
        if (!set.contains(e.class)) {
            try {
                String str = accessTokenAppIdPair.f15927a;
                com.facebook.internal.o oVarK = q.k(str, false);
                String str2 = p.f16375j;
                final p pVarM = com.moengage.pushbase.a.M(null, String.format("%s/activities", Arrays.copyOf(new Object[]{str}, 1)), null, null);
                pVarM.f16385i = true;
                Bundle bundle = pVarM.f16380d;
                if (bundle == null) {
                    bundle = new Bundle();
                }
                bundle.putString("access_token", accessTokenAppIdPair.b);
                synchronized (g.c()) {
                    set.contains(g.class);
                }
                String str3 = g.f16031c;
                String strX = com.moengage.pushbase.a.x();
                if (strX != null) {
                    bundle.putString("install_referrer", strX);
                }
                pVarM.f16380d = bundle;
                int iD = mVar.d(pVarM, com.facebook.k.a(), oVarK != null ? oVarK.f16310a : false, z);
                if (iD != 0) {
                    pVar.f6494a += iD;
                    pVarM.j(new com.facebook.m() { // from class: com.facebook.appevents.d
                        @Override // com.facebook.m
                        public final void a(s sVar) {
                            AccessTokenAppIdPair accessTokenAppIdPair2 = accessTokenAppIdPair;
                            p pVar2 = pVarM;
                            m mVar2 = mVar;
                            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.p pVar3 = pVar;
                            if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(e.class)) {
                                return;
                            }
                            try {
                                sVar.getClass();
                                e.e(accessTokenAppIdPair2, pVar2, sVar, mVar2, pVar3);
                            } catch (Throwable th) {
                                com.facebook.internal.instrument.crashshield.a.a(th, e.class);
                            }
                        }
                    });
                    return pVarM;
                }
            } catch (Throwable th) {
                com.facebook.internal.instrument.crashshield.a.a(th, e.class);
                return null;
            }
        }
        return null;
    }

    public static final ArrayList b(y yVar, androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.p pVar) {
        m mVar;
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(e.class)) {
            return null;
        }
        try {
            yVar.getClass();
            boolean zE = com.facebook.k.e(com.facebook.k.a());
            ArrayList arrayList = new ArrayList();
            for (AccessTokenAppIdPair accessTokenAppIdPair : yVar.d()) {
                synchronized (yVar) {
                    accessTokenAppIdPair.getClass();
                    mVar = (m) yVar.f15382a.get(accessTokenAppIdPair);
                }
                if (mVar == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                p pVarA = a(accessTokenAppIdPair, mVar, zE, pVar);
                if (pVarA != null) {
                    arrayList.add(pVarA);
                    if (com.facebook.appevents.cloudbridge.c.f15952a) {
                        com.facebook.appevents.cloudbridge.l.c(pVarA);
                    }
                }
            }
            return arrayList;
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, e.class);
            return null;
        }
    }

    public static final void c(FlushReason flushReason) {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(e.class)) {
            return;
        }
        try {
            flushReason.getClass();
            b.execute(new defpackage.i(flushReason, 11));
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, e.class);
        }
    }

    public static final void d(FlushReason flushReason) {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(e.class)) {
            return;
        }
        try {
            flushReason.getClass();
            f16022a.a(c.P());
            try {
                androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.p pVarF = f(flushReason, f16022a);
                if (pVarF != null) {
                    Intent intent = new Intent("com.facebook.sdk.APP_EVENTS_FLUSHED");
                    intent.putExtra("com.facebook.sdk.APP_EVENTS_NUM_EVENTS_FLUSHED", pVarF.f6494a);
                    intent.putExtra("com.facebook.sdk.APP_EVENTS_FLUSH_RESULT", (FlushResult) pVarF.b);
                    androidx.localbroadcastmanager.content.c.a(com.facebook.k.a()).c(intent);
                }
            } catch (Exception e2) {
                LogInstrumentation.w("com.facebook.appevents.e", "Caught unexpected exception while flushing app events: ", e2);
            }
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, e.class);
        }
    }

    public static final void e(AccessTokenAppIdPair accessTokenAppIdPair, p pVar, s sVar, m mVar, androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.p pVar2) {
        FlushResult flushResult;
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(e.class)) {
            return;
        }
        try {
            sVar.getClass();
            FacebookRequestError facebookRequestError = sVar.f16396c;
            FlushResult flushResult2 = FlushResult.SUCCESS;
            if (facebookRequestError == null) {
                flushResult = flushResult2;
            } else if (facebookRequestError.b == -1) {
                flushResult = FlushResult.NO_CONNECTIVITY;
            } else {
                String.format("Failed:\n  Response: %s\n  Error %s", Arrays.copyOf(new Object[]{sVar.toString(), facebookRequestError.toString()}, 2));
                flushResult = FlushResult.SERVER_ERROR;
            }
            com.facebook.k.g(LoggingBehavior.APP_EVENTS);
            mVar.b(facebookRequestError != null);
            FlushResult flushResult3 = FlushResult.NO_CONNECTIVITY;
            if (flushResult == flushResult3) {
                com.facebook.k.c().execute(new androidx.activity.d(10, accessTokenAppIdPair, mVar));
            }
            if (flushResult == flushResult2 || ((FlushResult) pVar2.b) == flushResult3) {
                return;
            }
            flushResult.getClass();
            pVar2.b = flushResult;
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, e.class);
        }
    }

    public static final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.p f(FlushReason flushReason, y yVar) {
        if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(e.class)) {
            try {
                flushReason.getClass();
                yVar.getClass();
                androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.p pVar = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.p();
                pVar.b = FlushResult.SUCCESS;
                ArrayList arrayListB = b(yVar, pVar);
                if (!arrayListB.isEmpty()) {
                    com.moengage.pushbase.a aVar = r.f16328d;
                    com.moengage.pushbase.a.J(LoggingBehavior.APP_EVENTS, "com.facebook.appevents.e", "Flushing %d events due to %s.", Integer.valueOf(pVar.f6494a), flushReason.toString());
                    Iterator it = arrayListB.iterator();
                    while (it.hasNext()) {
                        ((p) it.next()).c();
                    }
                    return pVar;
                }
            } catch (Throwable th) {
                com.facebook.internal.instrument.crashshield.a.a(th, e.class);
                return null;
            }
        }
        return null;
    }
}
