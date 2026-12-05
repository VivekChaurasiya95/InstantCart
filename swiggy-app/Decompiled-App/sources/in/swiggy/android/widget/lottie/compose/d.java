package in.swiggy.android.widget.lottie.compose;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class d implements in.swiggy.android.widget.compose.kit.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f74759a;

    public d(String str) {
        str.getClass();
        this.f74759a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && Intrinsics.e(this.f74759a, ((d) obj).f74759a);
    }

    public final int hashCode() {
        return this.f74759a.hashCode();
    }

    public final String toString() {
        return w.D("CardTap(itemId=", this.f74759a, ")");
    }
}
