package in.swiggy.android.deeplinks.processor;

import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.g0 f41442a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f41443c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f41444d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f41445e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f41446f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Uri f41447g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f41448h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f41449i;

    public f(in.swiggy.android.commons.utils.g0 g0Var, String str, String str2, boolean z, boolean z2, String str3, Uri uri, boolean z3, String str4, int i2) {
        str2 = (i2 & 4) != 0 ? "" : str2;
        z2 = (i2 & 16) != 0 ? false : z2;
        str3 = (i2 & 32) != 0 ? null : str3;
        uri = (i2 & 64) != 0 ? null : uri;
        z3 = (i2 & 128) != 0 ? false : z3;
        str4 = (i2 & 256) != 0 ? null : str4;
        str.getClass();
        this.f41442a = g0Var;
        this.b = str;
        this.f41443c = str2;
        this.f41444d = z;
        this.f41445e = z2;
        this.f41446f = str3;
        this.f41447g = uri;
        this.f41448h = z3;
        this.f41449i = str4;
    }

    public final String a() {
        return this.f41446f;
    }

    public final String b() {
        return this.f41443c;
    }

    public final Uri c() {
        return this.f41447g;
    }

    public final String d() {
        return this.b;
    }

    public final boolean e() {
        return this.f41448h;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (this.f41442a == fVar.f41442a && Intrinsics.e(this.b, fVar.b) && this.f41443c.equals(fVar.f41443c) && this.f41444d == fVar.f41444d && this.f41445e == fVar.f41445e && Intrinsics.e(this.f41446f, fVar.f41446f) && Intrinsics.e(this.f41447g, fVar.f41447g) && this.f41448h == fVar.f41448h && Intrinsics.e(this.f41449i, fVar.f41449i)) {
                return true;
            }
        }
        return false;
    }

    public final String f() {
        return this.f41449i;
    }

    public final in.swiggy.android.commons.utils.g0 g() {
        return this.f41442a;
    }

    public final boolean h() {
        return this.f41444d;
    }

    public final int hashCode() {
        int iC = defpackage.w.c(defpackage.w.c(defpackage.w.b(defpackage.w.b(this.f41442a.hashCode() * 31, 31, this.b), 31, this.f41443c), 31, this.f41444d), 31, this.f41445e);
        String str = this.f41446f;
        int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
        Uri uri = this.f41447g;
        int iC2 = defpackage.w.c((iHashCode + (uri == null ? 0 : uri.hashCode())) * 31, 31, this.f41448h);
        String str2 = this.f41449i;
        return iC2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final boolean i() {
        return this.f41445e;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CollectionComposeNavigationRequest(uri=");
        sb.append(this.f41442a);
        sb.append(", deeplink=");
        sb.append(this.b);
        sb.append(", collectionId=");
        androidx.compose.ui.unit.a.A(sb, this.f41443c, ", isFavourites=", this.f41444d, ", isHidden=");
        androidx.compose.ui.unit.a.B(sb, this.f41445e, ", action=", this.f41446f, ", data=");
        sb.append(this.f41447g);
        sb.append(", launchedFromDeeplinkActivity=");
        sb.append(this.f41448h);
        sb.append(", source=");
        return androidx.camera.camera2.internal.l.v(sb, this.f41449i, ")");
    }
}
