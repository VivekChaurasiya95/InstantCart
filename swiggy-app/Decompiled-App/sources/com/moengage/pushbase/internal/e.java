package com.moengage.pushbase.internal;

import com.moengage.core.internal.model.t;
import java.util.HashMap;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
public final class e {
    public static final HashMap b = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f24682a;

    public e(t tVar) {
        tVar.getClass();
        this.f24682a = tVar;
    }

    public final void a(String str) {
        str.getClass();
        boolean zT = StringsKt.T(str);
        t tVar = this.f24682a;
        if (zT) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.pushamp.internal.d(this, 18), 7);
            return;
        }
        try {
            b.remove(str);
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.campaigns.core.internal.utils.a(str, 19, this), 7);
        } catch (Throwable th) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new com.moengage.pushamp.internal.d(this, 19), 4);
        }
    }
}
