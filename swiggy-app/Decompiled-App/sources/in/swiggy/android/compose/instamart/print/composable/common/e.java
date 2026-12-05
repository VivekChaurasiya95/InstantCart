package in.swiggy.android.compose.instamart.print.composable.common;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class e implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f33542a;

    public e(String str) {
        str.getClass();
        this.f33542a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && Intrinsics.e(this.f33542a, ((e) obj).f33542a);
    }

    public final int hashCode() {
        return this.f33542a.hashCode();
    }

    public final String toString() {
        return w.D("Remote(url=", this.f33542a, ")");
    }
}
