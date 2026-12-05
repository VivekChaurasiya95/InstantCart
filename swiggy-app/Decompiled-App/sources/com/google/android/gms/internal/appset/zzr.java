package com.google.android.gms.internal.appset;

import android.content.Context;
import com.google.android.gms.appset.a;
import com.google.android.gms.appset.b;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.d;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.c;

/* JADX INFO: loaded from: classes.dex */
public final class zzr implements a {
    private final a zza;
    private final a zzb;

    public zzr(Context context) {
        this.zza = new zzp(context, d.b);
        this.zzb = zzl.zzc(context);
    }

    public static Task zza(zzr zzrVar, Task task) {
        if (!task.r() && !task.p()) {
            Exception excM = task.m();
            if (excM instanceof ApiException) {
                int i2 = ((ApiException) excM).f20577a.f20591a;
                if (i2 == 43001 || i2 == 43002 || i2 == 43003 || i2 == 17) {
                    return zzrVar.zzb.getAppSetIdInfo();
                }
                if (i2 == 43000) {
                    return com.bumptech.glide.d.I(new Exception("Failed to get app set ID due to an internal error. Please try again later."));
                }
                if (i2 == 15) {
                    return com.bumptech.glide.d.I(new Exception("The operation to get app set ID timed out. Please try again later."));
                }
            }
        }
        return task;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.google.android.gms.internal.appset.zzq] */
    @Override // com.google.android.gms.appset.a
    public final Task<b> getAppSetIdInfo() {
        return this.zza.getAppSetIdInfo().k(new c() { // from class: com.google.android.gms.internal.appset.zzq
            @Override // com.google.android.gms.tasks.c
            public final Object then(Task task) {
                return zzr.zza(this.zza, task);
            }
        });
    }
}
