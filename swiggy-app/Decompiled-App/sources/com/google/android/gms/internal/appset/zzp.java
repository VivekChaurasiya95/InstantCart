package com.google.android.gms.internal.appset;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.appset.a;
import com.google.android.gms.appset.b;
import com.google.android.gms.appset.c;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.e;
import com.google.android.gms.common.api.h;
import com.google.android.gms.common.api.i;
import com.google.android.gms.common.api.internal.s;
import com.google.android.gms.common.api.internal.w;
import com.google.android.gms.common.api.internal.x;
import com.google.android.gms.common.api.j;
import com.google.android.gms.common.api.k;
import com.google.android.gms.common.d;
import com.google.android.gms.tasks.Task;

/* JADX INFO: loaded from: classes.dex */
public final class zzp extends k implements a {
    private static final h zza;
    private static final com.google.android.gms.common.api.a zzb;
    private static final i zzc;
    private final Context zzd;
    private final d zze;

    static {
        h hVar = new h();
        zza = hVar;
        zzn zznVar = new zzn();
        zzb = zznVar;
        zzc = new i("AppSet.API", zznVar, hVar);
    }

    public zzp(Context context, d dVar) {
        super(context, null, zzc, e.d1, j.f20687c);
        this.zzd = context;
        this.zze = dVar;
    }

    @Override // com.google.android.gms.appset.a
    public final Task<b> getAppSetIdInfo() {
        if (this.zze.c(this.zzd, 212800000) != 0) {
            return com.bumptech.glide.d.I(new ApiException(new Status(17, null, null, null)));
        }
        w wVarBuilder = x.builder();
        wVarBuilder.f20673c = new Feature[]{c.f20326a};
        wVarBuilder.f20672a = new s() { // from class: com.google.android.gms.internal.appset.zzm
            @Override // com.google.android.gms.common.api.internal.s
            public final void accept(Object obj, Object obj2) throws RemoteException {
                ((zzg) ((zzd) obj).getService()).zzc(new com.google.android.gms.appset.zza(null, null), new zzo(this.zza, (com.google.android.gms.tasks.i) obj2));
            }
        };
        wVarBuilder.b = false;
        wVarBuilder.f20674d = 27601;
        return doRead(wVarBuilder.a());
    }
}
