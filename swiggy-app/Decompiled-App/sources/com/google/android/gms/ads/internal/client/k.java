package com.google.android.gms.ads.internal.client;

import android.os.IBinder;
import android.os.IInterface;
import com.google.android.gms.internal.measurement.zzow;
import com.google.android.gms.internal.measurement.zzpj;
import com.google.android.gms.internal.measurement.zzpp;
import com.google.android.gms.internal.measurement.zzpu;
import com.google.android.gms.internal.measurement.zzqa;
import com.google.android.gms.internal.measurement.zzqy;
import com.google.android.gms.internal.measurement.zzrf;
import com.google.android.gms.internal.measurement.zzrl;
import com.google.mlkit.genai.common.GenAiException;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class k implements com.google.android.gms.ads.internal.util.client.f, com.google.android.gms.ads.initialization.a, com.google.android.gms.ads.mediation.customevent.b, com.google.android.gms.ads.rewarded.b, com.google.android.gms.measurement.internal.h, com.google.android.gms.measurement.internal.z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20107a;

    public /* synthetic */ k(int i2) {
        this.f20107a = i2;
    }

    @Override // com.google.android.gms.measurement.internal.h
    public String a(String str, String str2) {
        return null;
    }

    @Override // com.google.android.gms.ads.rewarded.b
    public int getAmount() {
        return 1;
    }

    @Override // com.google.android.gms.ads.rewarded.b
    public String getType() {
        return "";
    }

    @Override // com.google.android.gms.measurement.internal.z
    public Object zza() {
        switch (this.f20107a) {
            case 5:
                return Boolean.valueOf(zzrl.zzg());
            case 6:
                return Boolean.valueOf(zzrl.zzb());
            case 7:
                return Boolean.valueOf(zzpu.zzb());
            case 8:
                return Boolean.valueOf(zzpu.zza());
            case 9:
                return Boolean.valueOf(zzqy.zzb());
            case 10:
                return Boolean.valueOf(zzpp.zzb());
            case 11:
                return Boolean.valueOf(zzpj.zzb());
            case 12:
                return Boolean.valueOf(zzpj.zza());
            case 13:
                return Integer.valueOf((int) zzow.zzaf());
            case 14:
                return Boolean.valueOf(zzqa.zzc());
            case 15:
                return zzow.zzaz();
            case 16:
                return zzow.zzas();
            case 17:
                return Boolean.valueOf(zzqa.zzb());
            case 18:
                return Long.valueOf(zzow.zzs());
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return Long.valueOf(zzow.zzt());
            case 20:
                return Long.valueOf(zzow.zzaa());
            case 21:
                return Long.valueOf(zzow.zzaj());
            case 22:
                return Long.valueOf(zzow.zzg());
            case 23:
                return zzrf.zze();
            case 24:
                return Long.valueOf(zzrf.zzd());
            case 25:
                return Double.valueOf(zzrf.zza());
            case 26:
                return Integer.valueOf((int) zzow.zzl());
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return Long.valueOf(zzow.zzy());
            case 28:
                return Integer.valueOf((int) zzow.zzo());
            default:
                return zzow.zzav();
        }
    }

    @Override // com.google.android.gms.ads.internal.util.client.f
    public Object zza(Object obj) {
        IBinder iBinder = (IBinder) obj;
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdLoaderBuilderCreator");
        return iInterfaceQueryLocalInterface instanceof h0 ? (h0) iInterfaceQueryLocalInterface : new h0(iBinder);
    }
}
