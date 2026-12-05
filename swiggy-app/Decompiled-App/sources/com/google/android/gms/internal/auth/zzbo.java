package com.google.android.gms.internal.auth;

import android.app.Activity;
import android.content.Context;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.auth.api.b;
import com.google.android.gms.auth.api.c;
import com.google.android.gms.auth.api.proxy.ProxyRequest;
import com.google.android.gms.auth.api.proxy.ProxyResponse;
import com.google.android.gms.common.api.internal.s;
import com.google.android.gms.common.api.internal.w;
import com.google.android.gms.common.api.internal.x;
import com.google.android.gms.common.api.j;
import com.google.android.gms.common.api.k;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.i;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbo extends k {
    public zzbo(@NonNull Activity activity, c cVar) {
        super(activity, activity, b.f20378a, cVar == null ? c.b : cVar, j.f20687c);
    }

    public final Task<String> getSpatulaHeader() {
        w wVarBuilder = x.builder();
        wVarBuilder.f20672a = new s() { // from class: com.google.android.gms.internal.auth.zzbk
            @Override // com.google.android.gms.common.api.internal.s
            public final void accept(Object obj, Object obj2) throws RemoteException {
                ((zzbh) ((zzbe) obj).getService()).zzd(new zzbn(this.zza, (i) obj2));
            }
        };
        wVarBuilder.f20674d = 1520;
        return doRead(wVarBuilder.a());
    }

    public final Task<ProxyResponse> performProxyRequest(@NonNull final ProxyRequest proxyRequest) {
        w wVarBuilder = x.builder();
        wVarBuilder.f20672a = new s() { // from class: com.google.android.gms.internal.auth.zzbl
            @Override // com.google.android.gms.common.api.internal.s
            public final void accept(Object obj, Object obj2) throws RemoteException {
                zzbo zzboVar = this.zza;
                ProxyRequest proxyRequest2 = proxyRequest;
                ((zzbh) ((zzbe) obj).getService()).zze(new zzbm(zzboVar, (i) obj2), proxyRequest2);
            }
        };
        wVarBuilder.f20674d = 1518;
        return doWrite(wVarBuilder.a());
    }

    public zzbo(@NonNull Context context, c cVar) {
        super(context, null, b.f20378a, cVar == null ? c.b : cVar, j.f20687c);
    }
}
