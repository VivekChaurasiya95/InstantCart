package in.swiggy.android.compose.screen.host;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class yc implements id {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f35946a;

    public yc(String str) {
        str.getClass();
        this.f35946a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof yc) && Intrinsics.e(this.f35946a, ((yc) obj).f35946a);
    }

    public final int hashCode() {
        return this.f35946a.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("OpenExpiredOffer(restaurantId=", this.f35946a, ")");
    }
}
