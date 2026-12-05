package com.google.android.gms.internal.auth;

import com.google.android.gms.auth.api.proxy.ProxyRequest;
import com.google.android.gms.common.api.internal.f0;
import com.google.android.gms.common.api.n;
import com.google.android.gms.common.api.q;
import com.google.android.gms.common.internal.c0;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbt {
    public final q getSpatulaHeader(n nVar) {
        c0.i(nVar);
        return ((f0) nVar).b.doWrite(new zzbs(this, nVar));
    }

    public final q performProxyRequest(n nVar, ProxyRequest proxyRequest) {
        c0.i(nVar);
        c0.i(proxyRequest);
        return ((f0) nVar).b.doWrite(new zzbq(this, nVar, proxyRequest));
    }
}
