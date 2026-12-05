package in.swiggy.android.imCart.halfcard.flashSale;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f52360a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f52361c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f52362d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f52363e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f52364f;

    public e(int i2, String str, String str2, String str3, String str4, String str5) {
        androidx.compose.ui.unit.a.D(str, str2, str3, str4);
        this.f52360a = str;
        this.b = str2;
        this.f52361c = i2;
        this.f52362d = str3;
        this.f52363e = str4;
        this.f52364f = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.f52360a, eVar.f52360a) && Intrinsics.e(this.b, eVar.b) && this.f52361c == eVar.f52361c && Intrinsics.e(this.f52362d, eVar.f52362d) && Intrinsics.e(this.f52363e, eVar.f52363e) && Intrinsics.e(this.f52364f, eVar.f52364f);
    }

    public final int hashCode() {
        int iB = w.b(w.b(l.b(this.f52361c, w.b(this.f52360a.hashCode() * 31, 31, this.b), 31), 31, this.f52362d), 31, this.f52363e);
        String str = this.f52364f;
        return iB + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sbW = w.w("PassConfig(productId=", this.f52360a, ", variantId=", this.b, ", remainingQuantity=");
        androidx.compose.ui.unit.a.x(sbW, this.f52361c, ", title=", this.f52362d, ", description=");
        return l.w(sbW, this.f52363e, ", screenName=", this.f52364f, ")");
    }
}
