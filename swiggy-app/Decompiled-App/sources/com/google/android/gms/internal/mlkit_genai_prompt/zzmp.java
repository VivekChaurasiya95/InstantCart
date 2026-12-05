package com.google.android.gms.internal.mlkit_genai_prompt;

import com.google.common.util.concurrent.j;
import defpackage.e;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes.dex */
public final class zzmp extends zzmr {
    public static j zza(j jVar, Class cls, zzmf zzmfVar, Executor executor) {
        int i2 = zzlu.zzd;
        zzlt zzltVar = new zzlt(jVar, cls, zzmfVar);
        jVar.addListener(zzltVar, zznf.zzc(executor, zzltVar));
        return zzltVar;
    }

    public static j zzb(Throwable th) {
        th.getClass();
        return new zzms(th);
    }

    public static j zzc(Object obj) {
        return obj == null ? zzmt.zza : new zzmt(obj);
    }

    public static j zzd() {
        return zzmt.zza;
    }

    public static j zze(Callable callable, Executor executor) {
        zznj zznjVar = new zznj(callable);
        executor.execute(zznjVar);
        return zznjVar;
    }

    public static j zzf(j jVar, zzip zzipVar, Executor executor) {
        int i2 = zzme.zzc;
        zzmd zzmdVar = new zzmd(jVar, zzipVar);
        jVar.addListener(zzmdVar, zznf.zzc(executor, zzmdVar));
        return zzmdVar;
    }

    public static j zzg(j jVar, zzmf zzmfVar, Executor executor) {
        int i2 = zzme.zzc;
        zzmc zzmcVar = new zzmc(jVar, zzmfVar);
        jVar.addListener(zzmcVar, zznf.zzc(executor, zzmcVar));
        return zzmcVar;
    }

    public static Object zzh(Future future) throws ExecutionException {
        Object obj;
        if (!future.isDone()) {
            e.f(zzix.zzb("Future was expected to be done: %s", future));
            return null;
        }
        boolean z = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    public static void zzi(j jVar, zzmn zzmnVar, Executor executor) {
        jVar.addListener(new zzmo(jVar, zzmnVar), executor);
    }
}
