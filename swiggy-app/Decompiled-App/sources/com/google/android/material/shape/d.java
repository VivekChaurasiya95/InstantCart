package com.google.android.material.shape;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends com.facebook.appevents.f {
    @Override // com.facebook.appevents.f
    public final void u(y yVar, float f2, float f3) {
        yVar.e(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f3 * f2, 180.0f, 90.0f);
        double d2 = f3;
        double d3 = f2;
        yVar.d((float) (Math.sin(Math.toRadians(90.0d)) * d2 * d3), (float) (Math.sin(Math.toRadians(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE)) * d2 * d3));
    }
}
