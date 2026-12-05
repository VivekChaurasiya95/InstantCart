package com.google.android.gms.internal.location;

import android.location.Location;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.c;
import com.google.android.gms.tasks.i;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class zzbi implements c {
    public final /* synthetic */ i zza;

    @Override // com.google.android.gms.tasks.c
    public final Object then(Task task) {
        i iVar = this.zza;
        com.google.android.gms.common.api.i iVar2 = zzbp.zzb;
        if (task.r()) {
            iVar.d((Location) task.n());
            return null;
        }
        Exception excM = task.m();
        excM.getClass();
        iVar.c(excM);
        return null;
    }
}
