package in.swiggy.android.widget.background.layout.compose.kit;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class f implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f69028a;

    public f(String str) {
        str.getClass();
        this.f69028a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && Intrinsics.e(this.f69028a, ((f) obj).f69028a);
    }

    public final int hashCode() {
        return this.f69028a.hashCode();
    }

    public final String toString() {
        return w.D("SolidColor(colorHex=", this.f69028a, ")");
    }
}
