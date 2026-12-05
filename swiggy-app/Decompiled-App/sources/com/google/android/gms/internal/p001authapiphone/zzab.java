package com.google.android.gms.internal.p001authapiphone;

import android.app.Activity;
import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.auth.api.phone.a;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.internal.s;
import com.google.android.gms.common.api.internal.w;
import com.google.android.gms.common.api.internal.x;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.i;

/* JADX INFO: loaded from: classes4.dex */
public final class zzab extends a {
    public zzab(Activity activity) {
        super(activity);
    }

    public final Task<Void> startSmsRetriever() {
        w wVarBuilder = x.builder();
        wVarBuilder.f20672a = new s() { // from class: com.google.android.gms.internal.auth-api-phone.zzx
            @Override // com.google.android.gms.common.api.internal.s
            public final void accept(Object obj, Object obj2) throws RemoteException {
                ((zzh) ((zzw) obj).getService()).zzg(new zzz(this.zza, (i) obj2));
            }
        };
        wVarBuilder.f20673c = new Feature[]{zzac.zzc};
        wVarBuilder.f20674d = 1567;
        return doWrite(wVarBuilder.a());
    }

    public final Task<Void> startSmsUserConsent(final String str) {
        w wVarBuilder = x.builder();
        wVarBuilder.f20672a = new s() { // from class: com.google.android.gms.internal.auth-api-phone.zzy
            @Override // com.google.android.gms.common.api.internal.s
            public final void accept(Object obj, Object obj2) throws RemoteException {
                ((zzh) ((zzw) obj).getService()).zzh(str, new zzaa(this.zza, (i) obj2));
            }
        };
        wVarBuilder.f20673c = new Feature[]{zzac.zzd};
        wVarBuilder.f20674d = 1568;
        return doWrite(wVarBuilder.a());
    }

    public zzab(Context context) {
        super(context);
    }
}
