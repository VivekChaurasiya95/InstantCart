package com.google.android.gms.common.api.internal;

import androidx.annotation.NonNull;
import com.google.android.gms.common.Feature;

/* JADX INFO: loaded from: classes.dex */
public abstract class x {
    private final Feature[] zaa;
    private final boolean zab;
    private final int zac;

    public x(Feature[] featureArr, boolean z, int i2) {
        this.zaa = featureArr;
        boolean z2 = false;
        if (featureArr != null && z) {
            z2 = true;
        }
        this.zab = z2;
        this.zac = i2;
    }

    @NonNull
    public static <A extends com.google.android.gms.common.api.b, ResultT> w builder() {
        w wVar = new w();
        wVar.b = true;
        wVar.f20674d = 0;
        return wVar;
    }

    public abstract void doExecute(com.google.android.gms.common.api.b bVar, com.google.android.gms.tasks.i iVar);

    public boolean shouldAutoResolveMissingFeatures() {
        return this.zab;
    }

    public final Feature[] zaa() {
        return this.zaa;
    }

    public final int zab() {
        return this.zac;
    }
}
