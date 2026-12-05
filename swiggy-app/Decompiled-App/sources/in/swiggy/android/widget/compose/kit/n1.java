package in.swiggy.android.widget.compose.kit;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class n1 extends a2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f69937a;

    public n1(String str) {
        str.getClass();
        this.f69937a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof n1) && Intrinsics.e(this.f69937a, ((n1) obj).f69937a);
    }

    public final int hashCode() {
        return this.f69937a.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("Navigate(deeplink=", this.f69937a, ")");
    }
}
