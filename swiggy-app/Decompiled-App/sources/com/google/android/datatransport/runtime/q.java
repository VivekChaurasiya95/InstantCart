package com.google.android.datatransport.runtime;

import androidx.compose.ui.node.c1;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class q implements com.google.android.datatransport.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f16763a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.datatransport.c f16764c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.datatransport.e f16765d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final r f16766e;

    public q(j jVar, String str, com.google.android.datatransport.c cVar, com.google.android.datatransport.e eVar, r rVar) {
        this.f16763a = jVar;
        this.b = str;
        this.f16764c = cVar;
        this.f16765d = eVar;
        this.f16766e = rVar;
    }

    public final void a(com.google.android.datatransport.d dVar, com.google.android.datatransport.h hVar) {
        if (dVar == null) {
            com.google.gson.internal.c.s("Null event");
            return;
        }
        com.google.android.datatransport.e eVar = this.f16765d;
        if (eVar == null) {
            com.google.gson.internal.c.s("Null transformer");
            return;
        }
        r rVar = this.f16766e;
        com.google.android.datatransport.runtime.scheduling.a aVar = rVar.f16769c;
        com.google.android.datatransport.a aVar2 = (com.google.android.datatransport.a) dVar;
        com.google.android.datatransport.b bVar = aVar2.f16608c;
        j jVarB = this.f16763a.b(aVar2.b);
        c1 c1Var = new c1();
        c1Var.f7783g = new HashMap();
        c1Var.f7781e = Long.valueOf(rVar.f16768a.e());
        c1Var.f7782f = Long.valueOf(rVar.b.e());
        c1Var.b = this.b;
        c1Var.f7780d = new l(this.f16764c, (byte[]) eVar.apply(aVar2.f16607a));
        c1Var.f7779c = null;
        if (bVar != null) {
            c1Var.f7784h = bVar.a();
        }
        aVar.b.execute(new androidx.work.impl.i(aVar, jVarB, hVar, c1Var.x(), 1));
    }

    public final void b(com.google.android.datatransport.d dVar) {
        a(dVar, new com.facebook.appevents.h(6));
    }
}
