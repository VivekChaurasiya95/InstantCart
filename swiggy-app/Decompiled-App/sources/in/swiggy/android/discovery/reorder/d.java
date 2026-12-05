package in.swiggy.android.discovery.reorder;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f42329a;
    public final String b;

    public d(String str, String str2) {
        str2.getClass();
        this.f42329a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f42329a, dVar.f42329a) && Intrinsics.e(this.b, dVar.b);
    }

    public final int hashCode() {
        String str = this.f42329a;
        return this.b.hashCode() + w.c((str == null ? 0 : str.hashCode()) * 961, 31, false);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.q("LaunchRestaurantMenu(rId=", this.f42329a, ", uuId=null, isSld=false, referrer=", this.b, ")");
    }
}
