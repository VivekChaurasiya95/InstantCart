package com.google.android.gms.maps.model;

/* JADX INFO: loaded from: classes4.dex */
public final class Dash extends PatternItem {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f21216c;

    public Dash(float f2) {
        super(0, Float.valueOf(Math.max(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)));
        this.f21216c = Math.max(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
    }

    @Override // com.google.android.gms.maps.model.PatternItem
    public final String toString() {
        return androidx.activity.a.h(this.f21216c, "]", new StringBuilder("[Dash: length="));
    }
}
