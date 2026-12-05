package in.swiggy.android.compose.search.contract;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class f implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f36054a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f36055c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f36056d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f36057e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f36058f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f36059g;

    public f(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        androidx.compose.ui.unit.a.D(str, str2, str3, str4);
        this.f36054a = str;
        this.b = str2;
        this.f36055c = str3;
        this.f36056d = str4;
        this.f36057e = str5;
        this.f36058f = str6;
        this.f36059g = str7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.f36054a, fVar.f36054a) && Intrinsics.e(this.b, fVar.b) && Intrinsics.e(this.f36055c, fVar.f36055c) && Intrinsics.e(this.f36056d, fVar.f36056d) && Intrinsics.e(this.f36057e, fVar.f36057e) && Intrinsics.e(this.f36058f, fVar.f36058f) && Intrinsics.e(this.f36059g, fVar.f36059g);
    }

    public final int hashCode() {
        int iB = w.b(w.b(w.b(this.f36054a.hashCode() * 31, 31, this.b), 31, this.f36055c), 31, this.f36056d);
        String str = this.f36057e;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f36058f;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f36059g;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = w.w("ResultTabAggregateClicked(query=", this.f36054a, ", queryUniqueId=", this.b, ", contextTabId=");
        androidx.compose.ui.unit.a.z(sbW, this.f36055c, ", destinationTabId=", this.f36056d, ", navigationRequestId=");
        androidx.compose.ui.unit.a.z(sbW, this.f36057e, ", destinationRequestId=", this.f36058f, ", destinationWidgetId=");
        return androidx.camera.camera2.internal.l.v(sbW, this.f36059g, ")");
    }
}
