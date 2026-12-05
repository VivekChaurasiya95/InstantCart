package com.google.android.gms.internal.time;

import java.util.logging.Level;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: loaded from: classes4.dex */
public final class zzd extends zzcy implements zzec {
    final /* synthetic */ zze zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzd(zze zzeVar, Level level, boolean z) {
        super(level, false);
        this.zza = zzeVar;
    }

    @Override // com.google.android.gms.internal.time.zzdf
    public final /* synthetic */ zzcs zza() {
        return this.zza;
    }

    public final zzec zzb(@NullableDecl Integer num) {
        zzdq zzdqVar = zze.zza;
        zzhf.zza(zzdqVar, "metadata key");
        zzk(zzdqVar, num);
        return this;
    }
}
