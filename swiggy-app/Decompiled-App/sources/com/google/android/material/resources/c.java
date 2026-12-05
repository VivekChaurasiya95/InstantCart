package com.google.android.material.resources;

import android.graphics.Typeface;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends in.swiggy.android.feature.logout.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.widget.instamart.grid.di.a f22266g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ e f22267h;

    public c(e eVar, in.swiggy.android.widget.instamart.grid.di.a aVar) {
        this.f22267h = eVar;
        this.f22266g = aVar;
    }

    @Override // in.swiggy.android.feature.logout.a
    public final void O(int i2) {
        this.f22267h.f22281m = true;
        this.f22266g.u(i2);
    }

    @Override // in.swiggy.android.feature.logout.a
    public final void P(Typeface typeface) {
        e eVar = this.f22267h;
        Typeface typefaceCreate = Typeface.create(typeface, eVar.f22272d);
        eVar.n = typefaceCreate;
        eVar.f22281m = true;
        this.f22266g.v(typefaceCreate, false);
    }
}
