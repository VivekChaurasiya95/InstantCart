package com.swiggy.android.dw.renderer.view.utils.image;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends in.swiggy.android.widget.instamart.grid.di.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f25833a;

    public b(String str) {
        str.getClass();
        this.f25833a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && Intrinsics.e(this.f25833a, ((b) obj).f25833a);
    }

    public final int hashCode() {
        return this.f25833a.hashCode();
    }

    public final String toString() {
        return w.D("Network(url=", this.f25833a, ")");
    }
}
