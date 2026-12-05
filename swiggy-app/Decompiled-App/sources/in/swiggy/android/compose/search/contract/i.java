package in.swiggy.android.compose.search.contract;

import defpackage.w;
import in.swiggy.android.compose.search.result.i0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class i implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f36062a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f36063c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f36064d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f36065e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final i0 f36066f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f36067g;

    public i(String str, String str2, String str3, String str4, String str5, i0 i0Var, String str6) {
        androidx.compose.ui.unit.a.D(str, str2, str3, str6);
        this.f36062a = str;
        this.b = str2;
        this.f36063c = str3;
        this.f36064d = str4;
        this.f36065e = str5;
        this.f36066f = i0Var;
        this.f36067g = str6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Intrinsics.e(this.f36062a, iVar.f36062a) && Intrinsics.e(this.b, iVar.b) && Intrinsics.e(this.f36063c, iVar.f36063c) && Intrinsics.e(this.f36064d, iVar.f36064d) && Intrinsics.e(this.f36065e, iVar.f36065e) && Intrinsics.e(this.f36066f, iVar.f36066f) && Intrinsics.e(this.f36067g, iVar.f36067g);
    }

    public final int hashCode() {
        int iB = w.b(w.b(this.f36062a.hashCode() * 31, 31, this.b), 31, this.f36063c);
        String str = this.f36064d;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f36065e;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        i0 i0Var = this.f36066f;
        return this.f36067g.hashCode() + ((iHashCode2 + (i0Var != null ? i0Var.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("ResultTabsAggregateImpressed(query=", this.f36062a, ", queryUniqueId=", this.b, ", selectedTabId=");
        androidx.compose.ui.unit.a.z(sbW, this.f36063c, ", navigationRequestId=", this.f36064d, ", navigationWidgetId=");
        sbW.append(this.f36065e);
        sbW.append(", highPriorityMetadata=");
        sbW.append(this.f36066f);
        sbW.append(", contextTabId=");
        return androidx.camera.camera2.internal.l.v(sbW, this.f36067g, ")");
    }
}
