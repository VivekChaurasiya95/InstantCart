package com.google.android.gms.internal.mlkit_genai_prompt;

import com.google.common.util.concurrent.j;
import com.newrelic.agent.android.agentdata.HexAttribute;
import com.payu.threeDS2.constants.LoggingConstants;
import defpackage.w;
import in.swiggy.android.tejas.feature.listing.v;
import java.lang.reflect.Field;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes4.dex */
abstract class zzlw<V> extends zznk implements j {
    private static final zza zza;
    static final Object zze = new Object();
    static final zzmy zzf = new zzmy(zzlv.class);
    static final boolean zzg;
    volatile zzlv.zzd listenersField;
    volatile Object valueField;
    volatile zze waitersField;

    abstract class zza {
        public /* synthetic */ zza(zzma zzmaVar) {
        }

        public abstract zzlv.zzd zza(zzlw zzlwVar, zzlv.zzd zzdVar);

        public abstract zze zzb(zzlw zzlwVar, zze zzeVar);

        public abstract void zzc(zze zzeVar, zze zzeVar2);

        public abstract void zzd(zze zzeVar, Thread thread);

        public abstract boolean zze(zzlw zzlwVar, zzlv.zzd zzdVar, zzlv.zzd zzdVar2);

        public abstract boolean zzf(zzlw zzlwVar, Object obj, Object obj2);

        public abstract boolean zzg(zzlw zzlwVar, zze zzeVar, zze zzeVar2);
    }

    final class zzb extends zza {
        private static final AtomicReferenceFieldUpdater<zze, Thread> zza = AtomicReferenceFieldUpdater.newUpdater(zze.class, Thread.class, HexAttribute.HEX_ATTR_THREAD);
        private static final AtomicReferenceFieldUpdater<zze, zze> zzb = AtomicReferenceFieldUpdater.newUpdater(zze.class, zze.class, "next");
        private static final AtomicReferenceFieldUpdater<? super zzlw<?>, zze> zzc = AtomicReferenceFieldUpdater.newUpdater(zzlw.class, zze.class, "waitersField");
        private static final AtomicReferenceFieldUpdater<? super zzlw<?>, zzlv.zzd> zzd = AtomicReferenceFieldUpdater.newUpdater(zzlw.class, zzlv.zzd.class, "listenersField");
        private static final AtomicReferenceFieldUpdater<? super zzlw<?>, Object> zze = AtomicReferenceFieldUpdater.newUpdater(zzlw.class, Object.class, "valueField");

        public /* synthetic */ zzb(zzma zzmaVar) {
            super(null);
        }

        @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzlw.zza
        public final zzlv.zzd zza(zzlw zzlwVar, zzlv.zzd zzdVar) {
            return zzd.getAndSet(zzlwVar, zzdVar);
        }

        @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzlw.zza
        public final zze zzb(zzlw zzlwVar, zze zzeVar) {
            return zzc.getAndSet(zzlwVar, zzeVar);
        }

        @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzlw.zza
        public final void zzc(zze zzeVar, zze zzeVar2) {
            zzb.lazySet(zzeVar, zzeVar2);
        }

        @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzlw.zza
        public final void zzd(zze zzeVar, Thread thread) {
            zza.lazySet(zzeVar, thread);
        }

        @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzlw.zza
        public final boolean zze(zzlw zzlwVar, zzlv.zzd zzdVar, zzlv.zzd zzdVar2) {
            return zzlx.zza(zzd, zzlwVar, zzdVar, zzdVar2);
        }

        @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzlw.zza
        public final boolean zzf(zzlw zzlwVar, Object obj, Object obj2) {
            return zzlx.zza(zze, zzlwVar, obj, obj2);
        }

        @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzlw.zza
        public final boolean zzg(zzlw zzlwVar, zze zzeVar, zze zzeVar2) {
            return zzlx.zza(zzc, zzlwVar, zzeVar, zzeVar2);
        }

        private zzb() {
            throw null;
        }
    }

    final class zzc extends zza {
        public /* synthetic */ zzc(zzma zzmaVar) {
            super(null);
        }

