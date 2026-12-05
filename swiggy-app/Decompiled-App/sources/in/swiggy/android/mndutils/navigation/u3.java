package in.swiggy.android.mndutils.navigation;

import in.swiggy.android.mndutils.locationhalfcard.LocationGPSFragmentDataHolder;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class u3 extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LocationGPSFragmentDataHolder f57398a;
    public final in.swiggy.android.discovery.viewmodels.f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.discovery.viewmodels.f f57399c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.discovery.viewmodels.f f57400d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.discovery.viewmodels.f f57401e;

    public u3(LocationGPSFragmentDataHolder locationGPSFragmentDataHolder, in.swiggy.android.discovery.viewmodels.f fVar, in.swiggy.android.discovery.viewmodels.f fVar2, in.swiggy.android.discovery.viewmodels.f fVar3, in.swiggy.android.discovery.viewmodels.f fVar4) {
        this.f57398a = locationGPSFragmentDataHolder;
        this.b = fVar;
        this.f57399c = fVar2;
        this.f57400d = fVar3;
        this.f57401e = fVar4;
    }

    public final LocationGPSFragmentDataHolder a() {
        return this.f57398a;
    }

    public final Function0 b() {
        return this.f57400d;
    }

    public final Function0 c() {
        return this.f57401e;
    }

    public final Function0 d() {
        return this.b;
    }

    public final Function0 e() {
        return this.f57399c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof u3) {
            u3 u3Var = (u3) obj;
            return this.f57398a.equals(u3Var.f57398a) && this.b == u3Var.b && this.f57399c == u3Var.f57399c && this.f57400d == u3Var.f57400d && this.f57401e == u3Var.f57401e;
        }
        return false;
    }

    public final int hashCode() {
        return this.f57401e.hashCode() + ((this.f57400d.hashCode() + ((this.f57399c.hashCode() + ((this.b.hashCode() + (this.f57398a.hashCode() * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ShowLocationGPSFragment(dataholder=" + this.f57398a + ", primaryCtaAction=" + this.b + ", secondaryCtaAction=" + this.f57399c + ", onDismiss=" + this.f57400d + ", onShown=" + this.f57401e + ")";
    }
}
