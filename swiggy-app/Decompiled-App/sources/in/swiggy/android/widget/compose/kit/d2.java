package in.swiggy.android.widget.compose.kit;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class d2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f69866a;

    public final boolean equals(Object obj) {
        if (obj instanceof d2) {
            return Intrinsics.e(this.f69866a, ((d2) obj).f69866a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f69866a.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("UiSection(value=", this.f69866a, ")");
    }
}
