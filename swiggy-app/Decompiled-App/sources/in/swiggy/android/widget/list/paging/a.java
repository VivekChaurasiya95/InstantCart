package in.swiggy.android.widget.list.paging;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f74638a;

    public a(String str) {
        str.getClass();
        this.f74638a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && Intrinsics.e(this.f74638a, ((a) obj).f74638a);
    }

    public final int hashCode() {
        return (this.f74638a.hashCode() * 31) - 304668871;
    }

    public final String toString() {
        return defpackage.w.D("RevealAnchorAndTransient(anchorHostSlotId=", this.f74638a, ", transientId=compose-similar-restaurants)");
    }
}
