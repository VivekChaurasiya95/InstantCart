package in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots;

import com.swiggy.assure.v1.x0;
import in.swiggy.android.dls.cardcontainer.CardThemeColor;
import in.swiggy.android.dls.cardcontainer.p;
import in.swiggy.android.dls.textview.TextColor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p f82543a;
    public final CardThemeColor b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextColor f82544c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextColor f82545d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextColor f82546e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final CardThemeColor f82547f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final CardThemeColor f82548g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Float f82549h;

    public d(p pVar, CardThemeColor cardThemeColor, TextColor textColor, TextColor textColor2, TextColor textColor3, CardThemeColor cardThemeColor2, CardThemeColor cardThemeColor3, Float f2) {
        cardThemeColor.getClass();
        textColor.getClass();
        textColor2.getClass();
        cardThemeColor2.getClass();
        this.f82543a = pVar;
        this.b = cardThemeColor;
        this.f82544c = textColor;
        this.f82545d = textColor2;
        this.f82546e = textColor3;
        this.f82547f = cardThemeColor2;
        this.f82548g = cardThemeColor3;
        this.f82549h = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f82543a.equals(dVar.f82543a) && this.b == dVar.b && this.f82544c == dVar.f82544c && this.f82545d == dVar.f82545d && this.f82546e == dVar.f82546e && this.f82547f == dVar.f82547f && this.f82548g == dVar.f82548g && Intrinsics.e(this.f82549h, dVar.f82549h);
    }

    public final int hashCode() {
        int iC = x0.c(this.f82545d, x0.c(this.f82544c, (this.b.hashCode() + (this.f82543a.hashCode() * 31)) * 31, 31), 31);
        TextColor textColor = this.f82546e;
        int iHashCode = (this.f82547f.hashCode() + ((iC + (textColor == null ? 0 : textColor.hashCode())) * 31)) * 31;
        CardThemeColor cardThemeColor = this.f82548g;
        int iHashCode2 = (iHashCode + (cardThemeColor == null ? 0 : cardThemeColor.hashCode())) * 31;
        Float f2 = this.f82549h;
        return iHashCode2 + (f2 != null ? f2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BuyDealStylesDataModel(borderColor=");
        sb.append(this.f82543a);
        sb.append(", backgroundColor=");
        sb.append(this.b);
        sb.append(", textColor=");
        x0.B(sb, this.f82544c, ", secondaryTextColor=", this.f82545d, ", subtextColor=");
        sb.append(this.f82546e);
        sb.append(", subtextBackgroundColor=");
        sb.append(this.f82547f);
        sb.append(", radioButtonColor=");
        sb.append(this.f82548g);
        sb.append(", backgroundColorOpacity=");
        sb.append(this.f82549h);
        sb.append(")");
        return sb.toString();
    }
}
