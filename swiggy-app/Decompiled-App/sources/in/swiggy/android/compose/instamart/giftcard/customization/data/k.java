package in.swiggy.android.compose.instamart.giftcard.customization.data;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f33214a;

    public k(String str) {
        str.getClass();
        this.f33214a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof k) && Intrinsics.e(this.f33214a, ((k) obj).f33214a);
    }

    public final int hashCode() {
        return this.f33214a.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("Params(spinId=", this.f33214a, ")");
    }
}
