package in.swiggy.android.mxn.instamart.shoppingList;

import androidx.camera.camera2.internal.l;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class g implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f59956a;
    public final String b;

    public g(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f59956a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.f59956a, gVar.f59956a) && Intrinsics.e(this.b, gVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f59956a.hashCode() * 31);
    }

    public final String toString() {
        return l.q("ItemRemoved(productId=", this.f59956a, ", spinId=", this.b, ")");
    }
}
