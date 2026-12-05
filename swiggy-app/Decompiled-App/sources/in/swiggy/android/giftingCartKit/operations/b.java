package in.swiggy.android.giftingCartKit.operations;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f51687a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f51688c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f51689d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f51690e;

    public b(String str, String str2, String str3, int i2, String str4) {
        androidx.compose.ui.unit.a.u(str, str2, str3);
        this.f51687a = str;
        this.b = str2;
        this.f51688c = str3;
        this.f51689d = i2;
        this.f51690e = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f51687a, bVar.f51687a) && Intrinsics.e(this.b, bVar.b) && Intrinsics.e(this.f51688c, bVar.f51688c) && this.f51689d == bVar.f51689d && Intrinsics.e(this.f51690e, bVar.f51690e);
    }

    public final int hashCode() {
        int iB = l.b(this.f51689d, w.b(w.b(this.f51687a.hashCode() * 31, 31, this.b), 31, this.f51688c), 31);
        String str = this.f51690e;
        return iB + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sbW = w.w("DecrementIMItem(productId=", this.f51687a, ", itemId=", this.b, ", spinId=");
        androidx.compose.ui.unit.a.y(sbW, this.f51688c, ", decrementBy=", this.f51689d, ", uniqueItemId=");
        return l.v(sbW, this.f51690e, ")");
    }
}
