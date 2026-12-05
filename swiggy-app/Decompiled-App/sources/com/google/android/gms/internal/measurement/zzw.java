package com.google.android.gms.internal.measurement;

import com.google.gson.internal.c;
import com.newrelic.agent.android.agentdata.HexAttribute;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class zzw extends zzal {
    private zzaa zzk;

    public zzw(zzaa zzaaVar) {
        super("internal.registerCallback");
        this.zzk = zzaaVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzal
    public final zzaq zza(zzh zzhVar, List<zzaq> list) {
        zzg.zza(this.zza, 3, list);
        String strZzf = zzhVar.zza(list.get(0)).zzf();
        zzaq zzaqVarZza = zzhVar.zza(list.get(1));
        if (!(zzaqVarZza instanceof zzar)) {
            c.t("Invalid callback type");
            return null;
        }
        zzaq zzaqVarZza2 = zzhVar.zza(list.get(2));
        if (!(zzaqVarZza2 instanceof zzap)) {
            c.t("Invalid callback params");
            return null;
        }
        zzap zzapVar = (zzap) zzaqVarZza2;
        if (!zzapVar.zzc("type")) {
            c.t("Undefined rule type");
            return null;
        }
        this.zzk.zza(strZzf, zzapVar.zzc(HexAttribute.HEX_ATTR_THREAD_PRI) ? zzg.zzb(zzapVar.zza(HexAttribute.HEX_ATTR_THREAD_PRI).zze().doubleValue()) : 1000, (zzar) zzaqVarZza, zzapVar.zza("type").zzf());
        return zzaq.zzc;
    }
}
