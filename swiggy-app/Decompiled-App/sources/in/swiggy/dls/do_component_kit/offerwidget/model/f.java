package in.swiggy.dls.do_component_kit.offerwidget.model;

import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.dls.common_component_kit.model.l f82982a;
    public final TextStyle b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextColor f82983c;

    public f(in.swiggy.dls.common_component_kit.model.l lVar, TextStyle textStyle, TextColor textColor) {
        this.f82982a = lVar;
        this.b = textStyle;
        this.f82983c = textColor;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.f82982a, fVar.f82982a) && this.b == fVar.b && this.f82983c == fVar.f82983c;
    }

    public final int hashCode() {
        in.swiggy.dls.common_component_kit.model.l lVar = this.f82982a;
        int iHashCode = (lVar == null ? 0 : lVar.hashCode()) * 31;
        TextStyle textStyle = this.b;
        int iHashCode2 = (iHashCode + (textStyle == null ? 0 : textStyle.hashCode())) * 31;
        TextColor textColor = this.f82983c;
        return iHashCode2 + (textColor != null ? textColor.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OfferPanelHeaderStyling(padding=");
        sb.append(this.f82982a);
        sb.append(", titleStyle=");
        sb.append(this.b);
        sb.append(", titleColor=");
        return o6.p(sb, this.f82983c, ")");
    }
}
