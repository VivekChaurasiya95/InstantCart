package in.swiggy.android.instamart.models;

import defpackage.w;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f53993a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f53994c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f53995d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d f53996e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Map f53997f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.search.request.srp.d f53998g;

    public g(String str, String str2, String str3, String str4, d dVar, Map map, in.swiggy.android.tejas.feature.search.request.srp.d dVar2) {
        this.f53993a = str;
        this.b = str2;
        this.f53994c = str3;
        this.f53995d = str4;
        this.f53996e = dVar;
        this.f53997f = map;
        this.f53998g = dVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.f53993a, gVar.f53993a) && Intrinsics.e(this.b, gVar.b) && Intrinsics.e(this.f53994c, gVar.f53994c) && Intrinsics.e(this.f53995d, gVar.f53995d) && Intrinsics.e(this.f53996e, gVar.f53996e) && Intrinsics.e(this.f53997f, gVar.f53997f) && Intrinsics.e(this.f53998g, gVar.f53998g);
    }

    public final int hashCode() {
        String str = this.f53993a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f53994c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f53995d;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        d dVar = this.f53996e;
        int iHashCode5 = (iHashCode4 + (dVar == null ? 0 : dVar.hashCode())) * 31;
        Map map = this.f53997f;
        int iHashCode6 = (iHashCode5 + (map == null ? 0 : map.hashCode())) * 31;
        in.swiggy.android.tejas.feature.search.request.srp.d dVar2 = this.f53998g;
        return iHashCode6 + (dVar2 != null ? dVar2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = w.w("InstamartRequestData(storeId=", this.f53993a, ", customerPage=", this.b, ", layoutId=");
        androidx.compose.ui.unit.a.z(sbW, this.f53994c, ", enrichedEndPoint=", this.f53995d, ", analyticsData=");
        sbW.append(this.f53996e);
        sbW.append(", extraQueryMap=");
        sbW.append(this.f53997f);
        sbW.append(", requestBody=");
        sbW.append(this.f53998g);
        sbW.append(")");
        return sbW.toString();
    }
}
