package com.google.android.gms.internal.mlkit_genai_prompt;

import android.content.ComponentName;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteException;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class zzgb extends zzfz {
    final /* synthetic */ zzgd zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zzgb(zzgd zzgdVar, zzgc zzgcVar) {
        super(zzgdVar);
        Objects.requireNonNull(zzgdVar);
        this.zze = zzgdVar;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (!Objects.equals(componentName, zzgd.zzt())) {
            if (Objects.equals(componentName, zzgd.zze)) {
                zzc(zzaj.zzb(iBinder));
                return;
            } else {
                zzd(zzcx.zzb(0, "AiCore service is not connected. Unknown component ".concat(String.valueOf(componentName)), null));
                return;
            }
        }
        try {
            zzam.zzb(iBinder).zzd(new zzga(this));
        } catch (RemoteException | RuntimeException e2) {
            zzd(zzcx.zzb(6, "AiCore service provider communication error.", e2));
        }
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzfz
    public final void zzb() {
        Intent intent = new Intent();
        intent.setComponent(zzgd.zzt());
        zzgd zzgdVar = this.zze;
        try {
            if (zzg(intent)) {
                return;
            }
            zzgdVar.zza.unbindService(this);
            Intent intent2 = new Intent();
            intent2.setComponent(zzgd.zze);
            if (zzg(intent2)) {
                return;
            }
            zzd(zzcx.zzb(601, "AiCore service failed to bind to primary or fallback.", null));
        } catch (SecurityException e2) {
            zzd(zzcx.zzb(601, "AiCore service failed to bind due to SecurityException.", e2));
        }
    }
}
