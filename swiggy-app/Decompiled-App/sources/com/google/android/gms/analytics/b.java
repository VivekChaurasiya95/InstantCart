package com.google.android.gms.analytics;

import android.content.Context;
import com.google.android.gms.internal.gtm.zzbx;
import com.google.android.gms.internal.gtm.zzfs;
import com.google.android.gms.internal.gtm.zzft;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends androidx.browser.customtabs.d {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static ArrayList f20282k = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f20283g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HashSet f20284h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f20285i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f20286j;

    public b(zzbx zzbxVar) {
        super(zzbxVar);
        this.f20284h = new HashSet();
    }

    public static b o(Context context) {
        return zzbx.zzg(context).zzc();
    }

    public final void n() {
        ((zzbx) this.f899f).zzf().zzc();
    }

    public final e p(int i2) {
        e eVar;
        zzft zzftVar;
        synchronized (this) {
            try {
                eVar = new e((zzbx) this.f899f);
                if (i2 > 0 && (zzftVar = (zzft) new zzfs((zzbx) this.f899f).zza(i2)) != null) {
                    eVar.q(zzftVar);
                }
                eVar.zzW();
            } catch (Throwable th) {
                throw th;
            }
        }
        return eVar;
    }
}
