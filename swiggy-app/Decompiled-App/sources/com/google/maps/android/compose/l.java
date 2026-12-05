package com.google.maps.android.compose;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class l implements com.google.android.gms.maps.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f23410a;

    public /* synthetic */ l(m mVar) {
        this.f23410a = mVar;
    }

    @Override // com.google.android.gms.maps.f
    public boolean f(com.google.android.gms.maps.model.e eVar) {
        Function1 function1;
        u uVarC = d.c(this.f23410a.f23412e, eVar);
        if (uVarC == null || (function1 = uVarC.f23440d) == null) {
            return false;
        }
        return ((Boolean) function1.invoke(eVar)).booleanValue();
    }
}
