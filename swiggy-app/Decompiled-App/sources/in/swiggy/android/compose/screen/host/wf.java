package in.swiggy.android.compose.screen.host;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class wf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f35849a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f35850c;

    public wf(String str, float f2, int i2) {
        this.f35849a = i2;
        this.b = str;
        this.f35850c = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wf)) {
            return false;
        }
        wf wfVar = (wf) obj;
        return this.f35849a == wfVar.f35849a && Intrinsics.e(this.b, wfVar.b) && Float.compare(this.f35850c, wfVar.f35850c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f35850c) + defpackage.w.b(Integer.hashCode(this.f35849a) * 31, 31, this.b);
    }

    public final String toString() {
        return androidx.activity.a.h(this.f35850c, ")", androidx.compose.ui.unit.a.n(this.f35849a, "MenuStickyCategoryAnchor(slotIndex=", ", title=", this.b, ", topOffsetDp="));
    }
}
