package com.google.android.gms.internal.mlkit_genai_prompt;

import androidx.concurrent.futures.k;
import com.google.common.util.concurrent.j;
import in.swiggy.android.network.interceptors.v;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class zzgm {
    private final Object zza = new Object();
    private final List zzb = new ArrayList();
    private boolean zzc;

    public static /* synthetic */ Object zzb(zzgm zzgmVar, final j jVar, final zziy zziyVar, final androidx.concurrent.futures.j jVar2) {
        jVar2.a(new Runnable() { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzgi
            @Override // java.lang.Runnable
            public final void run() {
                jVar.cancel(false);
            }
        }, zznf.zzb());
        Runnable runnable = new Runnable() { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzgj
            @Override // java.lang.Runnable
            public final void run() {
                jVar2.d((Throwable) zziyVar.zza());
            }
        };
        synchronized (zzgmVar.zza) {
            try {
                if (zzgmVar.zzc) {
                    runnable.run();
                } else {
                    zzgmVar.zzb.add(runnable);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        zzmp.zzi(jVar, new zzgl(zzgmVar, jVar2, runnable), zznf.zzb());
        return "FailureSignal.propagate";
    }

    public static /* bridge */ /* synthetic */ void zzc(zzgm zzgmVar, Runnable runnable) {
        synchronized (zzgmVar.zza) {
            try {
                if (!zzgmVar.zzb.remove(runnable) && !zzgmVar.zzc) {
                    throw new zziz();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final j zza(final j jVar, final zziy zziyVar) {
        return v.p(new k() { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzgk
            @Override // androidx.concurrent.futures.k
            public final Object attachCompleter(androidx.concurrent.futures.j jVar2) {
                return zzgm.zzb(this.zza, jVar, zziyVar, jVar2);
            }
        });
    }

    public final void zzd() {
        zzki zzkiVarZzk;
        synchronized (this.zza) {
            this.zzc = true;
            List list = this.zzb;
            zzkiVarZzk = zzki.zzk(list);
            list.clear();
        }
        int size = zzkiVarZzk.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((Runnable) zzkiVarZzk.get(i2)).run();
        }
    }
}
