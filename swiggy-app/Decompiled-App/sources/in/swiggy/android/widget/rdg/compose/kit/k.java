package in.swiggy.android.widget.rdg.compose.kit;

import defpackage.w;
import in.swiggy.android.widget.compose.kit.l2;
import in.swiggy.android.widget.grid.dish.first.compose.kit.m0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class k extends h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f76664d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.widget.grid.dish.first.compose.kit.a f76665e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final m0 f76666f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f76667g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f76668h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Integer f76669i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.dls.componentkit.menuitem.dishtagitem.d f76670j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f76671k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f76672l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f76673m;

    public k(String str, in.swiggy.android.widget.grid.dish.first.compose.kit.a aVar, m0 m0Var, boolean z, String str2, Integer num, in.swiggy.dls.componentkit.menuitem.dishtagitem.d dVar, String str3) {
        this.f76664d = str;
        this.f76665e = aVar;
        this.f76666f = m0Var;
        this.f76667g = z;
        this.f76668h = str2;
        this.f76669i = num;
        this.f76670j = dVar;
        this.f76671k = str3;
        l2 l2Var = l2.b;
        this.f76672l = l2Var;
        this.f76673m = l2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return Intrinsics.e(this.f76664d, kVar.f76664d) && Intrinsics.e(this.f76665e, kVar.f76665e) && Intrinsics.e(this.f76666f, kVar.f76666f) && this.f76667g == kVar.f76667g && Intrinsics.e(this.f76668h, kVar.f76668h) && Intrinsics.e(this.f76669i, kVar.f76669i) && Intrinsics.e(this.f76670j, kVar.f76670j) && Intrinsics.e(this.f76671k, kVar.f76671k) && Intrinsics.e(this.f76672l, kVar.f76672l) && Intrinsics.e(this.f76673m, kVar.f76673m);
    }

    public final int hashCode() {
        int iC = w.c((this.f76666f.hashCode() + ((this.f76665e.hashCode() + (this.f76664d.hashCode() * 31)) * 31)) * 31, 31, this.f76667g);
        String str = this.f76668h;
        int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.f76669i;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        in.swiggy.dls.componentkit.menuitem.dishtagitem.d dVar = this.f76670j;
        int iHashCode3 = (iHashCode2 + (dVar == null ? 0 : dVar.f81047a.hashCode())) * 961;
        String str2 = this.f76671k;
        return this.f76673m.hashCode() + com.swiggy.gandalf.widgets.v2.h.c(this.f76672l, (iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31, 31);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return this.f76673m;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f76664d;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a m() {
        return this.f76672l;
    }

    @Override // in.swiggy.android.widget.rdg.compose.kit.h
    public final in.swiggy.android.widget.grid.dish.first.compose.kit.a n() {
        return this.f76665e;
    }

    @Override // in.swiggy.android.widget.rdg.compose.kit.h
    public final String o() {
        return this.f76671k;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RdgValueOfferDishUiItem(id=");
        sb.append(this.f76664d);
        sb.append(", data=");
        sb.append(this.f76665e);
        sb.append(", valueOffer=");
        sb.append(this.f76666f);
        sb.append(", showBestseller=");
        sb.append(this.f76667g);
        sb.append(", imageBadgeAssetId=");
        androidx.activity.a.y(this.f76669i, this.f76668h, ", menuTagResource=", ", metaDescription=", sb);
        sb.append(this.f76670j);
        sb.append(", customizationHint=null, metaTagText=");
        sb.append(this.f76671k);
        sb.append(", widthDimension=");
        sb.append(this.f76672l);
        sb.append(", heightDimension=");
        sb.append(this.f76673m);
        sb.append(")");
        return sb.toString();
    }
}
