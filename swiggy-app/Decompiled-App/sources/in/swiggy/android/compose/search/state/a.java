package in.swiggy.android.compose.search.state;

import defpackage.w;
import in.swiggy.android.compose.search.result.overlays.n;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f37496a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n f37497c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.compose.search.result.veg.f f37498d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f37499e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f37500f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.compose.search.result.loading.g f37501g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f37502h;

    public a(String str, long j2, n nVar, in.swiggy.android.compose.search.result.veg.f fVar, String str2, boolean z, in.swiggy.android.compose.search.result.loading.g gVar, boolean z2) {
        str.getClass();
        this.f37496a = str;
        this.b = j2;
        this.f37497c = nVar;
        this.f37498d = fVar;
        this.f37499e = str2;
        this.f37500f = z;
        this.f37501g = gVar;
        this.f37502h = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f37496a, aVar.f37496a) && this.b == aVar.b && Intrinsics.e(this.f37497c, aVar.f37497c) && Intrinsics.e(this.f37498d, aVar.f37498d) && Intrinsics.e(this.f37499e, aVar.f37499e) && this.f37500f == aVar.f37500f && Intrinsics.e(this.f37501g, aVar.f37501g) && this.f37502h == aVar.f37502h;
    }

    public final int hashCode() {
        int iC = androidx.camera.camera2.internal.l.c(this.f37496a.hashCode() * 31, 31, this.b);
        n nVar = this.f37497c;
        int iHashCode = (iC + (nVar == null ? 0 : nVar.hashCode())) * 31;
        in.swiggy.android.compose.search.result.veg.f fVar = this.f37498d;
        int iHashCode2 = (iHashCode + (fVar == null ? 0 : fVar.hashCode())) * 31;
        String str = this.f37499e;
        int iC2 = w.c((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31, 31, this.f37500f);
        in.swiggy.android.compose.search.result.loading.g gVar = this.f37501g;
        return Boolean.hashCode(this.f37502h) + ((iC2 + (gVar != null ? gVar.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbO = androidx.compose.ui.unit.a.o(this.b, "ChildSearchBarState(launchId=", this.f37496a, ", sessionId=");
        sbO.append(", categories=");
        sbO.append(this.f37497c);
        sbO.append(", vegMode=");
        sbO.append(this.f37498d);
        sbO.append(", cartAnimationUrl=");
        sbO.append(this.f37499e);
        sbO.append(", resultContentLoaded=");
        sbO.append(this.f37500f);
        sbO.append(", resultLoading=");
        sbO.append(this.f37501g);
        sbO.append(", cartCroutonShownOnScroll=");
        sbO.append(this.f37502h);
        sbO.append(")");
        return sbO.toString();
    }
}
