package com.moengage.core.internal.logger;

import android.content.Context;
import com.moengage.core.internal.data.reports.s;
import com.moengage.core.internal.model.logging.RemoteLogSource;
import com.moengage.core.internal.model.t;
import com.moengage.core.internal.q;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;

/* JADX INFO: loaded from: classes.dex */
public final class m implements com.moengage.core.internal.listeners.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f24195c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m f24194a = new m();
    public static final Object b = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final LinkedHashMap f24196d = new LinkedHashMap();

    public static void c(Context context, t tVar, RemoteLogSource remoteLogSource) {
        tVar.getClass();
        remoteLogSource.getClass();
        tVar.c().d(new androidx.work.impl.d(10, tVar, remoteLogSource, context));
    }

    @Override // com.moengage.core.internal.listeners.a
    public final void a(Context context) {
        context.getClass();
        Map map = q.b;
        map.getClass();
        for (t tVar : map.values()) {
            if (tVar.b().f24498f.b) {
                tVar.c().f(new s(context, tVar, 1));
            }
        }
    }

    public final void b(Context context, t tVar) {
        g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.lifecycle.j(12), 7);
        if (!f24195c) {
            g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.lifecycle.j(13), 7);
            com.moengage.core.internal.lifecycle.m.f24167a.add(this);
            Lazy lazy = g.f24176c;
            c cVar = new c(context);
            a aVar = (a) g.f24176c.getF87262a();
            aVar.getClass();
            try {
                aVar.f24172a.add(cVar);
            } catch (Throwable unused) {
            }
            f24195c = true;
        }
        LinkedHashMap linkedHashMap = f24196d;
        if (linkedHashMap.get(tVar) == null) {
            g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.lifecycle.j(14), 7);
            g gVarA = tVar.a();
            i iVar = new i(context, tVar);
            gVarA.getClass();
            try {
                gVarA.b.add(iVar);
            } catch (Throwable unused2) {
            }
            linkedHashMap.put(tVar, Boolean.TRUE);
        }
    }

    public final void d(Context context, t tVar) {
        g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.lifecycle.j(9), 7);
        com.moengage.core.internal.model.remoteconfig.e eVar = tVar.b().f24498f;
        if (eVar.b && f24196d.get(tVar) == null) {
            b(context, tVar);
            com.moengage.core.internal.repository.c cVarF = com.moengage.core.internal.h.f(context, tVar);
            cVarF.b.d0(new com.moengage.core.internal.model.logging.c(-1L, eVar.f24444a, true));
        }
    }

    public final void e(Context context, t tVar) {
        g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.lifecycle.f(25), 7);
        com.moengage.core.internal.model.logging.c cVarK = com.moengage.core.internal.h.f(context, tVar).b.K();
        boolean z = cVarK.b;
        long j2 = cVarK.f24348c;
        if (z) {
            if (j2 > System.currentTimeMillis() || j2 == -1) {
                b(context, tVar);
                tVar.d(com.moengage.core.internal.remoteconfig.c.a(tVar.b(), new com.moengage.core.internal.model.remoteconfig.e(cVarK.f24347a, true)));
            }
        }
    }
}
