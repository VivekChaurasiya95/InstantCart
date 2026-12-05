package in.swiggy.android.compose.screen.host;

import in.swiggy.android.tejas.commons.oldapi.models.restaurant.MenuOfferNudge;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f35292a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f35293c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f35294d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final MenuOfferNudge f35295e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final double f35296f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f35297g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List f35298h;

    public n(String str, String str2, String str3, boolean z, MenuOfferNudge menuOfferNudge, double d2, String str4, List list) {
        str2.getClass();
        menuOfferNudge.getClass();
        list.getClass();
        this.f35292a = str;
        this.b = str2;
        this.f35293c = str3;
        this.f35294d = z;
        this.f35295e = menuOfferNudge;
        this.f35296f = d2;
        this.f35297g = str4;
        this.f35298h = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return this.f35292a.equals(nVar.f35292a) && Intrinsics.e(this.b, nVar.b) && Intrinsics.e(this.f35293c, nVar.f35293c) && this.f35294d == nVar.f35294d && Intrinsics.e(this.f35295e, nVar.f35295e) && Double.compare(this.f35296f, nVar.f35296f) == 0 && this.f35297g.equals(nVar.f35297g) && Intrinsics.e(this.f35298h, nVar.f35298h);
    }

    public final int hashCode() {
        int iB = defpackage.w.b(this.f35292a.hashCode() * 31, 31, this.b);
        String str = this.f35293c;
        return this.f35298h.hashCode() + defpackage.w.b(androidx.appcompat.widget.a1.b(this.f35296f, (this.f35295e.hashCode() + defpackage.w.c((iB + (str == null ? 0 : str.hashCode())) * 31, 31, this.f35294d)) * 31, 31), 31, this.f35297g);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("ClassicOfferResult(key=", this.f35292a, ", message=", this.b, ", badgeUrl=");
        androidx.compose.ui.unit.a.A(sbW, this.f35293c, ", isLocked=", this.f35294d, ", banner=");
        sbW.append(this.f35295e);
        sbW.append(", totalSavings=");
        sbW.append(this.f35296f);
        sbW.append(", savingsType=");
        sbW.append(this.f35297g);
        sbW.append(", emphasizedRanges=");
        sbW.append(this.f35298h);
        sbW.append(")");
        return sbW.toString();
    }
}
