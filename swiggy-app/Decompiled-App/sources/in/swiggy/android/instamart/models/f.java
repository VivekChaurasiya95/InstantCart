package in.swiggy.android.instamart.models;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import com.appsflyer.internal.k;
import defpackage.w;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f53984a;
    public final double b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f53985c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f53986d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f53987e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f53988f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f53989g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Map f53990h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f53991i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f53992j;

    public f(String str, double d2, double d3, String str2, String str3, String str4, String str5, Map map, boolean z, String str6, int i2) {
        str2 = (i2 & 8) != 0 ? null : str2;
        str3 = (i2 & 16) != 0 ? null : str3;
        str4 = (i2 & 32) != 0 ? null : str4;
        z = (i2 & 1024) != 0 ? false : z;
        str6 = (i2 & 4096) != 0 ? null : str6;
        str.getClass();
        this.f53984a = str;
        this.b = d2;
        this.f53985c = d3;
        this.f53986d = str2;
        this.f53987e = str3;
        this.f53988f = str4;
        this.f53989g = str5;
        this.f53990h = map;
        this.f53991i = z;
        this.f53992j = str6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.f53984a, fVar.f53984a) && Double.compare(this.b, fVar.b) == 0 && Double.compare(this.f53985c, fVar.f53985c) == 0 && Intrinsics.e(this.f53986d, fVar.f53986d) && Intrinsics.e(this.f53987e, fVar.f53987e) && Intrinsics.e(this.f53988f, fVar.f53988f) && this.f53989g.equals(fVar.f53989g) && Intrinsics.e(this.f53990h, fVar.f53990h) && this.f53991i == fVar.f53991i && Intrinsics.e(this.f53992j, fVar.f53992j);
    }

    public final int hashCode() {
        int iB = a1.b(this.f53985c, a1.b(this.b, this.f53984a.hashCode() * 31, 31), 31);
        String str = this.f53986d;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f53987e;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f53988f;
        int iB2 = w.b((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 961, 961, this.f53989g);
        Map map = this.f53990h;
        int iC = l.c(w.c((iB2 + (map == null ? 0 : map.hashCode())) * 31, 31, this.f53991i), 31, 0L);
        String str4 = this.f53992j;
        return iC + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbL = k.l("InstamartDiscoveryRequestParams(pageID=", this.f53984a, this.b, ", lat=");
        com.google.android.gms.internal.mlkit_genai_prompt.a.p(sbL, ", long=", this.f53985c, ", offset=");
        androidx.compose.ui.unit.a.z(sbL, this.f53986d, ", primaryStoreId=", this.f53987e, ", secondaryStoreId=");
        androidx.compose.ui.unit.a.z(sbL, this.f53988f, ", apiLayoutId=null, screenName=", this.f53989g, ", analyticsData=null, extraQueryMap=");
        sbL.append(this.f53990h);
        sbL.append(", clearCache=");
        sbL.append(this.f53991i);
        sbL.append(", ttl=0, metaInfo=");
        return l.v(sbL, this.f53992j, ")");
    }
}
