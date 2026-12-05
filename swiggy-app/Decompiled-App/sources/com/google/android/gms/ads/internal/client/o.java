package com.google.android.gms.ads.internal.client;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.internal.measurement.zzow;
import com.google.android.gms.internal.measurement.zzox;
import com.google.android.gms.internal.measurement.zzpd;
import com.google.android.gms.internal.measurement.zzpi;
import com.google.android.gms.internal.measurement.zzpo;
import com.google.android.gms.internal.measurement.zzrf;
import com.google.android.gms.internal.measurement.zzrl;
import com.google.android.gms.internal.measurement.zzrr;
import com.google.mlkit.genai.common.GenAiException;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class o implements com.google.android.gms.ads.internal.util.client.f, com.google.android.gms.ads.mediation.customevent.d, com.google.android.gms.measurement.internal.z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20114a;

    public /* synthetic */ o(int i2) {
        this.f20114a = i2;
    }

    public static boolean a() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    @Override // com.google.android.gms.measurement.internal.z
    public Object zza() {
        switch (this.f20114a) {
            case 4:
                return Long.valueOf(zzow.zza());
            case 5:
                return Boolean.valueOf(zzrl.zzk());
            case 6:
                return Boolean.valueOf(zzrr.zza());
            case 7:
                return Boolean.valueOf(zzpo.zzb());
            case 8:
                return Boolean.valueOf(zzrl.zzc());
            case 9:
                return Boolean.valueOf(zzox.zzc());
            case 10:
                return Boolean.valueOf(zzox.zzb());
            case 11:
                return Boolean.valueOf(zzpi.zzc());
            case 12:
                return Boolean.valueOf(zzpi.zzb());
            case 13:
                return Integer.valueOf((int) zzow.zzai());
            case 14:
                return Integer.valueOf((int) zzow.zzae());
            case 15:
                return Long.valueOf(zzow.zzz());
            case 16:
                return Long.valueOf(zzow.zzao());
            case 17:
                return Long.valueOf(zzow.zze());
            case 18:
                return Long.valueOf(zzow.zzq());
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return Long.valueOf(zzow.zzan());
            case 20:
                return Integer.valueOf((int) zzow.zzam());
            case 21:
                return Integer.valueOf((int) zzow.zzh());
            case 22:
                return Integer.valueOf((int) zzow.zzm());
            case 23:
                return Long.valueOf(zzrf.zzb());
            case 24:
                return Integer.valueOf((int) zzrf.zzc());
            case 25:
                return Integer.valueOf((int) zzow.zzn());
            case 26:
                return Integer.valueOf((int) zzow.zzj());
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return Integer.valueOf((int) zzow.zzi());
            case 28:
                return Boolean.valueOf(zzpd.zzc());
            default:
                return Long.valueOf(zzow.zzf());
        }
    }

    @Override // com.google.android.gms.ads.internal.util.client.f
    public Object zza(Object obj) {
        IBinder iBinder = (IBinder) obj;
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IMobileAdsSettingManagerCreator");
        return iInterfaceQueryLocalInterface instanceof b1 ? (b1) iInterfaceQueryLocalInterface : new b1(iBinder);
    }
}
