package com.google.android.gms.analytics;

import android.app.Application;
import android.content.Context;
import com.google.android.gms.internal.gtm.zzbu;
import com.google.android.gms.internal.gtm.zzbx;

/* JADX INFO: loaded from: classes4.dex */
public final class q extends zzbu {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f20320a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f20321c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f20322d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f20323e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e f20324f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(e eVar, zzbx zzbxVar) {
        super(zzbxVar);
        this.f20324f = eVar;
        this.f20321c = -1L;
    }

    public final void d() {
        q qVar = this.f20324f.f20292d;
        if (this.f20321c < 0 && !this.f20320a) {
            zzp().f20284h.remove(qVar);
            return;
        }
        b bVarZzp = zzp();
        bVarZzp.f20284h.add(qVar);
        Context contextZza = ((zzbx) bVarZzp.f899f).zza();
        if (contextZza instanceof Application) {
            Application application = (Application) contextZza;
            if (bVarZzp.f20285i) {
                return;
            }
            application.registerActivityLifecycleCallbacks(new g(bVarZzp, 0));
            bVarZzp.f20285i = true;
        }
    }

    @Override // com.google.android.gms.internal.gtm.zzbu
    public final void zzd() {
    }
}
