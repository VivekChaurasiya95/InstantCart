package com.caverock.androidsvg;

import android.graphics.Path;

/* JADX INFO: loaded from: classes3.dex */
public final class v1 extends w1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Path f15842d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a2 f15843e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(a2 a2Var, Path path, float f2) {
        super(a2Var, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        this.f15843e = a2Var;
        this.f15842d = path;
    }

    @Override // com.caverock.androidsvg.w1, in.swiggy.android.widget_item_large_dinersone_restaurant.di.a
    public final void w(String str) {
        a2 a2Var = this.f15843e;
        if (a2Var.V()) {
            y1 y1Var = a2Var.f15752c;
            if (y1Var.b) {
                a2Var.f15751a.drawTextOnPath(str, this.f15842d, this.f15845a, this.b, y1Var.f15864d);
            }
            y1 y1Var2 = a2Var.f15752c;
            if (y1Var2.f15863c) {
                a2Var.f15751a.drawTextOnPath(str, this.f15842d, this.f15845a, this.b, y1Var2.f15865e);
            }
        }
        this.f15845a = a2Var.f15752c.f15864d.measureText(str) + this.f15845a;
    }
}
