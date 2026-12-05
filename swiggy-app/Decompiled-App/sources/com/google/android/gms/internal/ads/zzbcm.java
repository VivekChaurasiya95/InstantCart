package com.google.android.gms.internal.ads;

import android.content.SharedPreferences;
import android.os.Bundle;
import com.google.android.gms.ads.internal.client.v;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class zzbcm {
    private final int zza;
    private final String zzb;
    private final Object zzc;
    private final Object zzd;

    public zzbcm(int i2, String str, Object obj, Object obj2, zzbcl zzbclVar) {
        this.zza = i2;
        this.zzb = str;
        this.zzc = obj;
        this.zzd = obj2;
        v.f20136d.f20137a.zzd(this);
    }

    public static zzbcm zzf(int i2, String str, float f2, float f3) {
        return new zzbcj(1, str, Float.valueOf(f2), Float.valueOf(f3));
    }

    public static zzbcm zzg(int i2, String str, int i3, int i4) {
        return new zzbch(1, str, Integer.valueOf(i3), Integer.valueOf(i4));
    }

    public static zzbcm zzh(int i2, String str, long j2, long j3) {
        return new zzbci(1, str, Long.valueOf(j2), Long.valueOf(j3));
    }

    public static zzbcm zzi(int i2, String str) {
        zzbck zzbckVar = new zzbck(1, "gads:sdk_core_constants:experiment_id", null, null);
        v.f20136d.f20137a.zzc(zzbckVar);
        return zzbckVar;
    }

    public abstract Object zza(JSONObject jSONObject);

    public abstract Object zzb(Bundle bundle);

    public abstract Object zzc(SharedPreferences sharedPreferences);

    public abstract void zzd(SharedPreferences.Editor editor, Object obj);

    public final int zze() {
        return this.zza;
    }

    public final Object zzj() {
        return v.f20136d.f20138c.zzb(this);
    }

    public final Object zzk() {
        return v.f20136d.f20138c.zzf() ? this.zzd : this.zzc;
    }

    public final String zzl() {
        return this.zzb;
    }
}
