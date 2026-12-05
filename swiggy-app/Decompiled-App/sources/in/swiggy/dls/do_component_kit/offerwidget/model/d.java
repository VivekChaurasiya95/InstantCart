package in.swiggy.dls.do_component_kit.offerwidget.model;

import defpackage.w;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dagger.n0;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f82961a;
    public final DoTextInfoV2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f82962c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f82963d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f82964e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.e f82965f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f82966g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f82967h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.e f82968i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList f82969j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.e f82970k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.dls.common_component_kit.model.tooltip.a f82971l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final TextStyleV2 f82972m;
    public final TextStyleV2 n;

    public d(String str, DoTextInfoV2 doTextInfoV2, String str2, String str3, String str4, in.swiggy.android.dls.imageloading.e eVar, boolean z, boolean z2, in.swiggy.android.dls.imageloading.e eVar2, ArrayList arrayList, in.swiggy.android.dls.imageloading.e eVar3, in.swiggy.dls.common_component_kit.model.tooltip.a aVar, TextStyleV2 textStyleV2, TextStyleV2 textStyleV3) {
        str.getClass();
        this.f82961a = str;
        this.b = doTextInfoV2;
        this.f82962c = str2;
        this.f82963d = str3;
        this.f82964e = str4;
        this.f82965f = eVar;
        this.f82966g = z;
        this.f82967h = z2;
        this.f82968i = eVar2;
        this.f82969j = arrayList;
        this.f82970k = eVar3;
        this.f82971l = aVar;
        this.f82972m = textStyleV2;
        this.n = textStyleV3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f82961a, dVar.f82961a) && this.b.equals(dVar.b) && this.f82962c.equals(dVar.f82962c) && this.f82963d.equals(dVar.f82963d) && this.f82964e.equals(dVar.f82964e) && this.f82965f.equals(dVar.f82965f) && this.f82966g == dVar.f82966g && this.f82967h == dVar.f82967h && this.f82968i.equals(dVar.f82968i) && this.f82969j.equals(dVar.f82969j) && this.f82970k.equals(dVar.f82970k) && Intrinsics.e(this.f82971l, dVar.f82971l) && this.f82972m == dVar.f82972m && this.n == dVar.n;
    }

    public final int hashCode() {
        int iA = o6.a((this.f82969j.hashCode() + o6.a(w.c(w.c(o6.a(w.b(w.b(w.b(n0.a(this.b, this.f82961a.hashCode() * 31, 31), 31, this.f82962c), 31, this.f82963d), 31, this.f82964e), 31, this.f82965f), 31, this.f82966g), 31, this.f82967h), 31, this.f82968i)) * 31, 31, this.f82970k);
        in.swiggy.dls.common_component_kit.model.tooltip.a aVar = this.f82971l;
        int iHashCode = (iA + (aVar == null ? 0 : aVar.hashCode())) * 31;
        TextStyleV2 textStyleV2 = this.f82972m;
        int iHashCode2 = (iHashCode + (textStyleV2 == null ? 0 : textStyleV2.hashCode())) * 31;
        TextStyleV2 textStyleV3 = this.n;
        return iHashCode2 + (textStyleV3 != null ? textStyleV3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OfferData(id=");
        sb.append(this.f82961a);
        sb.append(", titleInfoV2=");
        sb.append(this.b);
        sb.append(", subtitle=");
        androidx.compose.ui.unit.a.z(sb, this.f82962c, ", description=", this.f82963d, ", adjoiningText=");
        sb.append(this.f82964e);
        sb.append(", image=");
        sb.append(this.f82965f);
        sb.append(", isDotIndicatorShown=");
        com.airbnb.lottie.compose.a.A(sb, this.f82966g, ", isOffersV2UI=", this.f82967h, ", backgroundImage=");
        sb.append(this.f82968i);
        sb.append(", offerCallOut=");
        sb.append(this.f82969j);
        sb.append(", offerTheme=");
        sb.append(this.f82970k);
        sb.append(", dinecashTooltip=");
        sb.append(this.f82971l);
        sb.append(", titleTypography=");
        sb.append(this.f82972m);
        sb.append(", descriptionTypography=");
        sb.append(this.n);
        sb.append(")");
        return sb.toString();
    }
}
