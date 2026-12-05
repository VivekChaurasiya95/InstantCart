package in.swiggy.dls.do_component_kit.floatingProgressWidget.model;

import androidx.camera.camera2.internal.l;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f82881a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f82882c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f82883d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextStyleV2 f82884e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextColor f82885f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f82886g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f82887h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f82888i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f82889j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f82890k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final b f82891l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Float f82892m;
    public final g n;
    public final Function0 o;
    public final Function0 p;
    public final Function0 q;

    public a(float f2, int i2, int i3, String str, TextStyleV2 textStyleV2, TextColor textColor, int i4, String str2, String str3, String str4, int i5, b bVar, Float f3, g gVar, Function0 function0, Function0 function1, Function0 function2) {
        this.f82881a = f2;
        this.b = i2;
        this.f82882c = i3;
        this.f82883d = str;
        this.f82884e = textStyleV2;
        this.f82885f = textColor;
        this.f82886g = i4;
        this.f82887h = str2;
        this.f82888i = str3;
        this.f82889j = str4;
        this.f82890k = i5;
        this.f82891l = bVar;
        this.f82892m = f3;
        this.n = gVar;
        this.o = function0;
        this.p = function1;
        this.q = function2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Float.compare(this.f82881a, aVar.f82881a) == 0 && this.b == aVar.b && this.f82882c == aVar.f82882c && Intrinsics.e(this.f82883d, aVar.f82883d) && this.f82884e == aVar.f82884e && this.f82885f == aVar.f82885f && this.f82886g == aVar.f82886g && Intrinsics.e(this.f82887h, aVar.f82887h) && Intrinsics.e(this.f82888i, aVar.f82888i) && Intrinsics.e(this.f82889j, aVar.f82889j) && this.f82890k == aVar.f82890k && Intrinsics.e(this.f82891l, aVar.f82891l) && Intrinsics.e(this.f82892m, aVar.f82892m) && Intrinsics.e(this.n, aVar.n) && this.o.equals(aVar.o) && this.p.equals(aVar.p) && this.q.equals(aVar.q);
    }

    public final int hashCode() {
        int iB = l.b(this.f82882c, l.b(this.b, Float.hashCode(this.f82881a) * 31, 31), 31);
        String str = this.f82883d;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        TextStyleV2 textStyleV2 = this.f82884e;
        int iHashCode2 = (iHashCode + (textStyleV2 == null ? 0 : textStyleV2.hashCode())) * 31;
        TextColor textColor = this.f82885f;
        int iB2 = l.b(this.f82886g, (iHashCode2 + (textColor == null ? 0 : textColor.hashCode())) * 31, 31);
        String str2 = this.f82887h;
        int iHashCode3 = (iB2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f82888i;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f82889j;
        int iB3 = l.b(this.f82890k, (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31, 31);
        b bVar = this.f82891l;
        int iHashCode5 = (iB3 + (bVar == null ? 0 : bVar.hashCode())) * 31;
        Float f2 = this.f82892m;
        int iHashCode6 = (iHashCode5 + (f2 == null ? 0 : f2.hashCode())) * 31;
        g gVar = this.n;
        return this.q.hashCode() + androidx.activity.a.e(this.p, androidx.activity.a.e(this.o, (iHashCode6 + (gVar != null ? gVar.hashCode() : 0)) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FloatingProgressButtonUiModel(time=");
        sb.append(this.f82881a);
        sb.append(", minProgress=");
        sb.append(this.b);
        sb.append(", maxProgress=");
        androidx.compose.ui.unit.a.x(sb, this.f82882c, ", text=", this.f82883d, ", textStyle=");
        j4.s(this.f82885f, this.f82884e, ", textColor=", ", diameter=", sb);
        androidx.compose.ui.unit.a.x(sb, this.f82886g, ", centerIconUrl=", this.f82887h, ", strokeDefaultColor=");
        androidx.compose.ui.unit.a.z(sb, this.f82888i, ", strokeProgressColor=", this.f82889j, ", strokeWidth=");
        sb.append(this.f82890k);
        sb.append(", secondaryButton=");
        sb.append(this.f82891l);
        sb.append(", secondaryButtonDismissDelaySeconds=");
        sb.append(this.f82892m);
        sb.append(", containerStyle=");
        sb.append(this.n);
        sb.append(", onComplete=");
        x0.C(sb, this.o, ", onCancel=", this.p, ", onSecondaryButtonDismissed=");
        return x0.o(sb, this.q, ")");
    }
}
