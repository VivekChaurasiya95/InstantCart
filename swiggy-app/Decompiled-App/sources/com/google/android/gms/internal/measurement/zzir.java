package com.google.android.gms.internal.measurement;

import android.content.Context;
import androidx.camera.camera2.internal.l;
import com.google.android.gms.dynamite.f;
import com.google.common.base.Optional;
import com.google.common.base.j;
import com.google.common.base.n;
import com.google.common.base.q;
import com.google.gson.internal.c;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zzir<T> {
    private static final Object zza = new Object();
    private static volatile zziy zzb = null;
    private static volatile boolean zzc = false;
    private static zzjc zzd;
    private static final AtomicInteger zze;
    private final zziz zzf;
    private final String zzg;
    private Object zzh;
    private volatile int zzi;
    private volatile T zzj;
    private final boolean zzk;
    private volatile boolean zzl;

    static {
        new AtomicReference();
        zzd = new zzjc(new zzjf() { // from class: com.google.android.gms.internal.measurement.zzis
            @Override // com.google.android.gms.internal.measurement.zzjf
            public final boolean zza() {
                return zzir.zzd();
            }
        });
        zze = new AtomicInteger();
    }

    private zzir(zziz zzizVar, String str, T t, boolean z) {
        this.zzi = -1;
        String str2 = zzizVar.zza;
        if (str2 == null && zzizVar.zzb == null) {
            c.t("Must pass a valid SharedPreferences file name or ContentProvider URI");
            throw null;
        }
        if (str2 != null && zzizVar.zzb != null) {
            c.t("Must pass one of SharedPreferences file name or ContentProvider URI");
            throw null;
        }
        this.zzf = zzizVar;
        this.zzg = str;
        this.zzh = t;
        this.zzk = z;
        this.zzl = false;
    }

    private final T zzb(zziy zziyVar) {
        zzif zzifVarZza;
        Object objZza;
        if (this.zzf.zzb == null) {
            zzifVarZza = zzja.zza(zziyVar.zza(), this.zzf.zza, new Runnable() { // from class: com.google.android.gms.internal.measurement.zziq
                @Override // java.lang.Runnable
                public final void run() {
                    zzir.zzc();
                }
            });
        } else if (zzip.zza(zziyVar.zza(), this.zzf.zzb)) {
            zzifVarZza = this.zzf.zzg ? zzic.zza(zziyVar.zza().getContentResolver(), zzio.zza(zzio.zza(zziyVar.zza(), this.zzf.zzb.getLastPathSegment())), new Runnable() { // from class: com.google.android.gms.internal.measurement.zziq
                @Override // java.lang.Runnable
                public final void run() {
                    zzir.zzc();
                }
            }) : zzic.zza(zziyVar.zza().getContentResolver(), this.zzf.zzb, new Runnable() { // from class: com.google.android.gms.internal.measurement.zziq
                @Override // java.lang.Runnable
                public final void run() {
                    zzir.zzc();
                }
            });
        } else {
            zzifVarZza = null;
        }
        if (zzifVarZza == null || (objZza = zzifVarZza.zza(zzb())) == null) {
            return null;
        }
        return zza(objZza);
    }

    public static void zzc() {
        zze.incrementAndGet();
    }

    public static /* synthetic */ boolean zzd() {
        return true;
    }

    private final T zze() {
        return (T) this.zzh;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x007c A[Catch: all -> 0x004e, TryCatch #0 {all -> 0x004e, blocks: (B:8:0x001c, B:10:0x0020, B:12:0x0029, B:14:0x0039, B:20:0x0055, B:22:0x0060, B:35:0x0080, B:38:0x0088, B:39:0x008d, B:40:0x0091, B:25:0x0067, B:34:0x007c, B:28:0x006e, B:31:0x0075, B:41:0x0095), top: B:47:0x001c }] */
    public final T zza() {
        T tZzb;
        if (!this.zzk) {
            f.R(zzd.zza(this.zzg), "Attempt to access PhenotypeFlag not via codegen. All new PhenotypeFlags must be accessed through codegen APIs. If you believe you are seeing this error by mistake, you can add your flag to the exemption list located at //java/com/google/android/libraries/phenotype/client/lockdown/flags.textproto. Send the addition CL to ph-reviews@. See go/phenotype-android-codegen for information about generated code. See go/ph-lockdown for more information about this error.");
        }
        int i2 = zze.get();
        if (this.zzi < i2) {
            synchronized (this) {
                try {
                    if (this.zzi < i2) {
                        zziy zziyVar = zzb;
                        Optional optionalA = Optional.a();
                        String strZza = null;
                        if (zziyVar != null) {
                            optionalA = (Optional) zziyVar.zzb().get();
                            if (optionalA.c()) {
                                zzil zzilVar = (zzil) optionalA.b();
                                zziz zzizVar = this.zzf;
                                strZza = zzilVar.zza(zzizVar.zzb, zzizVar.zza, zzizVar.zzd, this.zzg);
                            }
                        }
                        f.R(zziyVar != null, "Must call PhenotypeFlagInitializer.maybeInit() first");
                        if (this.zzf.zzf) {
                            tZzb = zza(zziyVar);
                            if (tZzb == null && (tZzb = zzb(zziyVar)) == null) {
                                tZzb = zze();
                            }
                        } else {
                            tZzb = zzb(zziyVar);
                            if (tZzb == null && (tZzb = zza(zziyVar)) == null) {
                                tZzb = zze();
                            }
                        }
                        if (optionalA.c()) {
                            tZzb = strZza == null ? zze() : zza((Object) strZza);
                        }
                        this.zzj = tZzb;
                        this.zzi = i2;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.zzj;
    }

    public abstract T zza(Object obj);

    public final String zzb() {
        return zza(this.zzf.zzd);
    }

    public static void zzb(final Context context) {
        if (zzb != null || context == null) {
            return;
        }
        Object obj = zza;
        synchronized (obj) {
            try {
                if (zzb == null) {
                    synchronized (obj) {
                        try {
                            zziy zziyVar = zzb;
                            Context applicationContext = context.getApplicationContext();
                            if (applicationContext != null) {
                                context = applicationContext;
                            }
                            if (zziyVar == null || zziyVar.zza() != context) {
                                if (zziyVar != null) {
                                    zzic.zzc();
                                    zzja.zza();
                                    zzik.zza();
                                }
                                zzb = new zzhz(context, n.d(new q() { // from class: com.google.android.gms.internal.measurement.zzit
                                    @Override // java.util.function.Supplier
                                    public final Object get() {
                                        return zzin.zza.zza(context);
                                    }
                                }));
                                zze.incrementAndGet();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static /* synthetic */ zzir zza(zziz zzizVar, String str, Boolean bool, boolean z) {
        return new zziu(zzizVar, str, bool, true);
    }

    public static /* synthetic */ zzir zza(zziz zzizVar, String str, Double d2, boolean z) {
        return new zzix(zzizVar, str, d2, true);
    }

    public static /* synthetic */ zzir zza(zziz zzizVar, String str, Long l2, boolean z) {
        return new zziv(zzizVar, str, l2, true);
    }

    public static /* synthetic */ zzir zza(zziz zzizVar, String str, String str2, boolean z) {
        return new zziw(zzizVar, str, str2, true);
    }

    private final T zza(zziy zziyVar) {
        j jVar;
        zziz zzizVar = this.zzf;
        if (!zzizVar.zze && ((jVar = zzizVar.zzh) == null || ((Boolean) jVar.apply(zziyVar.zza())).booleanValue())) {
            zzik zzikVarZza = zzik.zza(zziyVar.zza());
            zziz zzizVar2 = this.zzf;
            Object objZza = zzikVarZza.zza(zzizVar2.zze ? null : zza(zzizVar2.zzc));
            if (objZza != null) {
                return zza(objZza);
            }
        }
        return null;
    }

    private final String zza(String str) {
        return (str == null || !str.isEmpty()) ? l.o(str, this.zzg) : this.zzg;
    }
}
