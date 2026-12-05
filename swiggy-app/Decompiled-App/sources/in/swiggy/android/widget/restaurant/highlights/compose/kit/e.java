package in.swiggy.android.widget.restaurant.highlights.compose.kit;

import androidx.camera.camera2.internal.l;
import com.swiggy.assure.v1.x0;
import com.swiggy.gandalf.widgets.v2.h;
import defpackage.w;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.k2;
import in.swiggy.android.widget.compose.kit.l2;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class e extends c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f77288c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f77289d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextColor f77290e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextStyleV2 f77291f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f77292g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f77293h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f77294i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final TextColor f77295j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final TextStyleV2 f77296k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ThemeColorMode f77297l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f77298m;
    public final in.swiggy.android.widget.griddishfirst.view.di.a n;

    public e(String str, String str2, TextColor textColor, TextStyleV2 textStyleV2, boolean z, int i2, ArrayList arrayList, TextColor textColor2, TextStyleV2 textStyleV3, ThemeColorMode themeColorMode) {
        k2 k2Var = new k2(1.0f);
        str2.getClass();
        textColor.getClass();
        textStyleV2.getClass();
        textColor2.getClass();
        textStyleV3.getClass();
        themeColorMode.getClass();
        this.f77288c = str;
        this.f77289d = str2;
        this.f77290e = textColor;
        this.f77291f = textStyleV2;
        this.f77292g = z;
        this.f77293h = i2;
        this.f77294i = arrayList;
        this.f77295j = textColor2;
        this.f77296k = textStyleV3;
        this.f77297l = themeColorMode;
        this.f77298m = k2Var;
        this.n = l2.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.f77288c, eVar.f77288c) && Intrinsics.e(this.f77289d, eVar.f77289d) && this.f77290e == eVar.f77290e && this.f77291f == eVar.f77291f && this.f77292g == eVar.f77292g && this.f77293h == eVar.f77293h && Intrinsics.e(this.f77294i, eVar.f77294i) && this.f77295j == eVar.f77295j && this.f77296k == eVar.f77296k && this.f77297l == eVar.f77297l && Intrinsics.e(this.f77298m, eVar.f77298m) && Intrinsics.e(this.n, eVar.n);
    }

    public final int hashCode() {
        return this.n.hashCode() + h.c(this.f77298m, (this.f77297l.hashCode() + h.b(this.f77296k, x0.c(this.f77295j, androidx.activity.a.c(this.f77294i, l.b(this.f77293h, w.c(h.b(this.f77291f, x0.c(this.f77290e, w.b(this.f77288c.hashCode() * 31, 31, this.f77289d), 31), 31), 31, this.f77292g), 31), 31), 31), 31)) * 31, 31);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final Object i() {
        return "do_restaurant_highlights";
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return this.n;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f77288c;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a m() {
        return this.f77298m;
    }

    public final String toString() {
        StringBuilder sbW = w.w("RestaurantHighlightsUiItem(id=", this.f77288c, ", title=", this.f77289d, ", titleColor=");
        in.swiggy.android.widget.deal.and.offer.compose.kit.b.e(this.f77290e, this.f77291f, ", titleStyle=", ", showTitle=", sbW);
        h.C(sbW, this.f77292g, ", rowCount=", this.f77293h, ", items=");
        sbW.append(this.f77294i);
        sbW.append(", itemInfoColor=");
        sbW.append(this.f77295j);
        sbW.append(", itemInfoStyle=");
        sbW.append(this.f77296k);
        sbW.append(", themeColorMode=");
        sbW.append(this.f77297l);
        sbW.append(", widthDimension=");
        sbW.append(this.f77298m);
        sbW.append(", heightDimension=");
        sbW.append(this.n);
        sbW.append(")");
        return sbW.toString();
    }
}
