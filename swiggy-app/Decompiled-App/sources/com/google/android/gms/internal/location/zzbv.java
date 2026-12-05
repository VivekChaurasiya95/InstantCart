package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import androidx.compose.foundation.lazy.staggeredgrid.j;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.e;
import com.google.android.gms.common.api.internal.f0;
import com.google.android.gms.common.api.n;
import com.google.android.gms.common.api.q;
import com.google.android.gms.location.GeofencingRequest;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.i;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class zzbv {
    public static i zza(final e eVar) {
        i iVar = new i();
        iVar.f21802a.addOnCompleteListener(new OnCompleteListener() { // from class: com.google.android.gms.internal.location.zzbq
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                e eVar2 = eVar;
                if (task.r()) {
                    eVar2.setResult(Status.f20586e);
                    return;
                }
                if (task.p()) {
                    eVar2.setFailedResult(Status.f20590i);
                    return;
                }
                Exception excM = task.m();
                if (excM instanceof ApiException) {
                    eVar2.setFailedResult(((ApiException) excM).f20577a);
                } else {
                    eVar2.setFailedResult(Status.f20588g);
                }
            }
        });
        return iVar;
    }

    @Deprecated
    public final q addGeofences(n nVar, List<zzdh> list, PendingIntent pendingIntent) {
        j jVar = new j(8);
        jVar.e(list);
        jVar.N();
        return ((f0) nVar).b.doWrite(new zzbr(this, nVar, jVar.h(), pendingIntent));
    }

    public final q removeGeofences(n nVar, PendingIntent pendingIntent) {
        return ((f0) nVar).b.doWrite(new zzbs(this, nVar, pendingIntent));
    }

    public final q removeGeofences(n nVar, List<String> list) {
        return ((f0) nVar).b.doWrite(new zzbt(this, nVar, list));
    }

    public final q addGeofences(n nVar, GeofencingRequest geofencingRequest, PendingIntent pendingIntent) {
        return ((f0) nVar).b.doWrite(new zzbr(this, nVar, geofencingRequest, pendingIntent));
    }
}
