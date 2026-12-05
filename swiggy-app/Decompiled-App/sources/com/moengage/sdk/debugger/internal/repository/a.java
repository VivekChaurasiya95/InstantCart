package com.moengage.sdk.debugger.internal.repository;

import android.content.Context;
import com.moengage.core.internal.h;
import com.moengage.core.internal.lifecycle.j;
import com.moengage.core.internal.logger.g;
import com.moengage.core.internal.model.remoteconfig.e;
import com.moengage.core.internal.model.t;
import com.moengage.core.internal.remoteconfig.c;
import in.swiggy.android.mndutils.m;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m f24876a;

    public a(m mVar) {
        this.f24876a = mVar;
    }

    public final void a() {
        com.moengage.core.internal.logger.m mVar = com.moengage.core.internal.logger.m.f24194a;
        m mVar2 = this.f24876a;
        Context context = (Context) mVar2.b;
        t tVar = (t) mVar2.f57184c;
        tVar.getClass();
        g.a(tVar.a(), 0, null, null, new j(10), 7);
        if (!tVar.b().f24498f.b) {
            g.a(tVar.a(), 2, null, null, new j(11), 6);
            return;
        }
        h.d(context, tVar).a();
        ((com.moengage.core.internal.model.database.a) h.f(context, tVar).b.f7781e).f24296a.e("core_debugger_log_config");
        tVar.d(c.a(tVar.b(), new e(0, false)));
    }
}
