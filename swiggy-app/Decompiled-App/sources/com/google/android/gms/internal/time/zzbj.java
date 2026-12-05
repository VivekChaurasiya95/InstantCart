package com.google.android.gms.internal.time;

import android.content.Context;
import com.bumptech.glide.d;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.c;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class zzbj {
    public static final /* synthetic */ int zza = 0;
    private static final zzbj zzb = new zzbj(new Object() { // from class: com.google.android.gms.internal.time.zzbd
    });
    private final Object zzc = new Object();
    private Task zzd;
    private int zze;
    private final zzbd zzf;

    public zzbj(zzbd zzbdVar) {
        Objects.requireNonNull(zzbdVar);
        this.zzf = zzbdVar;
    }

    public static /* synthetic */ Task zza(zzbj zzbjVar, zzao zzaoVar, Task task) {
        if (task.r()) {
            return d.J(new zzbi(zzbjVar, (zzax) task.n(), new zzau(zzhl.zza(), zzcb.zza("ShareableTimeSignalSupplierAdapter"))));
        }
        zzaoVar.zzb();
        synchronized (zzbjVar.zzc) {
            zzbjVar.zzd = null;
            zzbjVar.zze = 0;
        }
        return zzca.zza(task);
    }

    public static zzbj zzc() {
        return zzb;
    }

    public static /* bridge */ /* synthetic */ boolean zze(zzbj zzbjVar) {
        synchronized (zzbjVar.zzc) {
            try {
                int i2 = zzbjVar.zze - 1;
                zzbjVar.zze = i2;
                if (i2 != 0) {
                    return false;
                }
                zzbjVar.zzd = null;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final String toString() {
        String str;
        synchronized (this.zzc) {
            str = "ShareableTimeSignalSupplierManager{shareableSimpleClientInitializerFactory=" + String.valueOf(this.zzf) + ", createShareableTimeSignalSupplierAdapterTask=" + String.valueOf(this.zzd) + ", usageCount=" + this.zze + "}";
        }
        return str;
    }

    public final Task zzb(Context context) {
        synchronized (this.zzc) {
            try {
                Task task = this.zzd;
                if (task != null) {
                    this.zze++;
                    return task.l(zzhl.zza(), new c() { // from class: com.google.android.gms.internal.time.zzbe
                        @Override // com.google.android.gms.tasks.c
                        public final Object then(Task task2) {
                            int i2 = zzbj.zza;
                            return task2.r() ? d.J((zzbi) task2.n()) : zzca.zza(task2);
                        }
                    });
                }
                final zzah zzahVar = new zzah(context.getApplicationContext(), zzah.zza);
                this.zze = 1;
                Task taskL = zzahVar.zzc().l(zzhl.zza(), new c() { // from class: com.google.android.gms.internal.time.zzbf
                    @Override // com.google.android.gms.tasks.c
                    public final Object then(Task task2) {
                        return zzbj.zza(this.zza, zzahVar, task2);
                    }
                });
                this.zzd = taskL;
                return taskL.l(zzhl.zza(), new c() { // from class: com.google.android.gms.internal.time.zzbg
                    @Override // com.google.android.gms.tasks.c
                    public final Object then(Task task2) {
                        int i2 = zzbj.zza;
                        return task2.r() ? d.J((zzbi) task2.n()) : zzca.zza(task2);
                    }
                });
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
