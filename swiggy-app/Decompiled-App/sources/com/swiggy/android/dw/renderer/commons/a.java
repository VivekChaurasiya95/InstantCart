package com.swiggy.android.dw.renderer.commons;

import androidx.appcompat.widget.a1;
import defpackage.w;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f25463a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f25464c;

    public a(float f2, float f3, float f4) {
        this.f25463a = f2;
        this.b = f3;
        this.f25464c = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Float.compare(this.f25463a, aVar.f25463a) == 0 && Float.compare(this.b, aVar.b) == 0 && Float.compare(this.f25464c, aVar.f25464c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f25464c) + a1.c(this.b, Float.hashCode(this.f25463a) * 31, 31);
    }

    public final String toString() {
        return androidx.activity.a.h(this.f25464c, ")", w.t("DotCircle(centerX=", this.f25463a, ", centerY=", this.b, ", radius="));
    }
}
