package com.google.android.gms.internal.mlkit_genai_prompt;

import androidx.camera.camera2.internal.l;
import com.google.common.util.concurrent.j;
import defpackage.w;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes4.dex */
abstract class zzlu extends zzmh implements Runnable {
    public static final /* synthetic */ int zzd = 0;
    j zza;
    Class zzb;
    Object zzc;

    public zzlu(j jVar, Class cls, Object obj) {
        this.zza = jVar;
        this.zzb = cls;
        this.zzc = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        Object objZzh;
        j jVar = this.zza;
        Class cls = this.zzb;
        Object obj = this.zzc;
        if (((obj == null) || ((jVar == 0) | (cls == null))) || isCancelled()) {
            return;
        }
        this.zza = null;
        try {
            th = jVar instanceof zznk ? ((zznk) jVar).zzg() : null;
            objZzh = th == null ? zzmp.zzh(jVar) : null;
        } catch (ExecutionException e2) {
            Throwable cause = e2.getCause();
            if (cause == null) {
                cause = new NullPointerException(l.q("Future type ", String.valueOf(jVar.getClass()), " threw ", String.valueOf(e2.getClass()), " without a cause"));
            }
            th = cause;
        } catch (Throwable th) {
            th = th;
        }
        if (th == null) {
            zzk(objZzh);
            return;
        }
        if (!cls.isInstance(th)) {
            zzm(jVar);
            return;
        }
        try {
            Object objZza = zza(obj, th);
            this.zzb = null;
            this.zzc = null;
            zzb(objZza);
        } catch (Throwable th2) {
            try {
                zzng.zza(th2);
                zzl(th2);
            } finally {
                this.zzb = null;
                this.zzc = null;
            }
        }
    }

    public abstract Object zza(Object obj, Throwable th) throws Exception;

    public abstract void zzb(Object obj);

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzlv
    public final String zzc() {
        j jVar = this.zza;
        Class cls = this.zzb;
        Object obj = this.zzc;
        String strZzc = super.zzc();
        String strD = jVar != null ? w.D("inputFuture=[", jVar.toString(), "], ") : "";
        if (cls == null || obj == null) {
            if (strZzc != null) {
                return strD.concat(strZzc);
            }
            return null;
        }
        return strD + "exceptionType=[" + cls.toString() + "], fallback=[" + obj.toString() + "]";
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzlv
    public final void zzd() {
        zzi(this.zza);
        this.zza = null;
        this.zzb = null;
        this.zzc = null;
    }
}
