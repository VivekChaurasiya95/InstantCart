package in.swiggy.dls.im.componentkit.items;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f83776a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f83777c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f83778d;

    public c1(int i2, int i3, int i4, String str) {
        str.getClass();
        this.f83776a = i2;
        this.b = i3;
        this.f83777c = i4;
        this.f83778d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c1)) {
            return false;
        }
        c1 c1Var = (c1) obj;
        return this.f83776a == c1Var.f83776a && this.b == c1Var.b && this.f83777c == c1Var.f83777c && Intrinsics.e(this.f83778d, c1Var.f83778d);
    }

    public final int hashCode() {
        return this.f83778d.hashCode() + androidx.camera.camera2.internal.l.b(this.f83777c, androidx.camera.camera2.internal.l.b(this.b, Integer.hashCode(this.f83776a) * 31, 31), 31);
    }

    public final String toString() {
        return com.google.android.gms.internal.ads.a.h(defpackage.w.u("VegClassifierTagData(tagImgRes=", ", tagBackgroundRes=", this.f83776a, this.b, ", backgroundTint="), this.f83777c, ", contentDescription=", this.f83778d, ")");
    }
}
