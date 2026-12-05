package com.google.android.gms.internal.time;

import android.os.Build;
import dalvik.system.VMStack;

/* JADX INFO: loaded from: classes4.dex */
public final class zzfv extends zzfp {
    private static final boolean zza = zza.zza();
    private static final boolean zzb;
    private static final zzfo zzc;

    final class zza {
        public static boolean zza() {
            return zzfv.zzt();
        }
    }

    static {
        String str = Build.FINGERPRINT;
        boolean z = true;
        if (str != null && !"robolectric".equals(str)) {
            z = false;
        }
        zzb = z;
        zzc = new zzfo() { // from class: com.google.android.gms.internal.time.zzfv.1
            @Override // com.google.android.gms.internal.time.zzfo
            public zzdh zza(Class<?> cls, int i2) {
                return zzdh.zza;
            }

            @Override // com.google.android.gms.internal.time.zzfo
            public String zzb(Class<? extends zzcs<?>> cls) {
                StackTraceElement stackTraceElementZza;
                if (zzfv.zza) {
                    try {
                        if (cls.equals(zzfv.zzp())) {
                            return VMStack.getStackClass2().getName();
                        }
                    } catch (Throwable unused) {
                    }
                }
                if (!zzfv.zzb || (stackTraceElementZza = zzhe.zza(cls, 1)) == null) {
                    return null;
                }
                return stackTraceElementZza.getClassName();
            }
        };
    }

    public static Class<?> zzp() {
        return VMStack.getStackClass2();
    }

    public static String zzq() {
        try {
            return VMStack.getStackClass2().getName();
        } catch (Throwable unused) {
            return null;
        }
    }

    public static boolean zzt() {
        try {
            Class.forName("dalvik.system.VMStack").getMethod("getStackClass2", null);
            return zza.class.getName().equals(zzq());
        } catch (Throwable unused) {
            return false;
        }
    }

    @Override // com.google.android.gms.internal.time.zzfp
    public zzep zze(String str) {
        return zzga.zze(str);
    }

    @Override // com.google.android.gms.internal.time.zzfp
    public zzfo zzh() {
        return zzc;
    }

    @Override // com.google.android.gms.internal.time.zzfp
    public zzgg zzj() {
        return zzgb.zzb();
    }

    @Override // com.google.android.gms.internal.time.zzfp
    public String zzm() {
        return "platform: Android";
    }
}
