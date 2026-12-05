package in.swiggy.android.mxn.instamart.shoppingList;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IMProductWithAnalytics f59953a;
    public final String b;

    public d(IMProductWithAnalytics iMProductWithAnalytics, String str) {
        iMProductWithAnalytics.getClass();
        str.getClass();
        this.f59953a = iMProductWithAnalytics;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f59953a, dVar.f59953a) && Intrinsics.e(this.b, dVar.b);
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + l.b(1, w.b(this.f59953a.hashCode() * 31, 31, this.b), 31);
    }

    public final String toString() {
        return "ItemAdded(product=" + this.f59953a + ", spinId=" + this.b + ", quantity=1, checkValidations=false)";
    }
}
