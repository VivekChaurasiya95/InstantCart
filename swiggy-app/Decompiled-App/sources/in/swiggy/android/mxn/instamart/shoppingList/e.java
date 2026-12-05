package in.swiggy.android.mxn.instamart.shoppingList;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class e implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f59954a;
    public final String b;

    public e(String str, String str2) {
        str.getClass();
        this.f59954a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.f59954a, eVar.f59954a) && this.b.equals(eVar.b);
    }

    public final int hashCode() {
        return Integer.hashCode(1) + w.b(this.f59954a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return l.q("ItemDecrement(productId=", this.f59954a, ", spinId=", this.b, ", decrementBy=1)");
    }
}
