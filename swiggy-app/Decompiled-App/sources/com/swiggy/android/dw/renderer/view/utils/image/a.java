package com.swiggy.android.dw.renderer.view.utils.image;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends in.swiggy.android.widget.instamart.grid.di.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f25832a;

    public a(String str) {
        str.getClass();
        this.f25832a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && Intrinsics.e(this.f25832a, ((a) obj).f25832a);
    }

    public final int hashCode() {
        return this.f25832a.hashCode();
    }

    public final String toString() {
        return w.D("Color(color=", this.f25832a, ")");
    }
}
