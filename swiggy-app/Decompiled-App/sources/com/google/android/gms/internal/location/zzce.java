package com.google.android.gms.internal.location;

import android.app.Activity;
import android.content.Context;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.e;
import com.google.android.gms.common.api.internal.s;
import com.google.android.gms.common.api.internal.w;
import com.google.android.gms.common.api.internal.x;
import com.google.android.gms.common.api.j;
import com.google.android.gms.common.api.k;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.location.LocationSettingsRequest;
import com.google.android.gms.location.f;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.i;

/* JADX INFO: loaded from: classes4.dex */
public final class zzce extends k implements f {
    public static final /* synthetic */ int zza = 0;

    public zzce(@NonNull Activity activity) {
        super(activity, activity, zzbp.zzb, e.d1, j.f20687c);
    }

    @Override // com.google.android.gms.location.f
    public final Task<com.google.android.gms.location.e> checkLocationSettings(final LocationSettingsRequest locationSettingsRequest) {
        w wVarBuilder = x.builder();
        wVarBuilder.f20672a = new s() { // from class: com.google.android.gms.internal.location.zzcd
            @Override // com.google.android.gms.common.api.internal.s
            public final void accept(Object obj, Object obj2) throws RemoteException {
                LocationSettingsRequest locationSettingsRequest2 = locationSettingsRequest;
                zzda zzdaVar = (zzda) obj;
                i iVar = (i) obj2;
                c0.b(locationSettingsRequest2 != null, "locationSettingsRequest can't be null");
                ((zzo) zzdaVar.getService()).zzh(locationSettingsRequest2, new zzcq(iVar), null);
            }
        };
        wVarBuilder.f20674d = 2426;
        return doRead(wVarBuilder.a());
    }

    public zzce(@NonNull Context context) {
        super(context, null, zzbp.zzb, e.d1, j.f20687c);
    }
}
