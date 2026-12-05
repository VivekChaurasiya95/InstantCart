package in.swiggy.android.dodigitalmenu.model;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f45958a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Float f45959c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Float f45960d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Float f45961e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f45962f;

    public a(float f2, String str, Float f3, Float f4, Float f5, boolean z) {
        this.f45958a = f2;
        this.b = str;
        this.f45959c = f3;
        this.f45960d = f4;
        this.f45961e = f5;
        this.f45962f = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Float.compare(this.f45958a, aVar.f45958a) == 0 && Intrinsics.e(this.b, aVar.b) && Intrinsics.e(this.f45959c, aVar.f45959c) && Intrinsics.e(this.f45960d, aVar.f45960d) && Intrinsics.e(this.f45961e, aVar.f45961e) && this.f45962f == aVar.f45962f;
    }

    public final int hashCode() {
        int iHashCode = Float.hashCode(this.f45958a) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Float f2 = this.f45959c;
        int iHashCode3 = (iHashCode2 + (f2 == null ? 0 : f2.hashCode())) * 31;
        Float f3 = this.f45960d;
        int iHashCode4 = (iHashCode3 + (f3 == null ? 0 : f3.hashCode())) * 31;
        Float f4 = this.f45961e;
        return Boolean.hashCode(this.f45962f) + ((iHashCode4 + (f4 != null ? f4.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "BorderProperties(strokeWidthPx=" + this.f45958a + ", borderColor=" + this.b + ", borderRadius=" + this.f45959c + ", borderWidth=" + this.f45960d + ", borderOpacity=" + this.f45961e + ", showBorder=" + this.f45962f + ")";
    }
}
