package com.google.android.gms.internal.consent_sdk;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import com.google.android.ump.a;
import com.google.android.ump.f;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
final class zzn {
    private final Application zza;
    private final zzaq zzb;

    public zzn(Application application, zzaq zzaqVar) {
        this.zza = application;
        this.zzb = zzaqVar;
    }

    public final zzcj zzc(Activity activity, f fVar) throws zzg {
        fVar.getClass();
        com.airbnb.lottie.network.f fVar2 = new com.airbnb.lottie.network.f(this.zza, 11);
        boolean z = true;
        if (!zzcu.zza(true) && !((ArrayList) fVar2.b).contains(zzcm.zza((Context) fVar2.f14457c))) {
            z = false;
        }
        return zzp.zza(new zzp(this, activity, new a(z, fVar2), fVar, null));
    }
}
