package com.swiggy.android.dw.renderer.compose;

import androidx.compose.ui.layout.c0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f25503a;
    public final c0 b;

    public g(String str, c0 c0Var) {
        c0Var.getClass();
        this.f25503a = str;
        this.b = c0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.f25503a, gVar.f25503a) && Intrinsics.e(this.b, gVar.b);
    }

    public final int hashCode() {
        String str = this.f25503a;
        return this.b.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        return "ViewAnchorEvent(widgetId=" + this.f25503a + ", anchorCoordinates=" + this.b + ")";
    }
}
