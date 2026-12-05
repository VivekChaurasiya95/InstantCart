package com.google.android.gms.internal.location;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.e;
import com.google.android.gms.common.api.internal.s;
import com.google.android.gms.common.api.internal.w;
import com.google.android.gms.common.api.internal.x;
import com.google.android.gms.common.api.j;
import com.google.android.gms.common.api.k;
import com.google.android.gms.location.GeofencingRequest;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.i;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbz extends k {
    public static final /* synthetic */ int zza = 0;

    public zzbz(@NonNull Activity activity) {
        super(activity, activity, zzbp.zzb, e.d1, j.f20687c);
    }

    public final Task<Void> addGeofences(GeofencingRequest geofencingRequest, final PendingIntent pendingIntent) {
        final GeofencingRequest geofencingRequest2 = new GeofencingRequest(geofencingRequest.b, geofencingRequest.f21101c, getContextAttributionTag(), geofencingRequest.f21100a);
        w wVarBuilder = x.builder();
        wVarBuilder.f20672a = new s() { // from class: com.google.android.gms.internal.location.zzbw
            @Override // com.google.android.gms.common.api.internal.s
            public final void accept(Object obj, Object obj2) throws RemoteException {
                ((zzda) obj).zzq(geofencingRequest2, pendingIntent, (i) obj2);
            }
        };
        wVarBuilder.f20674d = 2424;
        return doWrite(wVarBuilder.a());
    }

    public final Task<Void> removeGeofences(final PendingIntent pendingIntent) {
        w wVarBuilder = x.builder();
        wVarBuilder.f20672a = new s() { // from class: com.google.android.gms.internal.location.zzby
            @Override // com.google.android.gms.common.api.internal.s
            public final void accept(Object obj, Object obj2) throws RemoteException {
                ((zzda) obj).zzx(pendingIntent, (i) obj2);
            }
        };
        wVarBuilder.f20674d = 2425;
        return doWrite(wVarBuilder.a());
    }

    public zzbz(@NonNull Context context) {
        super(context, null, zzbp.zzb, e.d1, j.f20687c);
    }

    public final Task<Void> removeGeofences(final List<String> list) {
        w wVarBuilder = x.builder();
        wVarBuilder.f20672a = new s() { // from class: com.google.android.gms.internal.location.zzbx
            @Override // com.google.android.gms.common.api.internal.s
            public final void accept(Object obj, Object obj2) throws RemoteException {
                ((zzda) obj).zzy(list, (i) obj2);
            }
        };
        wVarBuilder.f20674d = 2425;
        return doWrite(wVarBuilder.a());
    }
}
