package com.moengage.core.internal.logger;

import android.content.Context;
import com.moengage.core.internal.model.t;
import com.moengage.core.internal.q;
import java.util.List;
import java.util.Map;
import kotlinx.serialization.json.r;

/* JADX INFO: loaded from: classes4.dex */
public final class c implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f24173a;

    public c(Context context) {
        this.f24173a = context;
    }

    @Override // com.moengage.core.internal.logger.d
    public final void a(int i2, String str, String str2, List list, Throwable th) {
        str.getClass();
        str2.getClass();
        list.getClass();
        try {
            Map map = q.b;
            map.getClass();
            for (t tVar : map.values()) {
                com.moengage.core.internal.model.remoteconfig.e eVar = tVar.b().f24498f;
                r rVar = e.f24174a;
                if (eVar.b && eVar.f24444a >= i2) {
                    com.google.android.play.core.integrity.d dVar = com.moengage.core.internal.h.f24118a;
                    k kVarD = com.moengage.core.internal.h.d(this.f24173a, tVar);
                    int i3 = i2;
                    String str3 = str2;
                    List list2 = list;
                    Throwable th2 = th;
                    kVarD.f24190f.submit(new j(i3, 0, kVarD, str3, list2, th2));
                    i2 = i3;
                    str2 = str3;
                    list = list2;
                    th = th2;
                }
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.moengage.core.internal.logger.d
    public final boolean b(int i2) {
        return true;
    }
}
