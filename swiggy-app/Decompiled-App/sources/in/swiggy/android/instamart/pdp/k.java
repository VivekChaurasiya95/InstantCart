package in.swiggy.android.instamart.pdp;

import defpackage.w;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f54038a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f54039c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f54040d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f54041e;

    public k(String str, String str2, String str3, String str4, ArrayList arrayList) {
        str2.getClass();
        this.f54038a = str;
        this.b = str2;
        this.f54039c = str3;
        this.f54040d = str4;
        this.f54041e = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.f54038a.equals(kVar.f54038a) && Intrinsics.e(this.b, kVar.b) && Intrinsics.e(this.f54039c, kVar.f54039c) && Intrinsics.e(this.f54040d, kVar.f54040d) && Intrinsics.e(this.f54041e, kVar.f54041e);
    }

    public final int hashCode() {
        int iB = w.b(this.f54038a.hashCode() * 31, 923521, this.b);
        String str = this.f54039c;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f54040d;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        ArrayList arrayList = this.f54041e;
        return iHashCode2 + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = w.w("SplitPageOverlayData(pageType=", this.f54038a, ", screenName=", this.b, ", themeId=null, query=null, categoryId=null, enrichedUrl=");
        androidx.compose.ui.unit.a.z(sbW, this.f54039c, ", tabVal=", this.f54040d, ", parentData=");
        return androidx.activity.a.l(")", sbW, this.f54041e);
    }
}
