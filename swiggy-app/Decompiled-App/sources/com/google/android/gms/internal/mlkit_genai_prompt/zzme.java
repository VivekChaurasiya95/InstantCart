package com.google.android.gms.internal.mlkit_genai_prompt;

import androidx.camera.camera2.internal.l;
import com.google.common.util.concurrent.j;
import defpackage.w;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes4.dex */
abstract class zzme extends zzmh implements Runnable {
    public static final /* synthetic */ int zzc = 0;
    j zza;
    Object zzb;

    public zzme(j jVar, Object obj) {
        jVar.getClass();
        this.zza = jVar;
        this.zzb = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        j jVar = this.zza;
        Object obj = this.zzb;
        if ((isCancelled() | (jVar == null)) || (obj == null)) {
            return;
        }
        this.zza = null;
        if (jVar.isCancelled()) {
            zzm(jVar);
            return;
        }
        try {
            try {
                Object objZza = zza(obj, zzmp.zzh(jVar));
                this.zzb = null;
                zzb(objZza);
            } catch (Throwable th) {
                try {
                    zzng.zza(th);
                    zzl(th);
                } finally {
                    this.zzb = null;
                }
            }
        } catch (Error e2) {
            zzl(e2);
        } catch (CancellationException unused) {
            cancel(false);
        } catch (ExecutionException e3) {
            zzl(e3.getCause());
        } catch (Exception e4) {
            zzl(e4);
        }
    }

    public abstract Object zza(Object obj, Object obj2) throws Exception;

    public abstract void zzb(Object obj);

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzlv
    public final String zzc() {
        j jVar = this.zza;
        Object obj = this.zzb;
        String strZzc = super.zzc();
        String strD = jVar != null ? w.D("inputFuture=[", jVar.toString(), "], ") : "";
        if (obj != null) {
            return l.p(strD, "function=[", obj.toString(), "]");
        }
        if (strZzc != null) {
            return strD.concat(strZzc);
        }
        return null;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzlv
    public final void zzd() {
        zzi(this.zza);
        this.zza = null;
        this.zzb = null;
    }
}
