package com.swiggy.app.core.deviceid.lib.infoproviders;

import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.fingerprintjs.android.fingerprint.c f26535a;

    public h(com.fingerprintjs.android.fingerprint.c cVar) {
        cVar.getClass();
        this.f26535a = cVar;
    }

    public final Object a(kotlin.coroutines.d dVar) {
        return kotlinx.coroutines.n.D(o0.f88175a, new FjsSignalsProvider$getInfo$2(this, null), dVar);
    }
}
