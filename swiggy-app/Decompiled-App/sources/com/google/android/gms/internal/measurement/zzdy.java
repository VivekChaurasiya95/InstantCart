package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.dynamic.b;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.android.gms.dynamite.e;
import com.google.android.gms.measurement.internal.u1;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: classes.dex */
@Instrumented
final class zzdy extends zzdv.zzb {
    private final /* synthetic */ String zzc;
    private final /* synthetic */ String zzd;
    private final /* synthetic */ Context zze;
    private final /* synthetic */ Bundle zzf;
    private final /* synthetic */ zzdv zzg;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdy(zzdv zzdvVar, String str, String str2, Context context, Bundle bundle) {
        super(zzdvVar);
        this.zzc = str;
        this.zzd = str2;
        this.zze = context;
        this.zzf = bundle;
        this.zzg = zzdvVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzdv.zzb
    public final void zza() {
        String str;
        String str2;
        String str3;
        try {
            if (this.zzg.zzc(this.zzc, this.zzd)) {
                str3 = this.zzd;
                str2 = this.zzc;
                str = this.zzg.zzc;
            } else {
                str = null;
                str2 = null;
                str3 = null;
            }
            c0.i(this.zze);
            zzdv zzdvVar = this.zzg;
            zzdvVar.zzj = zzdvVar.zza(this.zze, true);
            if (this.zzg.zzj == null) {
                LogInstrumentation.w(this.zzg.zzc, "Failed to connect to measurement client.");
                return;
            }
            int iA = e.a(this.zze, ModuleDescriptor.MODULE_ID);
            int iD = e.d(this.zze, ModuleDescriptor.MODULE_ID, false);
            zzdt zzdtVar = new zzdt(102001L, Math.max(iA, iD), iD < iA, str, str2, str3, this.zzf, u1.a(this.zze));
            zzdk zzdkVar = this.zzg.zzj;
            c0.i(zzdkVar);
            zzdkVar.initialize(new b(this.zze), zzdtVar, this.zza);
        } catch (Exception e2) {
            this.zzg.zza(e2, true, false);
        }
    }
}
