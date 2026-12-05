package in.swiggy.dls.do_component_kit.offerwidget.model;

import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.dls.common_component_kit.model.t;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f82957a;
    public final in.swiggy.android.dls.imageloading.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextColor f82958c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextStyleV2 f82959d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final t f82960e;

    public c(String str, in.swiggy.android.dls.imageloading.e eVar, TextColor textColor, TextStyleV2 textStyleV2, t tVar) {
        this.f82957a = str;
        this.b = eVar;
        this.f82958c = textColor;
        this.f82959d = textStyleV2;
        this.f82960e = tVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f82957a, cVar.f82957a) && this.b.equals(cVar.b) && this.f82958c == cVar.f82958c && this.f82959d == cVar.f82959d && this.f82960e.equals(cVar.f82960e);
    }

    public final int hashCode() {
        String str = this.f82957a;
        int iA = o6.a((str == null ? 0 : str.hashCode()) * 31, 31, this.b);
        TextColor textColor = this.f82958c;
        int iHashCode = (iA + (textColor == null ? 0 : textColor.hashCode())) * 961;
        TextStyleV2 textStyleV2 = this.f82959d;
        return this.f82960e.hashCode() + ((iHashCode + (textStyleV2 != null ? textStyleV2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OfferCallout(text=");
        sb.append(this.f82957a);
        sb.append(", logo=");
        sb.append(this.b);
        sb.append(", textColor=");
        in.swiggy.android.widget.deal.and.offer.compose.kit.b.e(this.f82958c, this.f82959d, ", gradientStyle=null, textFont=", ", timer=", sb);
        sb.append(this.f82960e);
        sb.append(")");
        return sb.toString();
    }
}
