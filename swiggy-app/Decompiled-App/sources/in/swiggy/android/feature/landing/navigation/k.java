package in.swiggy.android.feature.landing.navigation;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class k extends u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.restaurant.model.a f49279a;
    public final in.swiggy.android.feature.home.b b;

    public k(in.swiggy.android.tejas.feature.restaurant.model.a aVar, in.swiggy.android.feature.home.b bVar) {
        aVar.getClass();
        this.f49279a = aVar;
        this.b = bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof k) {
            k kVar = (k) obj;
            return Intrinsics.e(this.f49279a, kVar.f49279a) && this.b == kVar.b;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f49279a.hashCode() * 31);
    }

    public final String toString() {
        return "InitActionStickyFloatingButton(actionData=" + this.f49279a + ", clickLink=" + this.b + ")";
    }
}
