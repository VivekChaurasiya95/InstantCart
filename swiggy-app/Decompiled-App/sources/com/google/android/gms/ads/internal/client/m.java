package com.google.android.gms.ads.internal.client;

import android.os.IBinder;
import android.os.IInterface;
import com.google.android.gms.internal.measurement.zzor;
import com.google.android.gms.internal.measurement.zzow;
import com.google.android.gms.internal.measurement.zzpd;
import com.google.android.gms.internal.measurement.zzqa;
import com.google.android.gms.internal.measurement.zzqm;
import com.google.android.gms.internal.measurement.zzqn;
import com.google.android.gms.internal.measurement.zzrf;
import com.google.android.gms.internal.measurement.zzrl;
import com.google.android.gms.internal.measurement.zzrr;
import com.google.mlkit.genai.common.GenAiException;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class m implements com.google.android.gms.ads.internal.util.client.f, com.google.android.gms.ads.mediation.customevent.c, com.google.android.gms.measurement.internal.z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20111a;

    public /* synthetic */ m(int i2) {
        this.f20111a = i2;
    }

    @Override // com.google.android.gms.measurement.internal.z
    public Object zza() {
        switch (this.f20111a) {
            case 4:
                return Boolean.valueOf(zzrl.zzd());
            case 5:
                return Boolean.valueOf(zzrl.zzf());
            case 6:
                return Integer.valueOf((int) zzow.zzac());
            case 7:
                return Boolean.valueOf(zzrr.zzb());
            case 8:
                return Boolean.valueOf(zzqn.zzb());
            case 9:
                return Boolean.valueOf(zzqn.zzc());
            case 10:
                return Integer.valueOf((int) zzow.zzag());
            case 11:
                return Integer.valueOf((int) zzow.zzah());
            case 12:
                return Boolean.valueOf(zzqm.zza());
            case 13:
                return Boolean.valueOf(zzor.zza());
            case 14:
                return Integer.valueOf((int) zzow.zzak());
            case 15:
                return Integer.valueOf((int) zzow.zzk());
            case 16:
                return Long.valueOf(zzow.zzb());
            case 17:
                return Long.valueOf(zzow.zzab());
            case 18:
                return Long.valueOf(zzow.zzp());
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return Long.valueOf(zzow.zzv());
            case 20:
                return Long.valueOf(zzow.zzr());
            case 21:
                return Boolean.valueOf(zzqa.zza());
            case 22:
                return Long.valueOf(zzow.zzu());
            case 23:
                return Boolean.valueOf(zzrf.zzf());
            case 24:
                return Boolean.valueOf(zzpd.zzb());
            case 25:
                return Long.valueOf(zzow.zzd());
            case 26:
                return Integer.valueOf((int) zzow.zzc());
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return Long.valueOf(zzow.zzx());
            case 28:
                return zzow.zzay();
            default:
                return zzow.zzaq();
        }
    }

    @Override // com.google.android.gms.ads.internal.util.client.f
    public Object zza(Object obj) {
        IBinder iBinder = (IBinder) obj;
        switch (this.f20111a) {
            case 0:
                if (iBinder == null) {
                    return null;
                }
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdPreloaderCreator");
                return iInterfaceQueryLocalInterface instanceof o0 ? (o0) iInterfaceQueryLocalInterface : new o0(iBinder);
            default:
                if (iBinder == null) {
                    return null;
                }
                IInterface iInterfaceQueryLocalInterface2 = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManagerCreator");
                return iInterfaceQueryLocalInterface2 instanceof k0 ? (k0) iInterfaceQueryLocalInterface2 : new k0(iBinder);
        }
    }
}
