package in.swiggy.android.menupage.prefetch;

import androidx.appcompat.widget.a1;
import defpackage.w;
import in.swiggy.android.tejas.feature.menu.PostableMenuRequest;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f56476a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f56477c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final double f56478d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final PostableMenuRequest f56479e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f56480f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Map f56481g;

    public a(String str, boolean z, double d2, double d3, PostableMenuRequest postableMenuRequest, String str2, Map map) {
        this.f56476a = str;
        this.b = z;
        this.f56477c = d2;
        this.f56478d = d3;
        this.f56479e = postableMenuRequest;
        this.f56480f = str2;
        this.f56481g = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (Intrinsics.e(this.f56476a, aVar.f56476a) && this.b == aVar.b && Double.compare(this.f56477c, aVar.f56477c) == 0 && Double.compare(this.f56478d, aVar.f56478d) == 0 && this.f56479e == aVar.f56479e && Intrinsics.e(this.f56480f, aVar.f56480f) && this.f56481g.equals(aVar.f56481g)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f56476a;
        int iHashCode = (this.f56479e.hashCode() + a1.b(this.f56478d, a1.b(this.f56477c, w.c((str == null ? 0 : str.hashCode()) * 31, 31, this.b), 31), 31)) * 31;
        String str2 = this.f56480f;
        return this.f56481g.hashCode() + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbR = com.airbnb.lottie.compose.a.r("MenuPrefetchRequest(restaurantId=", this.f56476a, ", completeMenu=", this.b, ", latitude=");
        sbR.append(this.f56477c);
        com.google.android.gms.internal.mlkit_genai_prompt.a.p(sbR, ", longitude=", this.f56478d, ", postableRequest=");
        sbR.append(this.f56479e);
        sbR.append(", groupCartId=");
        sbR.append(this.f56480f);
        sbR.append(", headers=");
        return a1.n(sbR, this.f56481g, ")");
    }
}
