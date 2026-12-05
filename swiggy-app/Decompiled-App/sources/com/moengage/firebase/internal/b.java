package com.moengage.firebase.internal;

import android.content.Context;
import androidx.compose.foundation.text.input.internal.n;
import androidx.work.impl.i;
import com.moengage.core.internal.h;
import com.moengage.core.internal.j;
import com.moengage.core.internal.logger.g;
import com.moengage.core.internal.model.PushTokenType;
import com.moengage.core.internal.model.t;
import com.moengage.core.internal.q;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f24616a;
    public final Object b;

    public b(t tVar) {
        tVar.getClass();
        this.f24616a = tVar;
        this.b = new Object();
    }

    public final void a(Context context, String str, String str2) {
        if (StringsKt.T(str)) {
            return;
        }
        g.a(this.f24616a.a(), 0, null, null, new com.moengage.core.internal.featureusage.b(1, this, str, str2), 7);
        try {
            synchronized (this.b) {
                try {
                    com.google.android.play.core.integrity.d dVar = d.f24618a;
                    t tVar = this.f24616a;
                    context.getClass();
                    tVar.getClass();
                    com.moengage.firebase.internal.repository.a aVar = (com.moengage.firebase.internal.repository.a) d.b.f(tVar.f24462a.f24344a, new com.moengage.analytics.internal.g(context, tVar, 6));
                    n nVar = aVar.f24624a;
                    Context context2 = (Context) nVar.b;
                    t tVar2 = (t) nVar.f4810c;
                    tVar2.getClass();
                    String str3 = (String) h.f(context2, tVar2).b.S().f12620a;
                    boolean zEquals = str.equals(str3);
                    boolean z = !zEquals;
                    if (!zEquals) {
                        aVar.a(str);
                        j.h(context, this.f24616a, PushTokenType.FCM);
                        b(context, str2);
                    }
                    g.a(this.f24616a.a(), 0, null, null, new com.moengage.core.internal.storage.b(this, str3, str, z, 1), 7);
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Exception e2) {
            g.a(this.f24616a.a(), 1, e2, null, new com.moengage.core.internal.storage.c(this, 25), 4);
        }
    }

    public final void b(Context context, String str) {
        androidx.compose.ui.graphics.layer.a aVar = new androidx.compose.ui.graphics.layer.a(2);
        aVar.a(str, "registered_by");
        aVar.f7128a = false;
        String str2 = this.f24616a.f24462a.f24344a;
        context.getClass();
        str2.getClass();
        t tVarB = q.b(str2);
        if (tVarB == null) {
            return;
        }
        tVarB.c().e(new com.moengage.core.internal.executor.e("TRACK_EVENT", false, new i(tVarB, context, "TOKEN_EVENT", aVar, 2)));
    }
}
