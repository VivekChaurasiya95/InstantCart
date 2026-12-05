package in.swiggy.android.imCart.listeners;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f52377c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f52378d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f52379e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f52380f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f52381g;

    public e(String str, String str2, int i2, String str3, String str4) {
        androidx.compose.ui.unit.a.D(str, str2, str3, str4);
        this.f52377c = str;
        this.f52378d = str2;
        this.f52379e = i2;
        this.f52380f = str3;
        this.f52381g = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.f52377c, eVar.f52377c) && Intrinsics.e(this.f52378d, eVar.f52378d) && this.f52379e == eVar.f52379e && Intrinsics.e(this.f52380f, eVar.f52380f) && Intrinsics.e(this.f52381g, eVar.f52381g);
    }

    public final int hashCode() {
        return this.f52381g.hashCode() + w.b(androidx.camera.camera2.internal.l.b(this.f52379e, w.b(this.f52377c.hashCode() * 31, 31, this.f52378d), 31), 31, this.f52380f);
    }

    public final String toString() {
        StringBuilder sbW = w.w("PassConfig(productId=", this.f52377c, ", variantId=", this.f52378d, ", remainingQuantity=");
        androidx.compose.ui.unit.a.x(sbW, this.f52379e, ", title=", this.f52380f, ", description=");
        return androidx.camera.camera2.internal.l.v(sbW, this.f52381g, ")");
    }
}
