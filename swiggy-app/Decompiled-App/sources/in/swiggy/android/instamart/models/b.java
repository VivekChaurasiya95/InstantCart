package in.swiggy.android.instamart.models;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f53971a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final PageContext f53972c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f53973d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f53974e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f53975f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f53976g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f53977h;

    public b(String str, String str2, PageContext pageContext, String str3, String str4, String str5, String str6, String str7) {
        str.getClass();
        this.f53971a = str;
        this.b = str2;
        this.f53972c = pageContext;
        this.f53973d = str3;
        this.f53974e = str4;
        this.f53975f = str5;
        this.f53976g = str6;
        this.f53977h = str7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f53971a, bVar.f53971a) && Intrinsics.e(this.b, bVar.b) && this.f53972c == bVar.f53972c && Intrinsics.e(this.f53973d, bVar.f53973d) && Intrinsics.e(this.f53974e, bVar.f53974e) && Intrinsics.e(this.f53975f, bVar.f53975f) && Intrinsics.e(this.f53976g, bVar.f53976g) && Intrinsics.e(this.f53977h, bVar.f53977h);
    }

    public final int hashCode() {
        int iHashCode = this.f53971a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        PageContext pageContext = this.f53972c;
        int iHashCode3 = (iHashCode2 + (pageContext == null ? 0 : pageContext.hashCode())) * 31;
        String str2 = this.f53973d;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f53974e;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f53975f;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f53976g;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f53977h;
        return iHashCode7 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = w.w("ContextualDiscoveryData(screenName=", this.f53971a, ", categoryId=", this.b, ", pageContext=");
        sbW.append(this.f53972c);
        sbW.append(", query=");
        sbW.append(this.f53973d);
        sbW.append(", podId=");
        androidx.compose.ui.unit.a.z(sbW, this.f53974e, ", secPodId=", this.f53975f, ", metaInfo=");
        return l.w(sbW, this.f53976g, ", themeId=", this.f53977h, ")");
    }
}
