package com.swiggy.android.dw.renderer.view.utils;

import android.graphics.drawable.Drawable;
import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import com.swiggy.android.dw.schema.properties.r6;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Drawable f25791a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f25792c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f25793d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f25794e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f25795f;

    public a(Drawable drawable, int i2, int i3, float f2, int i4, float f3) {
        drawable.getClass();
        this.f25791a = drawable;
        this.b = i2;
        this.f25792c = i3;
        this.f25793d = f2;
        this.f25794e = i4;
        this.f25795f = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f25791a, aVar.f25791a) && this.b == aVar.b && this.f25792c == aVar.f25792c && Float.compare(this.f25793d, aVar.f25793d) == 0 && this.f25794e == aVar.f25794e && Float.compare(this.f25795f, aVar.f25795f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f25795f) + l.b(this.f25794e, a1.c(this.f25793d, l.b(this.f25792c, l.b(this.b, this.f25791a.hashCode() * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        return "AppliedImageSpan(drawable=" + this.f25791a + ", start=" + this.b + ", end=" + this.f25792c + ", height=" + this.f25793d + ", verticalAlignment=" + r6.a(this.f25794e) + ", verticalOffset=" + this.f25795f + ")";
    }
}
