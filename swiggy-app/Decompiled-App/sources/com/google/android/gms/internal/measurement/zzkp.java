package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.crypto.digests.Blake2xsDigest;

/* JADX INFO: loaded from: classes4.dex */
public class zzkp {
    static final zzkp zza = new zzkp(true);
    private static volatile boolean zzb = false;
    private static volatile zzkp zzc;
    private final Map<zza, zzlc.zzf<?, ?>> zzd;

    public static final class zza {
        private final Object zza;
        private final int zzb;

        public zza(Object obj, int i2) {
            this.zza = obj;
            this.zzb = i2;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof zza)) {
                return false;
            }
            zza zzaVar = (zza) obj;
            return this.zza == zzaVar.zza && this.zzb == zzaVar.zzb;
        }

        public final int hashCode() {
            return (System.identityHashCode(this.zza) * Blake2xsDigest.UNKNOWN_DIGEST_LENGTH) + this.zzb;
        }
    }

    public zzkp() {
        this.zzd = new HashMap();
    }

    public static zzkp zza() {
        zzkp zzkpVar = zzc;
        if (zzkpVar != null) {
            return zzkpVar;
        }
        synchronized (zzkp.class) {
            try {
                zzkp zzkpVar2 = zzc;
                if (zzkpVar2 != null) {
                    return zzkpVar2;
                }
                zzkp zzkpVarZza = zzla.zza(zzkp.class);
                zzc = zzkpVarZza;
                return zzkpVarZza;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private zzkp(boolean z) {
        this.zzd = Collections.EMPTY_MAP;
    }

    public final <ContainingType extends zzml> zzlc.zzf<ContainingType, ?> zza(ContainingType containingtype, int i2) {
        return (zzlc.zzf) this.zzd.get(new zza(containingtype, i2));
    }
}
