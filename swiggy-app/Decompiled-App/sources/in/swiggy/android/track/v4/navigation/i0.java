package in.swiggy.android.track.v4.navigation;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class i0 extends o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f66873a;

    public i0(String str) {
        str.getClass();
        this.f66873a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i0) && Intrinsics.e(this.f66873a, ((i0) obj).f66873a);
    }

    public final int hashCode() {
        return this.f66873a.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("ShowMapPlaceHolderImage(imageId=", this.f66873a, ")");
    }
}
