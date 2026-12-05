package in.swiggy.dls.do_component_kit.aireviewsummary.model;

import defpackage.w;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f82329a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f82330c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f82331d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f82332e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b f82333f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final d f82334g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final d f82335h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final g f82336i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final j f82337j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final i f82338k;

    public a(String str, String str2, String str3, e eVar, c cVar, b bVar, d dVar, d dVar2, g gVar, j jVar, i iVar) {
        jVar.getClass();
        iVar.getClass();
        this.f82329a = str;
        this.b = str2;
        this.f82330c = str3;
        this.f82331d = eVar;
        this.f82332e = cVar;
        this.f82333f = bVar;
        this.f82334g = dVar;
        this.f82335h = dVar2;
        this.f82336i = gVar;
        this.f82337j = jVar;
        this.f82338k = iVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f82329a, aVar.f82329a) && Intrinsics.e(this.b, aVar.b) && Intrinsics.e(this.f82330c, aVar.f82330c) && Intrinsics.e(this.f82331d, aVar.f82331d) && this.f82332e.equals(aVar.f82332e) && Intrinsics.e(this.f82333f, aVar.f82333f) && Intrinsics.e(this.f82334g, aVar.f82334g) && Intrinsics.e(this.f82335h, aVar.f82335h) && this.f82336i.equals(aVar.f82336i) && Intrinsics.e(this.f82337j, aVar.f82337j) && Intrinsics.e(this.f82338k, aVar.f82338k);
    }

    public final int hashCode() {
        String str = this.f82329a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f82330c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        e eVar = this.f82331d;
        int iHashCode4 = (this.f82332e.hashCode() + ((iHashCode3 + (eVar == null ? 0 : eVar.hashCode())) * 31)) * 31;
        b bVar = this.f82333f;
        int iHashCode5 = (iHashCode4 + (bVar == null ? 0 : bVar.hashCode())) * 31;
        d dVar = this.f82334g;
        int iHashCode6 = (iHashCode5 + (dVar == null ? 0 : dVar.hashCode())) * 31;
        d dVar2 = this.f82335h;
        return this.f82338k.hashCode() + ((this.f82337j.hashCode() + ((this.f82336i.hashCode() + ((iHashCode6 + (dVar2 != null ? dVar2.hashCode() : 0)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("AIReviewSummaryDataModel(title=", this.f82329a, ", titleLogo=", this.b, ", summary=");
        sbW.append(this.f82330c);
        sbW.append(", mediaCard=");
        sbW.append(this.f82331d);
        sbW.append(", itemStyle=");
        sbW.append(this.f82332e);
        sbW.append(", cta=");
        sbW.append(this.f82333f);
        sbW.append(", backgroundGradient=");
        sbW.append(this.f82334g);
        sbW.append(", ctaGradient=");
        sbW.append(this.f82335h);
        sbW.append(", stackedImages=");
        sbW.append(this.f82336i);
        sbW.append(", imageUrlBuilder=");
        sbW.append(this.f82337j);
        sbW.append(", imageLoader=");
        sbW.append(this.f82338k);
        sbW.append(")");
        return sbW.toString();
    }
}
