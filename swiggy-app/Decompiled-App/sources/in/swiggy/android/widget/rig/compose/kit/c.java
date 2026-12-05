package in.swiggy.android.widget.rig.compose.kit;

import in.swiggy.android.dls.textview.TextColor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f77645a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f77646c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f f77647d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f77648e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f77649f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f77650g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final RigBaseSlaIcon f77651h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final e f77652i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final h f77653j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final i f77654k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f77655l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final TextColor f77656m;
    public final b n;
    public final boolean o;
    public final String p;
    public final l q;

    public c(String str, String str2, boolean z, f fVar, String str3, String str4, String str5, RigBaseSlaIcon rigBaseSlaIcon, e eVar, h hVar, i iVar, String str6, TextColor textColor, b bVar, boolean z2, String str7, l lVar) {
        str3.getClass();
        textColor.getClass();
        this.f77645a = str;
        this.b = str2;
        this.f77646c = z;
        this.f77647d = fVar;
        this.f77648e = str3;
        this.f77649f = str4;
        this.f77650g = str5;
        this.f77651h = rigBaseSlaIcon;
        this.f77652i = eVar;
        this.f77653j = hVar;
        this.f77654k = iVar;
        this.f77655l = str6;
        this.f77656m = textColor;
        this.n = bVar;
        this.o = z2;
        this.p = str7;
        this.q = lVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f77645a.equals(cVar.f77645a) && this.b.equals(cVar.b) && this.f77646c == cVar.f77646c && Intrinsics.e(this.f77647d, cVar.f77647d) && Intrinsics.e(this.f77648e, cVar.f77648e) && Intrinsics.e(this.f77649f, cVar.f77649f) && Intrinsics.e(this.f77650g, cVar.f77650g) && this.f77651h == cVar.f77651h && Intrinsics.e(this.f77652i, cVar.f77652i) && Intrinsics.e(this.f77653j, cVar.f77653j) && Intrinsics.e(this.f77654k, cVar.f77654k) && Intrinsics.e(this.f77655l, cVar.f77655l) && this.f77656m == cVar.f77656m && Intrinsics.e(this.n, cVar.n) && this.o == cVar.o && this.p.equals(cVar.p) && this.q.equals(cVar.q);
    }

    public final int hashCode() {
        int iC = defpackage.w.c(defpackage.w.b(this.f77645a.hashCode() * 31, 31, this.b), 31, this.f77646c);
        f fVar = this.f77647d;
        int iB = defpackage.w.b((iC + (fVar == null ? 0 : fVar.hashCode())) * 31, 31, this.f77648e);
        String str = this.f77649f;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f77650g;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        RigBaseSlaIcon rigBaseSlaIcon = this.f77651h;
        int iHashCode3 = (iHashCode2 + (rigBaseSlaIcon == null ? 0 : rigBaseSlaIcon.hashCode())) * 31;
        e eVar = this.f77652i;
        int iHashCode4 = (iHashCode3 + (eVar == null ? 0 : eVar.hashCode())) * 31;
        h hVar = this.f77653j;
        int iHashCode5 = (iHashCode4 + (hVar == null ? 0 : hVar.hashCode())) * 31;
        i iVar = this.f77654k;
        int iHashCode6 = (iHashCode5 + (iVar == null ? 0 : iVar.hashCode())) * 31;
        String str3 = this.f77655l;
        int iC2 = com.swiggy.assure.v1.x0.c(this.f77656m, (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31, 31);
        b bVar = this.n;
        return this.q.hashCode() + defpackage.w.b(defpackage.w.c((iC2 + (bVar != null ? bVar.hashCode() : 0)) * 31, 31, this.o), 31, this.p);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("RigBaseHeaderUiModel(restaurantName=", this.f77645a, ", restaurantId=", this.b, ", isPromoted=");
        sbW.append(this.f77646c);
        sbW.append(", marker=");
        sbW.append(this.f77647d);
        sbW.append(", rating=");
        androidx.compose.ui.unit.a.z(sbW, this.f77648e, ", sla=", this.f77649f, ", cuisines=");
        sbW.append(this.f77650g);
        sbW.append(", slaIcon=");
        sbW.append(this.f77651h);
        sbW.append(", externalRatingImage=");
        sbW.append(this.f77652i);
        sbW.append(", offer=");
        sbW.append(this.f77653j);
        sbW.append(", swiggyOne=");
        sbW.append(this.f77654k);
        sbW.append(", orderabilityCommunication=");
        sbW.append(this.f77655l);
        sbW.append(", orderabilityCommunicationTextColor=");
        sbW.append(this.f77656m);
        sbW.append(", headerAction=");
        sbW.append(this.n);
        sbW.append(", showDefaultArrow=");
        androidx.compose.ui.unit.a.B(sbW, this.o, ", contentDescription=", this.p, ", ratingAsset=");
        sbW.append(this.q);
        sbW.append(")");
        return sbW.toString();
    }
}
