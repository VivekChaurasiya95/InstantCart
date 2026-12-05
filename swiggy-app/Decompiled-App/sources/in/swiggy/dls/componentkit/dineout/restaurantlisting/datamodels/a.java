package in.swiggy.dls.componentkit.dineout.restaurantlisting.datamodels;

import androidx.camera.camera2.internal.l;
import com.swiggy.gandalf.widgets.v2.h;
import in.swiggy.android.dls.imageloading.e;
import in.swiggy.android.dls.textview.TextColor;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f80885a;
    public final TextColor b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f80886c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f80887d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f80888e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f80889f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final e f80890g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.dls.common_component_kit.model.tooltip.a f80891h;

    public /* synthetic */ a(String str, TextColor textColor, String str2, List list, int i2, String str3, e eVar, int i3) {
        this(str, textColor, str2, list, i2, str3, (i3 & 64) != 0 ? null : eVar, (in.swiggy.dls.common_component_kit.model.tooltip.a) null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f80885a, aVar.f80885a) && this.b == aVar.b && Intrinsics.e(this.f80886c, aVar.f80886c) && Intrinsics.e(this.f80887d, aVar.f80887d) && this.f80888e == aVar.f80888e && Intrinsics.e(this.f80889f, aVar.f80889f) && Intrinsics.e(this.f80890g, aVar.f80890g) && Intrinsics.e(this.f80891h, aVar.f80891h);
    }

    public final int hashCode() {
        String str = this.f80885a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        TextColor textColor = this.b;
        int iHashCode2 = (iHashCode + (textColor == null ? 0 : textColor.hashCode())) * 31;
        String str2 = this.f80886c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List list = this.f80887d;
        int iB = l.b(this.f80888e, (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31, 31);
        String str3 = this.f80889f;
        int iHashCode4 = (iB + (str3 == null ? 0 : str3.hashCode())) * 31;
        e eVar = this.f80890g;
        int iHashCode5 = (iHashCode4 + (eVar == null ? 0 : eVar.hashCode())) * 31;
        in.swiggy.dls.common_component_kit.model.tooltip.a aVar = this.f80891h;
        return iHashCode5 + (aVar != null ? aVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbS = h.s("RibbonStripDataModel(title=", this.f80885a, ", textColour=", this.b, ", bgColour=");
        androidx.activity.a.A(sbS, this.f80886c, ", gradientColors=", this.f80887d, ", gradientAngle=");
        androidx.compose.ui.unit.a.x(sbS, this.f80888e, ", imageId=", this.f80889f, ", primaryBadge=");
        sbS.append(this.f80890g);
        sbS.append(", tooltipV2Entity=");
        sbS.append(this.f80891h);
        sbS.append(")");
        return sbS.toString();
    }

    public a(String str, TextColor textColor, String str2, List list, int i2, String str3, e eVar, in.swiggy.dls.common_component_kit.model.tooltip.a aVar) {
        this.f80885a = str;
        this.b = textColor;
        this.f80886c = str2;
        this.f80887d = list;
        this.f80888e = i2;
        this.f80889f = str3;
        this.f80890g = eVar;
        this.f80891h = aVar;
    }
}
