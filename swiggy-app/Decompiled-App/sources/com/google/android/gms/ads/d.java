package com.google.android.gms.ads;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.g0;
import com.google.android.gms.ads.internal.client.g2;
import com.google.android.gms.ads.internal.client.h2;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.internal.ads.zzbph;

/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f20021a;
    public final g0 b;

    public d(Context context, String str) {
        c0.j(context, "context cannot be null");
        com.google.android.gms.ads.internal.client.r rVar = com.google.android.gms.ads.internal.client.u.f20132e.b;
        zzbph zzbphVar = new zzbph();
        rVar.getClass();
        g0 g0Var = (g0) new com.google.android.gms.ads.internal.client.l(rVar, context, str, zzbphVar).d(context, false);
        this.f20021a = context;
        this.b = g0Var;
    }

    public final e a() {
        Context context = this.f20021a;
        try {
            return new e(context, this.b.zze());
        } catch (RemoteException e2) {
            com.google.android.gms.ads.internal.util.client.e.d("Failed to build AdLoader.", e2);
            return new e(context, new g2(new h2()));
        }
    }
}
