package in.swiggy.dls.do_component_kit.offerwidget.model;

import defpackage.w;
import in.swiggy.dls.common_component_kit.model.CornerRadius;
import in.swiggy.dls.common_component_kit.model.u;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f82984a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f82985c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f82986d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final k f82987e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final u f82988f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final CornerRadius f82989g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final j f82990h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final j f82991i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Function1 f82992j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final b f82993k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Function2 f82994l;

    public g(String str, String str2, boolean z, List list, k kVar, u uVar, CornerRadius cornerRadius, j jVar, j jVar2, Function1 function1, b bVar, Function2 function2) {
        str.getClass();
        str2.getClass();
        list.getClass();
        this.f82984a = str;
        this.b = str2;
        this.f82985c = z;
        this.f82986d = list;
        this.f82987e = kVar;
        this.f82988f = uVar;
        this.f82989g = cornerRadius;
        this.f82990h = jVar;
        this.f82991i = jVar2;
        this.f82992j = function1;
        this.f82993k = bVar;
        this.f82994l = function2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.f82984a, gVar.f82984a) && Intrinsics.e(this.b, gVar.b) && this.f82985c == gVar.f82985c && Intrinsics.e(this.f82986d, gVar.f82986d) && Intrinsics.e(this.f82987e, gVar.f82987e) && Intrinsics.e(this.f82988f, gVar.f82988f) && this.f82989g.equals(gVar.f82989g) && Intrinsics.e(this.f82990h, gVar.f82990h) && Intrinsics.e(this.f82991i, gVar.f82991i) && this.f82992j.equals(gVar.f82992j) && Intrinsics.e(this.f82993k, gVar.f82993k) && this.f82994l.equals(gVar.f82994l);
    }

    public final int hashCode() {
        int iD = androidx.camera.camera2.internal.l.d(w.c(w.b(this.f82984a.hashCode() * 31, 31, this.b), 31, this.f82985c), 31, this.f82986d);
        k kVar = this.f82987e;
        int iHashCode = (iD + (kVar == null ? 0 : kVar.hashCode())) * 31;
        u uVar = this.f82988f;
        int iHashCode2 = (this.f82989g.hashCode() + ((iHashCode + (uVar == null ? 0 : uVar.hashCode())) * 31)) * 31;
        j jVar = this.f82990h;
        int iHashCode3 = (iHashCode2 + (jVar == null ? 0 : jVar.hashCode())) * 31;
        j jVar2 = this.f82991i;
        int iB = androidx.activity.a.b((iHashCode3 + (jVar2 == null ? 0 : jVar2.hashCode())) * 31, 31, this.f82992j);
        b bVar = this.f82993k;
        return this.f82994l.hashCode() + ((iB + (bVar != null ? bVar.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("OfferSegmentData(id=", this.f82984a, ", title=", this.b, ", isSelected=");
        com.airbnb.lottie.compose.a.z(sbW, this.f82985c, ", tabbedOffers=", this.f82986d, ", tabStyle=");
        sbW.append(this.f82987e);
        sbW.append(", tooltip=");
        sbW.append(this.f82988f);
        sbW.append(", cornerRadius=");
        sbW.append(this.f82989g);
        sbW.append(", addOnOffers=");
        sbW.append(this.f82990h);
        sbW.append(", dineCashOfferInfo=");
        sbW.append(this.f82991i);
        sbW.append(", onSegmentImpression=");
        sbW.append(this.f82992j);
        sbW.append(", footerEntity=");
        sbW.append(this.f82993k);
        sbW.append(", onTabClick=");
        sbW.append(this.f82994l);
        sbW.append(")");
        return sbW.toString();
    }
}
