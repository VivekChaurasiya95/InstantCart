package in.swiggy.android.mxn.instamart.shoppingList;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class f implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f59955a;
    public final String b;

    public f(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f59955a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.f59955a, fVar.f59955a) && Intrinsics.e(this.b, fVar.b);
    }

    public final int hashCode() {
        return Integer.hashCode(1) + w.b(this.f59955a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return l.q("ItemIncrement(productId=", this.f59955a, ", spinId=", this.b, ", incrementBy=1)");
    }
}
