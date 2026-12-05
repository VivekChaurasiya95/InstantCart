package com.google.android.gms.ads.admanager;

import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.ads.g;
import com.google.android.gms.ads.internal.client.b2;
import com.google.android.gms.ads.internal.client.j0;
import com.google.android.gms.ads.internal.client.zzfw;
import com.google.android.gms.ads.j;
import com.google.android.gms.ads.w;
import com.google.android.gms.ads.x;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends j {
    public g[] getAdSizes() {
        return (g[]) this.f20226a.f20067i;
    }

    public e getAppEventListener() {
        return (e) this.f20226a.f20068j;
    }

    @NonNull
    public w getVideoController() {
        return (w) this.f20226a.f20063e;
    }

    public x getVideoOptions() {
        return (x) this.f20226a.f20070l;
    }

    public void setAdSizes(@NonNull g... gVarArr) {
        if (gVarArr == null || gVarArr.length <= 0) {
            com.google.gson.internal.c.t("The supported ad sizes must contain at least one valid ad size.");
        } else {
            this.f20226a.h(gVarArr);
        }
    }

    public void setAppEventListener(e eVar) {
        this.f20226a.i(eVar);
    }

    public void setManualImpressionsEnabled(boolean z) {
        b2 b2Var = this.f20226a;
        b2Var.b = z;
        try {
            j0 j0Var = (j0) b2Var.f20069k;
            if (j0Var != null) {
                j0Var.A0(z);
            }
        } catch (RemoteException e2) {
            com.google.android.gms.ads.internal.util.client.e.g("#007 Could not call remote method.", e2);
        }
    }

    public void setVideoOptions(@NonNull x xVar) {
        b2 b2Var = this.f20226a;
        b2Var.f20070l = xVar;
        try {
            j0 j0Var = (j0) b2Var.f20069k;
            if (j0Var != null) {
                j0Var.e0(xVar == null ? null : new zzfw(xVar));
            }
        } catch (RemoteException e2) {
            com.google.android.gms.ads.internal.util.client.e.g("#007 Could not call remote method.", e2);
        }
    }
}
