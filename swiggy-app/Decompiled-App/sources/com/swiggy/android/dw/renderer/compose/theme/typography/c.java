package com.swiggy.android.dw.renderer.compose.theme.typography;

import androidx.appcompat.widget.a1;
import androidx.compose.ui.text.font.t;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f25533a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f25534c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final t f25535d;

    public c(double d2, float f2, float f3, t tVar) {
        tVar.getClass();
        this.f25533a = d2;
        this.b = f2;
        this.f25534c = f3;
        this.f25535d = tVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Double.compare(this.f25533a, cVar.f25533a) == 0 && Float.compare(this.b, cVar.b) == 0 && Float.compare(this.f25534c, cVar.f25534c) == 0 && Intrinsics.e(this.f25535d, cVar.f25535d);
    }

    public final int hashCode() {
        return a1.c(this.f25534c, a1.c(this.b, Double.hashCode(this.f25533a) * 31, 31), 31) + this.f25535d.f8460a;
    }

    public final String toString() {
        return "LegacyV2Style(fontMultiplier=" + this.f25533a + ", lineHeightMultiplier=" + this.b + ", characterSpacing=" + this.f25534c + ", fontWeight=" + this.f25535d + ")";
    }
}
