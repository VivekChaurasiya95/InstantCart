package com.google.android.gms.internal.location;

import com.google.android.gms.common.api.internal.f0;
import com.google.android.gms.common.api.n;
import com.google.android.gms.common.api.q;
import com.google.android.gms.location.LocationSettingsRequest;

/* JADX INFO: loaded from: classes.dex */
public final class zzcc {
    public final q checkLocationSettings(n nVar, LocationSettingsRequest locationSettingsRequest) {
        return ((f0) nVar).b.doRead(new zzca(this, nVar, locationSettingsRequest, null));
    }
}
