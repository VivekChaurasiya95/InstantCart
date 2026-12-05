package com.google.android.gms.internal.time;

import android.app.Activity;
import android.content.Context;
import com.bumptech.glide.d;
import com.google.android.gms.common.api.e;
import com.google.android.gms.common.api.j;
import com.google.android.gms.common.api.k;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.c;

/* JADX INFO: loaded from: classes4.dex */
public final class zzan extends k implements zzay {
    public static final /* synthetic */ int zza = 0;
    private final zzbj zzb;
    private final Object zzc;
    private Task zzd;

    public zzan(Activity activity) {
        super(activity, activity, zzah.zza, e.d1, j.f20687c);
        this.zzc = new Object();
        this.zzb = zzbj.zzc();
    }

    @Override // com.google.android.gms.internal.time.zzay
    public final Task zzc() {
        Task task;
        synchronized (this.zzc) {
            try {
                if (this.zzd == null) {
                    this.zzd = this.zzb.zzb(getApplicationContext()).l(zzhl.zza(), new c() { // from class: com.google.android.gms.internal.time.zzam
                        @Override // com.google.android.gms.tasks.c
                        public final Object then(Task task2) {
                            return task2.r() ? d.J(new zzal((zzbi) task2.n())) : zzca.zza(task2);
                        }
                    });
                }
                task = this.zzd;
            } catch (Throwable th) {
                throw th;
            }
        }
        return task;
    }

    public zzan(Context context) {
        super(context, null, zzah.zza, e.d1, j.f20687c);
        this.zzc = new Object();
        this.zzb = zzbj.zzc();
    }
}
