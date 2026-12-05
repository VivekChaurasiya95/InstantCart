package in.swiggy.android.widget.restaurant.card.compose;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class e implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f76828a;

    public e(String str) {
        str.getClass();
        this.f76828a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && Intrinsics.e(this.f76828a, ((e) obj).f76828a);
    }

    public final int hashCode() {
        return this.f76828a.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("Close(restaurantId=", this.f76828a, ")");
    }
}
