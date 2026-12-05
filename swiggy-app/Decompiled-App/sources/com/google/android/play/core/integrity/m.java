package com.google.android.play.core.integrity;

import com.google.android.gms.tasks.Task;

/* JADX INFO: loaded from: classes4.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f22694a;
    public final x b;

    public m(t tVar, x xVar) {
        this.f22694a = tVar;
        this.b = xVar;
    }

    public final Task a(y yVar) {
        long j2 = yVar.f22720a;
        Object[] objArr = {Long.valueOf(j2)};
        t tVar = this.f22694a;
        tVar.f22711a.b("warmUpIntegrityToken(%s)", objArr);
        com.google.android.gms.tasks.i iVar = new com.google.android.gms.tasks.i();
        p pVar = new p(tVar, iVar, j2, iVar);
        com.google.android.play.integrity.internal.e eVar = tVar.f22714e;
        eVar.getClass();
        eVar.a().post(new com.google.android.play.integrity.internal.v(eVar, iVar, iVar, pVar));
        return iVar.f21802a.s(new in.swiggy.android.mndutils.m(10, this, yVar));
    }
}
