package in.swiggy.android.widget.restaurant.card.compose;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class e1 implements h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f76831a;

    public e1(String str) {
        str.getClass();
        this.f76831a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e1) && Intrinsics.e(this.f76831a, ((e1) obj).f76831a);
    }

    public final int hashCode() {
        return this.f76831a.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("LottieShown(restaurantId=", this.f76831a, ")");
    }
}
