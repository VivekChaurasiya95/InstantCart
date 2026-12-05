package in.swiggy.android.compose.screen.host.prefetch;

import androidx.appcompat.widget.a1;
import com.appsflyer.internal.k;
import defpackage.w;
import in.swiggy.android.tejas.feature.menu.PostableMenuRequest;
import kotlin.collections.builders.MapBuilder;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f35411a;
    public final double b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f35412c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final PostableMenuRequest f35413d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f35414e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final MapBuilder f35415f;

    public a(String str, double d2, double d3, PostableMenuRequest postableMenuRequest, String str2, MapBuilder mapBuilder) {
        this.f35411a = str;
        this.b = d2;
        this.f35412c = d3;
        this.f35413d = postableMenuRequest;
        this.f35414e = str2;
        this.f35415f = mapBuilder;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (Intrinsics.e(this.f35411a, aVar.f35411a) && Double.compare(this.b, aVar.b) == 0 && Double.compare(this.f35412c, aVar.f35412c) == 0 && this.f35413d == aVar.f35413d && Intrinsics.e(this.f35414e, aVar.f35414e) && this.f35415f.equals(aVar.f35415f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f35411a;
        int iHashCode = (this.f35413d.hashCode() + a1.b(this.f35412c, a1.b(this.b, w.c((str == null ? 0 : str.hashCode()) * 31, 31, true), 31), 31)) * 31;
        String str2 = this.f35414e;
        return this.f35415f.hashCode() + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbL = k.l("MenuPrefetchRequest(restaurantId=", this.f35411a, this.b, ", completeMenu=true, latitude=");
        com.google.android.gms.internal.mlkit_genai_prompt.a.p(sbL, ", longitude=", this.f35412c, ", postableRequest=");
        sbL.append(this.f35413d);
        sbL.append(", groupCartId=");
        sbL.append(this.f35414e);
        sbL.append(", headers=");
        sbL.append(this.f35415f);
        sbL.append(")");
        return sbL.toString();
    }
}
