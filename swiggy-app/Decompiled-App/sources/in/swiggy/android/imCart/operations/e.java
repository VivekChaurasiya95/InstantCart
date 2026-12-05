package in.swiggy.android.imCart.operations;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f52417a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f52418c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f52419d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f52420e;

    public /* synthetic */ e(String str, String str2, int i2, int i3, String str3, String str4) {
        this(str, str2, str3, (i3 & 8) != 0 ? 1 : i2, (i3 & 16) != 0 ? null : str4);
    }

    public final int a() {
        return this.f52419d;
    }

    public final String b() {
        return this.b;
    }

    public final String c() {
        return this.f52418c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.f52417a, eVar.f52417a) && Intrinsics.e(this.b, eVar.b) && Intrinsics.e(this.f52418c, eVar.f52418c) && this.f52419d == eVar.f52419d && Intrinsics.e(this.f52420e, eVar.f52420e);
    }

    public final int hashCode() {
        int iB = l.b(this.f52419d, w.b(w.b(this.f52417a.hashCode() * 31, 31, this.b), 31, this.f52418c), 31);
        String str = this.f52420e;
        return iB + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sbW = w.w("Decrement(productId=", this.f52417a, ", itemId=", this.b, ", spinId=");
        androidx.compose.ui.unit.a.y(sbW, this.f52418c, ", decrementBy=", this.f52419d, ", uniqueItemId=");
        return l.v(sbW, this.f52420e, ")");
    }

    public e(String str, String str2, String str3, int i2, String str4) {
        androidx.compose.ui.unit.a.u(str, str2, str3);
        this.f52417a = str;
        this.b = str2;
        this.f52418c = str3;
        this.f52419d = i2;
        this.f52420e = str4;
    }
}
