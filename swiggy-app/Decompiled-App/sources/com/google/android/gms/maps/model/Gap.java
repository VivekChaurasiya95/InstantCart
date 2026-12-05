package com.google.android.gms.maps.model;

/* JADX INFO: loaded from: classes4.dex */
public final class Gap extends PatternItem {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f21221c;

    public Gap(float f2) {
        super(2, Float.valueOf(Math.max(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)));
        this.f21221c = Math.max(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
    }

    @Override // com.google.android.gms.maps.model.PatternItem
    public final String toString() {
        return androidx.activity.a.h(this.f21221c, "]", new StringBuilder("[Gap: length="));
    }
}
