package com.google.android.material.resources;

import android.graphics.Typeface;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends in.swiggy.android.widget.instamart.grid.di.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Typeface f22264a;
    public final a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f22265c;

    public b(a aVar, Typeface typeface) {
        this.f22264a = typeface;
        this.b = aVar;
    }

    @Override // in.swiggy.android.widget.instamart.grid.di.a
    public final void u(int i2) {
        if (this.f22265c) {
            return;
        }
        this.b.i(this.f22264a);
    }

    @Override // in.swiggy.android.widget.instamart.grid.di.a
    public final void v(Typeface typeface, boolean z) {
        if (this.f22265c) {
            return;
        }
        this.b.i(typeface);
    }
}
