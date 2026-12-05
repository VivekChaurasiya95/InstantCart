package com.google.android.gms.internal.mlkit_genai_prompt;

import android.content.Context;
import android.os.RemoteException;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.IOException;
import java.util.Optional;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes4.dex */
@Instrumented
public final class zzhw extends zzfh implements zzcy {
    public static final /* synthetic */ int zzd = 0;
    private static final String zze = "zzhw";
    private final Context zzf;
    private final Optional zzg;

    private zzhw(zzcr zzcrVar, zzcz zzczVar, zzdj zzdjVar) {
        super(zzcrVar, zzczVar, zzdjVar);
        this.zzf = zzcrVar.zza();
        this.zzg = Optional.empty();
    }

    public static zzhw zzf(zzhz zzhzVar) {
        return new zzhw(zzhzVar.zza(), zzhzVar.zzb(), zzhzVar.zzc());
    }

    public static /* bridge */ /* synthetic */ void zzv(zzcd zzcdVar) {
        try {
            zzcdVar.zzb();
        } catch (IOException e2) {
            LogInstrumentation.e(zze, "Failed to close all file descriptors", e2);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzfh
    public final /* bridge */ /* synthetic */ zzas zzd(Object obj, zzbm zzbmVar) throws RemoteException {
        zzbh zzbhVar = (zzbh) obj;
        if (zzbhVar.zzd() > 0) {
            return zzbhVar.zzf(zzbmVar);
        }
        LogInstrumentation.w(zze, "Ignoring prepareInferenceEngine because service is older than V2");
        zzbmVar.zzb(3);
        return new zzgn();
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzfh
    public final /* bridge */ /* synthetic */ zzas zze(Object obj, Object obj2, zzgo zzgoVar) throws RemoteException {
        zzbh zzbhVar = (zzbh) obj;
        zzhr zzhrVar = (zzhr) obj2;
        if (!zzhrVar.zzm().stream().anyMatch(new Predicate() { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzhu
            @Override // java.util.function.Predicate
            public final boolean test(Object obj3) {
                ((zzhl) obj3).zzf();
                return false;
            }
        }) || this.zza.zzd() == 12) {
            zzcd zzcdVarZzt = zzhrVar.zzt(this.zzf, this.zzb);
            return zzbhVar.zzg(zzcdVarZzt, new zzhv(this, zzgoVar, zzcdVarZzt));
        }
        LogInstrumentation.w(zze, "Audio input is only supported for LEGION features");
        zzgoVar.zza(3);
        return new zzgn();
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzfh
    public final /* bridge */ /* synthetic */ Object zzg(zzak zzakVar) throws RemoteException {
        this.zzg.isPresent();
        return zzakVar.zzk(this.zza.zzf());
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzfh
    public final /* bridge */ /* synthetic */ zzas zzh(Object obj, boolean z, Object obj2, zzbo zzboVar) throws RemoteException {
        zzhr zzhrVar = (zzhr) obj;
        zzbh zzbhVar = (zzbh) obj2;
        if (zzbhVar.zzd() >= 2) {
            return zzbhVar.zze(zzhrVar.zzt(this.zzf, this.zzb), true, zzboVar);
        }
        LogInstrumentation.w(zze, "Ignoring getTokenInfo because service is older than V3");
        zzboVar.zzb(16);
        return new zzgn();
    }
}
