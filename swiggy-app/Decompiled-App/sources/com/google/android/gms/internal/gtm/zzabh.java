package com.google.android.gms.internal.gtm;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;

/* JADX INFO: loaded from: classes4.dex */
public final class zzabh extends zzxv implements zzzh {
    private static final zzabh zza;
    private int zzd;
    private int zze;
    private String zzf = ComposeSessionReplayConstants.Masking.MASK_CHARACTER;

    static {
        zzabh zzabhVar = new zzabh();
        zza = zzabhVar;
        zzxv.zzan(zzabh.class, zzabhVar);
    }

    private zzabh() {
    }

    public static zzabh zze() {
        return zza;
    }

    @Override // com.google.android.gms.internal.gtm.zzxv
    public final Object zzb(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        if (i3 == 2) {
            return zzxv.zzak(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", zzabj.zza, "zzf"});
        }
        if (i3 == 3) {
            return new zzabh();
        }
        zzabf zzabfVar = null;
        if (i3 == 4) {
            return new zzabg(zzabfVar);
        }
        if (i3 != 5) {
            return null;
        }
        return zza;
    }
}
