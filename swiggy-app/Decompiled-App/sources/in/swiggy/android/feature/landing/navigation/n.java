package in.swiggy.android.feature.landing.navigation;

import defpackage.w;
import in.swiggy.android.tejas.feature.menu.FlowContext;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class n extends u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f49284a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final FlowContext f49285c;

    public n(String str, String str2, FlowContext flowContext) {
        str2.getClass();
        this.f49284a = str;
        this.b = str2;
        this.f49285c = flowContext;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return Intrinsics.e(this.f49284a, nVar.f49284a) && Intrinsics.e(this.b, nVar.b) && Intrinsics.e(this.f49285c, nVar.f49285c);
    }

    public final int hashCode() {
        String str = this.f49284a;
        int iB = w.b(w.c((str == null ? 0 : str.hashCode()) * 961, 31, false), 31, this.b);
        FlowContext flowContext = this.f49285c;
        return iB + (flowContext != null ? flowContext.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = w.w("LaunchRestaurantMenu(rId=", this.f49284a, ", uuId=null, isSld=false, referrer=", this.b, ", flowContext=");
        sbW.append(this.f49285c);
        sbW.append(")");
        return sbW.toString();
    }
}