        @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzlw.zza
        public final zzlv.zzd zza(zzlw zzlwVar, zzlv.zzd zzdVar) {
            zzlv.zzd zzdVar2;
            synchronized (zzlwVar) {
                try {
                    zzdVar2 = zzlwVar.listenersField;
                    if (zzdVar2 != zzdVar) {
                        zzlwVar.listenersField = zzdVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return zzdVar2;
        }

        @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzlw.zza
        public final zze zzb(zzlw zzlwVar, zze zzeVar) {
            zze zzeVar2;
            synchronized (zzlwVar) {
                try {
                    zzeVar2 = zzlwVar.waitersField;
                    if (zzeVar2 != zzeVar) {
                        zzlwVar.waitersField = zzeVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return zzeVar2;
        }

        @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzlw.zza
        public final void zzc(zze zzeVar, zze zzeVar2) {
            zzeVar.next = zzeVar2;
        }

        @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzlw.zza
        public final void zzd(zze zzeVar, Thread thread) {
            zzeVar.thread = thread;
        }

        @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzlw.zza
        public final boolean zze(zzlw zzlwVar, zzlv.zzd zzdVar, zzlv.zzd zzdVar2) {
            synchronized (zzlwVar) {
                try {
                    if (zzlwVar.listenersField != zzdVar) {
                        return false;
                    }
                    zzlwVar.listenersField = zzdVar2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzlw.zza
        public final boolean zzf(zzlw zzlwVar, Object obj, Object obj2) {
            synchronized (zzlwVar) {
                try {
                    if (zzlwVar.valueField != obj) {
                        return false;
                    }
                    zzlwVar.valueField = obj2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzlw.zza
        public final boolean zzg(zzlw zzlwVar, zze zzeVar, zze zzeVar2) {
            synchronized (zzlwVar) {
                try {
                    if (zzlwVar.waitersField != zzeVar) {
                        return false;
                    }
                    zzlwVar.waitersField = zzeVar2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        private zzc() {
            throw null;
        }
    }

    final class zzd extends zza {
        static final Unsafe zza;
        static final long zzb;
        static final long zzc;
        static final long zzd;
        static final long zze;
        static final long zzf;
        public static final /* synthetic */ int zzg = 0;

        static {
            Unsafe unsafe;
            try {
                try {
                    unsafe = Unsafe.getUnsafe();
                } catch (SecurityException unused) {
                    unsafe = (Unsafe) AccessController.doPrivileged(new PrivilegedExceptionAction() { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzlz
                        @Override // java.security.PrivilegedExceptionAction
                        public final Object run() throws IllegalAccessException {
                            int i2 = zzlw.zzd.zzg;
                            for (Field field : Unsafe.class.getDeclaredFields()) {
                                field.setAccessible(true);
                                Object obj = field.get(null);
                                if (Unsafe.class.isInstance(obj)) {
                                    return (Unsafe) Unsafe.class.cast(obj);
                                }
                            }
                            throw new NoSuchFieldError("the Unsafe");
                        }
                    });
                }
                try {
                    zzc = unsafe.objectFieldOffset(zzlw.class.getDeclaredField("waitersField"));
                    zzb = unsafe.objectFieldOffset(zzlw.class.getDeclaredField("listenersField"));
                    zzd = unsafe.objectFieldOffset(zzlw.class.getDeclaredField("valueField"));
                    zze = unsafe.objectFieldOffset(zze.class.getDeclaredField(HexAttribute.HEX_ATTR_THREAD));
                    zzf = unsafe.objectFieldOffset(zze.class.getDeclaredField("next"));
                    zza = unsafe;
                } catch (NoSuchFieldException e2) {
                    kotlinx.io.a.n(e2);
                }
            } catch (PrivilegedActionException e3) {
                retrofit2.b.c("Could not initialize intrinsics", e3.getCause());
            }
        }

        public /* synthetic */ zzd(zzma zzmaVar) {
            super(null);
        }

        @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzlw.zza
        public final zzlv.zzd zza(zzlw zzlwVar, zzlv.zzd zzdVar) {
            zzlv.zzd zzdVar2;
            do {
                zzdVar2 = zzlwVar.listenersField;
                if (zzdVar == zzdVar2) {
                    break;
                }
            } while (!zze(zzlwVar, zzdVar2, zzdVar));
            return zzdVar2;
        }

        @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzlw.zza
        public final zze zzb(zzlw zzlwVar, zze zzeVar) {
            zze zzeVar2;
            do {
                zzeVar2 = zzlwVar.waitersField;
                if (zzeVar == zzeVar2) {
                    break;
                }
            } while (!zzg(zzlwVar, zzeVar2, zzeVar));
            return zzeVar2;
        }

        @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzlw.zza
        public final void zzc(zze zzeVar, zze zzeVar2) {
            zza.putObject(zzeVar, zzf, zzeVar2);
        }

        @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzlw.zza
        public final void zzd(zze zzeVar, Thread thread) {
            zza.putObject(zzeVar, zze, thread);
        }

        @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzlw.zza
        public final boolean zze(zzlw zzlwVar, zzlv.zzd zzdVar, zzlv.zzd zzdVar2) {
            return zzly.zza(zza, zzlwVar, zzb, zzdVar, zzdVar2);
        }

        @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzlw.zza
        public final boolean zzf(zzlw zzlwVar, Object obj, Object obj2) {
            return zzly.zza(zza, zzlwVar, zzd, obj, obj2);
        }

        @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzlw.zza
        public final boolean zzg(zzlw zzlwVar, zze zzeVar, zze zzeVar2) {
            return zzly.zza(zza, zzlwVar, zzc, zzeVar, zzeVar2);
        }

        private zzd() {
            throw null;
        }
    }

    static {
        boolean z;
        Throwable th;
        Throwable th2;
        zza zzcVar;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT));
        } catch (SecurityException unused) {
            z = false;
        }
        zzg = z;
        String property = System.getProperty("java.runtime.name", "");
        zzma zzmaVar = null;
        if (property == null || property.contains(LoggingConstants.THREE_DS_ANDROID)) {
            try {
                zzcVar = new zzd(zzmaVar);
            } catch (Error | Exception e2) {
                try {
                    zzcVar = new zzb(zzmaVar);
                    th = null;
                    th2 = e2;
                } catch (Error | Exception e3) {
                    th = e3;
                    th2 = e2;
                    zzcVar = new zzc(zzmaVar);
                }
            }
        } else {
            try {
                zzcVar = new zzb(zzmaVar);
            } catch (NoClassDefFoundError unused2) {
                zzcVar = new zzc(zzmaVar);
            }
        }
        th = null;
        th2 = null;
        zza = zzcVar;
        if (th != null) {
            zzmy zzmyVar = zzf;
            Logger loggerZza = zzmyVar.zza();
            Level level = Level.SEVERE;
            loggerZza.logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            zzmyVar.zza().logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "AtomicReferenceFieldUpdaterAtomicHelper is broken!", th);
        }
    }

    private final void zzL(zze zzeVar) {
        zzeVar.thread = null;
        while (true) {
            zze zzeVar2 = this.waitersField;
            if (zzeVar2 != zze.zza) {
                zze zzeVar3 = null;
                while (zzeVar2 != null) {
                    zze zzeVar4 = zzeVar2.next;
                    if (zzeVar2.thread != null) {
                        zzeVar3 = zzeVar2;
                    } else if (zzeVar3 != null) {
                        zzeVar3.next = zzeVar4;
                        if (zzeVar3.thread == null) {
                        }
                    } else if (!zza.zzg(this, zzeVar2, zzeVar4)) {
                    }
                    zzeVar2 = zzeVar4;
                }
                return;
            }
            return;
        }
    }

    public static /* synthetic */ void zzr(zze zzeVar, Thread thread) {
        zza.zzd(zzeVar, thread);
    }

    public static boolean zzu(zzlw zzlwVar, Object obj, Object obj2) {
        return zza.zzf(zzlwVar, obj, obj2);
    }

    public abstract /* synthetic */ void addListener(Runnable runnable, Executor executor);

    public final zzlv.zzd zzo(zzlv.zzd zzdVar) {
        return zza.zza(this, zzdVar);
    }

    public final Object zzp() throws ExecutionException, InterruptedException {
        Object obj;
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj2 = this.valueField;
        if ((obj2 != null) && zzlv.zzj(obj2)) {
            return zzlv.zzf(obj2);
        }
        zze zzeVar = this.waitersField;
        if (zzeVar != zze.zza) {
            zze zzeVar2 = new zze();
            do {
                zza zzaVar = zza;
                zzaVar.zzc(zzeVar2, zzeVar);
                if (zzaVar.zzg(this, zzeVar, zzeVar2)) {
                    do {
                        LockSupport.park(this);
                        if (Thread.interrupted()) {
                            zzL(zzeVar2);
                            throw new InterruptedException();
                        }
                        obj = this.valueField;
                    } while (!((obj != null) & zzlv.zzj(obj)));
                    return zzlv.zzf(obj);
                }
                zzeVar = this.waitersField;
            } while (zzeVar != zze.zza);
        }
        Object obj3 = this.valueField;
        Objects.requireNonNull(obj3);
        return zzlv.zzf(obj3);
    }

    public final Object zzq(long j2, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j2);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.valueField;
        boolean z = true;
        if ((obj != null) && zzlv.zzj(obj)) {
            return zzlv.zzf(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            zze zzeVar = this.waitersField;
            if (zzeVar != zze.zza) {
                zze zzeVar2 = new zze();
                while (true) {
                    zza zzaVar = zza;
                    zzaVar.zzc(zzeVar2, zzeVar);
                    if (zzaVar.zzg(this, zzeVar, zzeVar2)) {
                        do {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                zzL(zzeVar2);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.valueField;
                            if ((obj2 != null) && zzlv.zzj(obj2)) {
                                return zzlv.zzf(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        zzL(zzeVar2);
                        break;
                    }
                    zzeVar = this.waitersField;
                    if (zzeVar == zze.zza) {
                    }
                }
            }
            Object obj3 = this.valueField;
            Objects.requireNonNull(obj3);
            return zzlv.zzf(obj3);
        }
        while (nanos > 0) {
            Object obj4 = this.valueField;
            if ((obj4 != null) && zzlv.zzj(obj4)) {
                return zzlv.zzf(obj4);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = jNanoTime - System.nanoTime();
        }
        String string = toString();
        String string2 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string2.toLowerCase(locale);
        String strConcat = "Waited " + j2 + " " + timeUnit.toString().toLowerCase(locale);
        if (nanos + 1000 < 0) {
            String strConcat2 = strConcat.concat(" (plus ");
            long j3 = -nanos;
            long jConvert = timeUnit.convert(j3, TimeUnit.NANOSECONDS);
            long nanos2 = j3 - timeUnit.toNanos(jConvert);
            if (jConvert != 0 && nanos2 <= 1000) {
                z = false;
            }
            if (jConvert > 0) {
                String strConcat3 = strConcat2 + jConvert + " " + lowerCase;
                if (z) {
                    strConcat3 = strConcat3.concat(",");
                }
                strConcat2 = strConcat3.concat(" ");
            }
            if (z) {
                strConcat2 = strConcat2 + nanos2 + " nanoseconds ";
            }
            strConcat = strConcat2.concat("delay)");
        }
        if (isDone()) {
            throw new TimeoutException(strConcat.concat(" but future completed as timeout expired"));
        }
        throw new TimeoutException(w.m(strConcat, " for ", string));
    }

    public final void zzs() {
        for (zze zzeVarZzb = zza.zzb(this, zze.zza); zzeVarZzb != null; zzeVarZzb = zzeVarZzb.next) {
            Thread thread = zzeVarZzb.thread;
            if (thread != null) {
                zzeVarZzb.thread = null;
                LockSupport.unpark(thread);
            }
        }
    }

    public final boolean zzt(zzlv.zzd zzdVar, zzlv.zzd zzdVar2) {
        return zza.zze(this, zzdVar, zzdVar2);
    }

    final class zze {
        static final zze zza = new zze(false);
        volatile zze next;
        volatile Thread thread;

        public zze() {
            zzlw.zzr(this, Thread.currentThread());
        }

        public zze(boolean z) {
        }
    }
}
