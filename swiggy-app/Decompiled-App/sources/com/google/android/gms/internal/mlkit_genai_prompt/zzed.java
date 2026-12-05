package com.google.android.gms.internal.mlkit_genai_prompt;

import android.os.RemoteException;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class zzed extends zzfh implements zzcy {
    private zzed(zzcr zzcrVar, zzcz zzczVar, zzdj zzdjVar) {
        super(zzcrVar, zzczVar, zzdjVar);
    }

    public static zzed zzf(zzeg zzegVar) {
        return new zzed(zzegVar.zza(), zzegVar.zzb(), zzegVar.zzc());
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzfh
    public final /* synthetic */ zzas zzd(Object obj, zzbm zzbmVar) throws RemoteException {
        return ((zzav) obj).zzd(zzbmVar);
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzfh
    public final /* synthetic */ zzas zze(Object obj, Object obj2, zzgo zzgoVar) throws RemoteException {
        zzav zzavVar = (zzav) obj;
        zzea zzeaVar = (zzea) obj2;
        zzad zzadVarZza = zzae.zza();
        int iZzo = zzeaVar.zzo() - 1;
        if (iZzo == 0) {
            zzadVarZza.zzc("cortana_type_block_attention");
            zzadVarZza.zzj(zzeaVar.zzm());
            zzadVarZza.zzm(zzeaVar.zzg());
        } else if (iZzo == 1) {
            zzadVarZza.zzc("cortana_type_prefix_caching");
            zzadVarZza.zzj(zzeaVar.zzm());
        } else if (iZzo == 2) {
            zzadVarZza.zzc("cortana_type_inference_with_session_state_caching");
        } else {
            if (iZzo != 3) {
                kotlinx.io.a.y("Unsupported Cortana type in CortanaRequest: ".concat(zzdz.zza(zzeaVar.zzo())));
                return null;
            }
            zzadVarZza.zzc("cortana_type_inference_with_prefix_caching");
        }
        zzadVarZza.zza(new zzdx(zzeaVar, this.zzb));
        zzadVarZza.zzd(zzki.zzl());
        zzadVarZza.zzl(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        zzadVarZza.zzn(zzeaVar.zzh());
        zzadVarZza.zzk(zzeaVar.zzf());
        zzadVarZza.zze(zzeaVar.zzb());
        zzadVarZza.zzh(0);
        zzadVarZza.zzg(0);
        zzadVarZza.zzf(0);
        zzadVarZza.zzb(zzki.zzl());
        zzadVarZza.zzi(1);
        zzae zzaeVarZzo = zzadVarZza.zzo();
        zzas zzasVarZze = zzavVar.zze(zzaeVarZzo, new zzec(this, zzeaVar, zzgoVar));
        try {
            zzaeVarZzo.zzb();
            return zzasVarZze;
        } catch (IOException unused) {
            zzasVarZze.zzd();
            zzgoVar.zza(14);
            return zzasVarZze;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzfh
    public final /* bridge */ /* synthetic */ Object zzg(zzak zzakVar) throws RemoteException {
        return zzakVar.zzj(this.zza.zzf());
    }
}
