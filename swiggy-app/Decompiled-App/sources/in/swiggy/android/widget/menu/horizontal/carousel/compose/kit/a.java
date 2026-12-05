package in.swiggy.android.widget.menu.horizontal.carousel.compose.kit;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements in.swiggy.android.widget.compose.kit.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f75686a;

    public a(String str) {
        str.getClass();
        this.f75686a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && Intrinsics.e(this.f75686a, ((a) obj).f75686a);
    }

    public final int hashCode() {
        return this.f75686a.hashCode();
    }

    public final String toString() {
        return w.D("AddTap(itemId=", this.f75686a, ")");
    }
}
