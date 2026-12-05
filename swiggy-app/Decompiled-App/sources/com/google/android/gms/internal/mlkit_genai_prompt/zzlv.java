package com.google.android.gms.internal.mlkit_genai_prompt;

import androidx.appcompat.widget.a1;
import com.google.common.util.concurrent.j;
import defpackage.w;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zzlv<V> extends zzlw<V> {

    final class zza {
        static final zza zza;
        static final zza zzb;
        final boolean zzc;
        final Throwable zzd;

        static {
            if (zzlw.zzg) {
                zzb = null;
                zza = null;
            } else {
                zzb = new zza(false, null);
                zza = new zza(true, null);
            }
        }

        public zza(boolean z, Throwable th) {
            this.zzc = z;
            this.zzd = th;
        }
    }

    final class zzb<V> implements Runnable {
        final zzlv<V> zza;
        final j zzb;

        public zzb(zzlv zzlvVar, j jVar) {
            this.zza = zzlvVar;
            this.zzb = jVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.zza.valueField != this) {
                return;
            }
            if (zzlw.zzu(this.zza, this, zzlv.zza(this.zzb))) {
                zzlv.zzw(this.zza, false);
            }
        }
    }

    final class zzc {
        static final zzc zza = new zzc(new Throwable("Failure occurred while trying to finish a future.") { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzlv.zzc.1
            {
                super("Failure occurred while trying to finish a future.");
            }

            @Override // java.lang.Throwable
            public final Throwable fillInStackTrace() {
                return this;
            }
        });
        final Throwable zzb;

        public zzc(Throwable th) {
            th.getClass();
            this.zzb = th;
        }
    }

    final class zzd {
        static final zzd zza = new zzd();
        zzd next;
        final Runnable zzb;
        final Executor zzc;

        public zzd() {
            this.zzb = null;
            this.zzc = null;
        }

        public zzd(Runnable runnable, Executor executor) {
            this.zzb = runnable;
            this.zzc = executor;
        }
    }

    interface zze<V> extends j {
        @Override // com.google.common.util.concurrent.j
        /* synthetic */ void addListener(Runnable runnable, Executor executor);
    }

    abstract class zzf<V> extends zzlv<V> implements zze<V> {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static Object zza(j jVar) {
        Throwable thZzg;
        if (jVar instanceof zze) {
            Object zzaVar = ((zzlv) jVar).valueField;
            if (zzaVar instanceof zza) {
                zza zzaVar2 = (zza) zzaVar;
                if (zzaVar2.zzc) {
                    Throwable th = zzaVar2.zzd;
                    zzaVar = th != null ? new zza(false, th) : zza.zzb;
                }
            }
            Objects.requireNonNull(zzaVar);
            return zzaVar;
        }
        if ((jVar instanceof zznk) && (thZzg = ((zznk) jVar).zzg()) != null) {
            return new zzc(thZzg);
        }
        boolean zIsCancelled = jVar.isCancelled();
        if ((!zzlw.zzg) && zIsCancelled) {
            zza zzaVar3 = zza.zzb;
            Objects.requireNonNull(zzaVar3);
            return zzaVar3;
        }
        try {
            Object objZzb = zzb(jVar);
            if (zIsCancelled) {
                return new zza(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(jVar))));
            }
            return objZzb == null ? zzlw.zze : objZzb;
        } catch (Error | Exception e2) {
            return new zzc(e2);
        } catch (CancellationException e3) {
            return !zIsCancelled ? new zzc(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: ".concat(String.valueOf(jVar)), e3)) : new zza(false, e3);
        } catch (ExecutionException e4) {
            return zIsCancelled ? new zza(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(jVar)), e4)) : new zzc(e4.getCause());
        }
    }

    private static Object zzb(Future future) throws ExecutionException {
        Object obj;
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

    public static Object zzf(Object obj) throws ExecutionException {
        if (obj instanceof zza) {
            Throwable th = ((zza) obj).zzd;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof zzc) {
            throw new ExecutionException(((zzc) obj).zzb);
        }
        if (obj == zzlw.zze) {
            return null;
        }
        return obj;
    }

    public static boolean zzj(Object obj) {
        return !(obj instanceof zzb);
    }

    private final void zzv(StringBuilder sb) {
        try {
            Object objZzb = zzb(this);
            sb.append("SUCCESS, result=[");
            if (objZzb == null) {
                sb.append("null");
            } else if (objZzb == this) {
                sb.append("this future");
            } else {
                sb.append(objZzb.getClass().getName());
                sb.append("@");
                sb.append(Integer.toHexString(System.identityHashCode(objZzb)));
            }
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (ExecutionException e2) {
            sb.append("FAILURE, cause=[");
            sb.append(e2.getCause());
            sb.append("]");
        } catch (Exception e3) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e3.getClass());
            sb.append(" thrown from get()]");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zzw(zzlv zzlvVar, boolean z) {
        zzd zzdVar = null;
        while (true) {
            zzlvVar.zzs();
            zzlvVar.zzd();
            zzd zzdVar2 = zzdVar;
            zzd zzdVarZzo = zzlvVar.zzo(zzd.zza);
            zzd zzdVar3 = zzdVar2;
            while (zzdVarZzo != null) {
                zzd zzdVar4 = zzdVarZzo.next;
                zzdVarZzo.next = zzdVar3;
                zzdVar3 = zzdVarZzo;
                zzdVarZzo = zzdVar4;
            }
            while (zzdVar3 != null) {
                Runnable runnable = zzdVar3.zzb;
                zzd zzdVar5 = zzdVar3.next;
                Objects.requireNonNull(runnable);
                Runnable runnable2 = runnable;
                if (runnable2 instanceof zzb) {
                    zzb zzbVar = (zzb) runnable2;
                    zzlvVar = zzbVar.zza;
                    if (zzlvVar.valueField == zzbVar && zzlw.zzu(zzlvVar, zzbVar, zza(zzbVar.zzb))) {
                        zzdVar = zzdVar5;
                    }
                } else {
                    Executor executor = zzdVar3.zzc;
                    Objects.requireNonNull(executor);
                    zzx(runnable2, executor);
                }
                zzdVar3 = zzdVar5;
            }
            return;
        }
    }

    private static void zzx(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e2) {
            zzlw.zzf.zza().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", w.n("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e2);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzlw, com.google.common.util.concurrent.j
    public void addListener(Runnable runnable, Executor executor) {
        zzd zzdVar;
        zziw.zzc(runnable, "Runnable was null.");
        zziw.zzc(executor, "Executor was null.");
        if (!isDone() && (zzdVar = this.listenersField) != zzd.zza) {
            zzd zzdVar2 = new zzd(runnable, executor);
            do {
                zzdVar2.next = zzdVar;
                if (zzt(zzdVar, zzdVar2)) {
                    return;
                } else {
                    zzdVar = this.listenersField;
                }
            } while (zzdVar != zzd.zza);
        }
        zzx(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        zza zzaVar;
        Object obj = this.valueField;
        if (!(obj instanceof zzb) && !(obj == null)) {
            return false;
        }
        if (zzlw.zzg) {
            zzaVar = new zza(z, new CancellationException("Future.cancel() was called."));
        } else {
            zzaVar = z ? zza.zza : zza.zzb;
            Objects.requireNonNull(zzaVar);
        }
        boolean z2 = false;
        while (true) {
            if (zzlw.zzu(this, obj, zzaVar)) {
                zzw(this, z);
                if (obj instanceof zzb) {
                    j jVar = ((zzb) obj).zzb;
                    if (jVar instanceof zze) {
                        this = (zzlv) jVar;
                        obj = this.valueField;
                        if (!(obj == null) && !(obj instanceof zzb)) {
                            return true;
                        }
                        z2 = true;
                    } else {
                        jVar.cancel(z);
                    }
                }
                return true;
            }
            obj = this.valueField;
            if (zzj(obj)) {
                return z2;
            }
        }
    }

    @Override // java.util.concurrent.Future
    public Object get() throws ExecutionException, InterruptedException {
        return zzp();
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.valueField instanceof zza;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        Object obj = this.valueField;
        return (obj != null) & zzj(obj);
    }

    public String toString() {
        String strConcat;
        StringBuilder sb = new StringBuilder();
        if (getClass().getName().startsWith("com.google.common.util.concurrent.")) {
            sb.append(getClass().getSimpleName());
        } else {
            sb.append(getClass().getName());
        }
        sb.append('@');
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("[status=");
        if (isCancelled()) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            zzv(sb);
        } else {
            int length = sb.length();
            sb.append("PENDING");
            Object obj = this.valueField;
            if (obj instanceof zzb) {
                sb.append(", setFuture=[");
                j jVar = ((zzb) obj).zzb;
                try {
                    if (jVar == this) {
                        sb.append("this future");
                    } else {
                        sb.append(jVar);
                    }
                } catch (Throwable th) {
                    zzng.zzb(th);
                    sb.append("Exception thrown from implementation: ");
                    sb.append(th.getClass());
                }
                sb.append("]");
            } else {
                try {
                    strConcat = zzix.zza(zzc());
                } catch (Throwable th2) {
                    zzng.zzb(th2);
                    strConcat = "Exception thrown from implementation: ".concat(String.valueOf(th2.getClass()));
                }
                if (strConcat != null) {
                    a1.B(sb, ", info=[", strConcat, "]");
                }
            }
            if (isDone()) {
                sb.delete(length, sb.length());
                zzv(sb);
            }
        }
        sb.append("]");
        return sb.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String zzc() {
        if (this instanceof ScheduledFuture) {
            return w.h(((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS), "remaining delay=[", " ms]");
        }
        return null;
    }

    public void zzd() {
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zznk
    public final Throwable zzg() {
        if (!(this instanceof zze)) {
            return null;
        }
        Object obj = this.valueField;
        if (obj instanceof zzc) {
            return ((zzc) obj).zzb;
        }
        return null;
    }

    public final void zzi(Future future) {
        if ((future != null) && isCancelled()) {
            future.cancel(zzn());
        }
    }

    public boolean zzk(Object obj) {
        if (obj == null) {
            obj = zzlw.zze;
        }
        if (!zzlw.zzu(this, null, obj)) {
            return false;
        }
        zzw(this, false);
        return true;
    }

    public boolean zzl(Throwable th) {
        th.getClass();
        if (!zzlw.zzu(this, null, new zzc(th))) {
            return false;
        }
        zzw(this, false);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0042  */
    public final boolean zzm(j jVar) {
        zzc zzcVar;
        jVar.getClass();
        Object obj = this.valueField;
        if (obj != null) {
            if (obj instanceof zza) {
                jVar.cancel(((zza) obj).zzc);
            }
        } else if (!jVar.isDone()) {
            zzb zzbVar = new zzb(this, jVar);
            if (zzlw.zzu(this, null, zzbVar)) {
                try {
                    jVar.addListener(zzbVar, zzmg.INSTANCE);
                    return true;
                } catch (Throwable th) {
                    try {
                        zzcVar = new zzc(th);
                    } catch (Error | Exception unused) {
                        zzcVar = zzc.zza;
                    }
                    zzlw.zzu(this, zzbVar, zzcVar);
                    return true;
                }
            }
            obj = this.valueField;
            if (obj instanceof zza) {
                jVar.cancel(((zza) obj).zzc);
            }
        } else if (zzlw.zzu(this, null, zza(jVar))) {
            zzw(this, false);
            return true;
        }
        return false;
    }

    public final boolean zzn() {
        Object obj = this.valueField;
        return (obj instanceof zza) && ((zza) obj).zzc;
    }

    @Override // java.util.concurrent.Future
    public Object get(long j2, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return zzq(j2, timeUnit);
    }
}
