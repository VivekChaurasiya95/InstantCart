package in.swiggy.android.feature.rating.viewmodel;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f50025a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Double f50026c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f50027d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Float f50028e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f50029f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f50030g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f50031h;

    public g(String str, String str2, Double d2, String str3, Float f2, String str4, String str5, String str6) {
        str.getClass();
        this.f50025a = str;
        this.b = str2;
        this.f50026c = d2;
        this.f50027d = str3;
        this.f50028e = f2;
        this.f50029f = str4;
        this.f50030g = str5;
        this.f50031h = str6;
    }

    public static g a(g gVar, Float f2, String str, int i2) {
        String str2 = gVar.f50025a;
        String str3 = gVar.b;
        Double d2 = gVar.f50026c;
        String str4 = gVar.f50027d;
        if ((i2 & 16) != 0) {
            f2 = gVar.f50028e;
        }
        Float f3 = f2;
        String str5 = gVar.f50029f;
        if ((i2 & 64) != 0) {
            str = gVar.f50030g;
        }
        String str6 = gVar.f50031h;
        gVar.getClass();
        str2.getClass();
        return new g(str2, str3, d2, str4, f3, str5, str, str6);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.f50025a, gVar.f50025a) && Intrinsics.e(this.b, gVar.b) && this.f50026c.equals(gVar.f50026c) && this.f50027d.equals(gVar.f50027d) && Intrinsics.e(this.f50028e, gVar.f50028e) && Intrinsics.e(this.f50029f, gVar.f50029f) && Intrinsics.e(this.f50030g, gVar.f50030g) && Intrinsics.e(this.f50031h, gVar.f50031h);
    }

    public final int hashCode() {
        int iHashCode = this.f50025a.hashCode() * 31;
        String str = this.b;
        int iB = w.b((this.f50026c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31, 31, this.f50027d);
        Float f2 = this.f50028e;
        int iHashCode2 = (iB + (f2 == null ? 0 : f2.hashCode())) * 31;
        String str2 = this.f50029f;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f50030g;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f50031h;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = w.w("RatingItemData(id=", this.f50025a, ", title=", this.b, ", priceInPaise=");
        sbW.append(this.f50026c);
        sbW.append(", quantity=");
        sbW.append(this.f50027d);
        sbW.append(", rating=");
        sbW.append(this.f50028e);
        sbW.append(", imageUrl=");
        sbW.append(this.f50029f);
        sbW.append(", review=");
        return l.w(sbW, this.f50030g, ", productId=", this.f50031h, ")");
    }
}
