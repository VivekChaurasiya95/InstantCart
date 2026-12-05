package in.swiggy.android.instamart_base.widgets;

import defpackage.w;
import in.swiggy.android.instamart_base.product.InstamartProduct;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f54258a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InstamartProduct f54259c;

    public a(String str, String str2, InstamartProduct instamartProduct) {
        str.getClass();
        str2.getClass();
        instamartProduct.getClass();
        this.f54258a = str;
        this.b = str2;
        this.f54259c = instamartProduct;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f54258a, aVar.f54258a) && Intrinsics.e(this.b, aVar.b) && Intrinsics.e(this.f54259c, aVar.f54259c);
    }

    public final int hashCode() {
        return this.f54259c.hashCode() + w.b(this.f54258a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sbW = w.w("ValuePerceptionWidget(backgroundImageId=", this.f54258a, ", priceIconId=", this.b, ", product=");
        sbW.append(this.f54259c);
        sbW.append(")");
        return sbW.toString();
    }
}
