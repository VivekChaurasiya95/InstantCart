package com.google.android.gms.internal.p001authapiphone;

import android.app.Activity;
import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.e;
import com.google.android.gms.common.api.h;
import com.google.android.gms.common.api.i;
import com.google.android.gms.common.api.internal.s;
import com.google.android.gms.common.api.internal.w;
import com.google.android.gms.common.api.internal.x;
import com.google.android.gms.common.api.j;
import com.google.android.gms.common.api.k;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.tasks.Task;

/* JADX INFO: loaded from: classes4.dex */
public final class zzr extends k {
    private static final h zza;
    private static final a zzb;
    private static final i zzc;

    static {
        h hVar = new h();
        zza = hVar;
        zzn zznVar = new zzn();
        zzb = zznVar;
        zzc = new i("SmsCodeAutofill.API", zznVar, hVar);
    }

    public zzr(Activity activity) {
        super(activity, activity, zzc, e.d1, j.f20687c);
    }

    public final Task<Integer> checkPermissionState() {
        w wVarBuilder = x.builder();
        wVarBuilder.f20673c = new Feature[]{zzac.zza};
        wVarBuilder.f20672a = new s() { // from class: com.google.android.gms.internal.auth-api-phone.zzk
            @Override // com.google.android.gms.common.api.internal.s
            public final void accept(Object obj, Object obj2) throws RemoteException {
                ((zzh) ((zzw) obj).getService()).zzc(new zzp(this.zza, (com.google.android.gms.tasks.i) obj2));
            }
        };
        wVarBuilder.f20674d = 1564;
        return doRead(wVarBuilder.a());
    }

    public final Task<Boolean> hasOngoingSmsRequest(final String str) {
        c0.i(str);
        c0.b(!str.isEmpty(), "The package name cannot be empty.");
        w wVarBuilder = x.builder();
        wVarBuilder.f20673c = new Feature[]{zzac.zza};
        wVarBuilder.f20672a = new s() { // from class: com.google.android.gms.internal.auth-api-phone.zzl
            @Override // com.google.android.gms.common.api.internal.s
            public final void accept(Object obj, Object obj2) throws RemoteException {
                ((zzh) ((zzw) obj).getService()).zzd(str, new zzq(this.zza, (com.google.android.gms.tasks.i) obj2));
            }
        };
        wVarBuilder.f20674d = 1565;
        return doRead(wVarBuilder.a());
    }

    public final Task<Void> startSmsCodeRetriever() {
        w wVarBuilder = x.builder();
        wVarBuilder.f20673c = new Feature[]{zzac.zza};
        wVarBuilder.f20672a = new s() { // from class: com.google.android.gms.internal.auth-api-phone.zzm
            @Override // com.google.android.gms.common.api.internal.s
            public final void accept(Object obj, Object obj2) throws RemoteException {
                ((zzh) ((zzw) obj).getService()).zze(new zzo(this.zza, (com.google.android.gms.tasks.i) obj2));
            }
        };
        wVarBuilder.f20674d = 1563;
        return doWrite(wVarBuilder.a());
    }

    public zzr(Context context) {
        super(context, null, zzc, e.d1, j.f20687c);
    }
}
