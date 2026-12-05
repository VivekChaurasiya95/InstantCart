package com.caverock.androidsvg;

/* JADX INFO: loaded from: classes3.dex */
public final class z1 extends in.swiggy.android.widget_item_large_dinersone_restaurant.di.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f15875a = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
    public final /* synthetic */ a2 b;

    public z1(a2 a2Var) {
        this.b = a2Var;
    }

    @Override // in.swiggy.android.widget_item_large_dinersone_restaurant.di.a
    public final void w(String str) {
        this.f15875a = this.b.f15752c.f15864d.measureText(str) + this.f15875a;
    }
}
