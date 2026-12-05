package com.google.android.gms.maps.model;

import com.google.android.gms.common.internal.c0;
import defpackage.w;

/* JADX INFO: loaded from: classes4.dex */
public final class CustomCap extends Cap {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f21214d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f21215e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomCap(b bVar, float f2) {
        super(3, bVar, Float.valueOf(f2));
        c0.j(bVar, "bitmapDescriptor must not be null");
        if (f2 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            com.google.gson.internal.c.t("refWidth must be positive");
            throw null;
        }
        this.f21214d = bVar;
        this.f21215e = f2;
    }

    @Override // com.google.android.gms.maps.model.Cap
    public final String toString() {
        return androidx.activity.a.h(this.f21215e, "]", w.v("[CustomCap: bitmapDescriptor=", String.valueOf(this.f21214d), " refWidth="));
    }
}
