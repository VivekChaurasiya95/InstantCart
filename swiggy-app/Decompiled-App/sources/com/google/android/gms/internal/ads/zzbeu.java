package com.google.android.gms.internal.ads;

import com.payu.threedsui.constants.UIConstant;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbeu {
    public static final zzbef zza = new zzbef("gads:gma_attestation:click:macro_string", "@click_attok@", 4);
    public static final zzbef zzb = new zzbef("gads:gma_attestation:click:query_param", "attok", 4);
    public static final zzbef zzc = zzbef.zzb("gads:gma_attestation:click:timeout", UIConstant.DOUBLE_CLICK_TIME_INTERVAL);
    public static final zzbef zzd = zzbef.zzd("gads:gma_attestation:click:enable", false);
    public static final zzbef zze = zzbef.zzb("gads:gma_attestation:click:enable_dynamite_version", 213806100);
    public static final zzbef zzf = zzbef.zzd("gads:gma_attestation:click:qualification:enable", true);
    public static final zzbef zzg = zzbef.zzd("gads:gma_attestation:image_hash", false);
    public static final zzbef zzh = zzbef.zzd("gads:gma_attestation:impression:enable", true);
    public static final zzbef zzi;

    static {
        zzbef.zzd("gads:gma_attestation:request:enable_javascript", false);
        zzbef.zzd("gads:gma_attestation:request:enable", true);
        zzi = zzbef.zzd("gads:gma_attestation:click:report_error", true);
    }
}
