package com.google.android.material.resources;

import android.graphics.Typeface;
import android.text.TextPaint;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends in.swiggy.android.widget.instamart.grid.di.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TextPaint f22268a;
    public final /* synthetic */ in.swiggy.android.widget.instamart.grid.di.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f22269c;

    public d(e eVar, TextPaint textPaint, in.swiggy.android.widget.instamart.grid.di.a aVar) {
        this.f22269c = eVar;
        this.f22268a = textPaint;
        this.b = aVar;
    }

    @Override // in.swiggy.android.widget.instamart.grid.di.a
    public final void u(int i2) {
        this.b.u(i2);
    }

    @Override // in.swiggy.android.widget.instamart.grid.di.a
    public final void v(Typeface typeface, boolean z) {
        this.f22269c.g(this.f22268a, typeface);
        this.b.v(typeface, z);
    }
}
