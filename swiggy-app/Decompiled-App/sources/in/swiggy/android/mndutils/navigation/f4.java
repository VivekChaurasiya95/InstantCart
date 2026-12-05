package in.swiggy.android.mndutils.navigation;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class f4 extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f57272a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f57273c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f57274d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f57275e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f57276f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f57277g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f57278h;

    public f4(String str, String str2, String str3, String str4, String str5, String str6, String str7, ArrayList arrayList) {
        str2.getClass();
        this.f57272a = str;
        this.b = str2;
        this.f57273c = str3;
        this.f57274d = str4;
        this.f57275e = str5;
        this.f57276f = str6;
        this.f57277g = str7;
        this.f57278h = arrayList;
    }

    public final String a() {
        return this.f57275e;
    }

    public final String b() {
        return this.f57276f;
    }

    public final String c() {
        return this.f57272a;
    }

    public final ArrayList d() {
        return this.f57278h;
    }

    public final String e() {
        return this.f57274d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f4)) {
            return false;
        }
        f4 f4Var = (f4) obj;
        return this.f57272a.equals(f4Var.f57272a) && Intrinsics.e(this.b, f4Var.b) && Intrinsics.e(this.f57273c, f4Var.f57273c) && Intrinsics.e(this.f57274d, f4Var.f57274d) && Intrinsics.e(this.f57275e, f4Var.f57275e) && Intrinsics.e(this.f57276f, f4Var.f57276f) && Intrinsics.e(this.f57277g, f4Var.f57277g) && Intrinsics.e(this.f57278h, f4Var.f57278h);
    }

    public final String f() {
        return this.b;
    }

    public final String g() {
        return this.f57277g;
    }

    public final String h() {
        return this.f57273c;
    }

    public final int hashCode() {
        int iB = defpackage.w.b(this.f57272a.hashCode() * 31, 31, this.b);
        String str = this.f57273c;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f57274d;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f57275e;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f57276f;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f57277g;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        ArrayList arrayList = this.f57278h;
        return iHashCode5 + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("ShowSplitPageOverlay(pageType=", this.f57272a, ", screenName=", this.b, ", themeId=");
        androidx.compose.ui.unit.a.z(sbW, this.f57273c, ", query=", this.f57274d, ", categoryId=");
        androidx.compose.ui.unit.a.z(sbW, this.f57275e, ", enrichedUrl=", this.f57276f, ", tabVal=");
        sbW.append(this.f57277g);
        sbW.append(", parentData=");
        sbW.append(this.f57278h);
        sbW.append(")");
        return sbW.toString();
    }
}
