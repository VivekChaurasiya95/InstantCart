package in.swiggy.android.widget.grid.open.item.v4.compose.kit;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class e implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f72635a;

    public e(String str) {
        str.getClass();
        this.f72635a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && Intrinsics.e(this.f72635a, ((e) obj).f72635a);
    }

    public final int hashCode() {
        return this.f72635a.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("EmiTap(cta=", this.f72635a, ")");
    }
}
