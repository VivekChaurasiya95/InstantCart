package com.moengage.core.internal.logger;

import android.content.Context;
import com.moengage.core.internal.model.t;
import java.util.List;
import kotlinx.serialization.json.r;

/* JADX INFO: loaded from: classes4.dex */
public final class i implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f24180a;
    public final t b;

    public i(Context context, t tVar) {
        tVar.getClass();
        this.f24180a = context;
        this.b = tVar;
    }

    @Override // com.moengage.core.internal.logger.d
    public final void a(int i2, String str, String str2, List list, Throwable th) {
        str.getClass();
        str2.getClass();
        list.getClass();
        com.google.android.play.core.integrity.d dVar = com.moengage.core.internal.h.f24118a;
        k kVarD = com.moengage.core.internal.h.d(this.f24180a, this.b);
        kVarD.f24190f.submit(new j(i2, 0, kVarD, str2, list, th));
    }

    @Override // com.moengage.core.internal.logger.d
    public final boolean b(int i2) {
        com.moengage.core.internal.model.remoteconfig.e eVar = this.b.b().f24498f;
        r rVar = e.f24174a;
        return eVar.b && eVar.f24444a >= i2;
    }
}
