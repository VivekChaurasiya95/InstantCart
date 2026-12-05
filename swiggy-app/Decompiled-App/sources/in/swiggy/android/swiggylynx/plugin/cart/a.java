package in.swiggy.android.swiggylynx.plugin.cart;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f64998a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f64999c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f65000d;

    public a(String str, String str2, String str3, String str4) {
        str.getClass();
        this.f64998a = str;
        this.b = str2;
        this.f64999c = str3;
        this.f65000d = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f64998a, aVar.f64998a) && this.b.equals(aVar.b) && this.f64999c.equals(aVar.f64999c) && this.f65000d.equals(aVar.f65000d);
    }

    public final int hashCode() {
        return this.f65000d.hashCode() + w.b(w.b(this.f64998a.hashCode() * 31, 31, this.b), 31, this.f64999c);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.w(w.w("CartItemPriceIssue(cartId=", this.f64998a, ", restaurantId=", this.b, ", restaurantName="), this.f64999c, ", menuItemId=", this.f65000d, ")");
    }
}
