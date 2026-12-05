package com.caverock.androidsvg;

import android.graphics.Canvas;

/* JADX INFO: loaded from: classes3.dex */
public class w1 extends in.swiggy.android.widget_item_large_dinersone_restaurant.di.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f15845a;
    public float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a2 f15846c;

    public w1(a2 a2Var, float f2, float f3) {
        this.f15846c = a2Var;
        this.f15845a = f2;
        this.b = f3;
    }

    @Override // in.swiggy.android.widget_item_large_dinersone_restaurant.di.a
    public void w(String str) {
        a2 a2Var = this.f15846c;
        Canvas canvas = a2Var.f15751a;
        if (a2Var.V()) {
            y1 y1Var = a2Var.f15752c;
            if (y1Var.b) {
                canvas.drawText(str, this.f15845a, this.b, y1Var.f15864d);
            }
            y1 y1Var2 = a2Var.f15752c;
            if (y1Var2.f15863c) {
                canvas.drawText(str, this.f15845a, this.b, y1Var2.f15865e);
            }
        }
        this.f15845a = a2Var.f15752c.f15864d.measureText(str) + this.f15845a;
    }
}
