package in.swiggy.android.widget.deal.and.offer.compose.kit;

import android.graphics.drawable.GradientDrawable;
import androidx.appcompat.widget.a1;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.k2;
import in.swiggy.android.widget.compose.kit.l2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class l extends c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f70103c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f70104d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f70105e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextColor f70106f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TextStyleV2 f70107g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f70108h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f70109i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f70110j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f70111k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final List f70112l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final GradientDrawable.Orientation f70113m;
    public final r n;
    public final v o;
    public final m p;
    public final float q;
    public final boolean r;
    public final ThemeColorMode s;
    public final in.swiggy.android.widget.griddishfirst.view.di.a t;
    public final in.swiggy.android.widget.griddishfirst.view.di.a u;

    public l(String str, String str2, boolean z, TextColor textColor, TextStyleV2 textStyleV2, float f2, String str3, boolean z2, ArrayList arrayList, List list, GradientDrawable.Orientation orientation, r rVar, v vVar, m mVar, float f3, boolean z3, ThemeColorMode themeColorMode) {
        k2 k2Var = new k2(1.0f);
        str.getClass();
        textColor.getClass();
        textStyleV2.getClass();
        list.getClass();
        orientation.getClass();
        themeColorMode.getClass();
        this.f70103c = str;
        this.f70104d = str2;
        this.f70105e = z;
        this.f70106f = textColor;
        this.f70107g = textStyleV2;
        this.f70108h = f2;
        this.f70109i = str3;
        this.f70110j = z2;
        this.f70111k = arrayList;
        this.f70112l = list;
        this.f70113m = orientation;
        this.n = rVar;
        this.o = vVar;
        this.p = mVar;
        this.q = f3;
        this.r = z3;
        this.s = themeColorMode;
        this.t = k2Var;
        this.u = l2.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return Intrinsics.e(this.f70103c, lVar.f70103c) && Intrinsics.e(this.f70104d, lVar.f70104d) && this.f70105e == lVar.f70105e && this.f70106f == lVar.f70106f && this.f70107g == lVar.f70107g && Float.compare(this.f70108h, lVar.f70108h) == 0 && Intrinsics.e(this.f70109i, lVar.f70109i) && this.f70110j == lVar.f70110j && Intrinsics.e(this.f70111k, lVar.f70111k) && Intrinsics.e(this.f70112l, lVar.f70112l) && this.f70113m == lVar.f70113m && Intrinsics.e(this.n, lVar.n) && Intrinsics.e(this.o, lVar.o) && Intrinsics.e(this.p, lVar.p) && Float.compare(this.q, lVar.q) == 0 && this.r == lVar.r && this.s == lVar.s && Intrinsics.e(this.t, lVar.t) && Intrinsics.e(this.u, lVar.u);
    }

    public final int hashCode() {
        int iHashCode = (this.n.hashCode() + ((this.f70113m.hashCode() + androidx.camera.camera2.internal.l.d(androidx.activity.a.c(this.f70111k, w.c(w.b(a1.c(this.f70108h, com.swiggy.gandalf.widgets.v2.h.b(this.f70107g, x0.c(this.f70106f, w.c(w.b(this.f70103c.hashCode() * 31, 31, this.f70104d), 31, this.f70105e), 31), 31), 31), 31, this.f70109i), 31, this.f70110j), 31), 31, this.f70112l)) * 31)) * 31;
        v vVar = this.o;
        int iHashCode2 = (iHashCode + (vVar == null ? 0 : vVar.hashCode())) * 31;
        m mVar = this.p;
        return this.u.hashCode() + com.swiggy.gandalf.widgets.v2.h.c(this.t, (this.s.hashCode() + w.c(a1.c(this.q, (iHashCode2 + (mVar != null ? mVar.hashCode() : 0)) * 31, 31), 31, this.r)) * 31, 31);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final Object i() {
        return "do_deal_and_offer";
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return this.u;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f70103c;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a m() {
        return this.t;
    }

    public final String toString() {
        StringBuilder sbW = w.w("DealAndOfferUiItem(id=", this.f70103c, ", headerTitle=", this.f70104d, ", showHeader=");
        sbW.append(this.f70105e);
        sbW.append(", headerTitleColor=");
        sbW.append(this.f70106f);
        sbW.append(", headerTitleStyle=");
        sbW.append(this.f70107g);
        sbW.append(", headerBottomPaddingDp=");
        sbW.append(this.f70108h);
        sbW.append(", addonTitle=");
        androidx.compose.ui.unit.a.A(sbW, this.f70109i, ", showAddonTitle=", this.f70110j, ", addonOffers=");
        sbW.append(this.f70111k);
        sbW.append(", gradientColors=");
        sbW.append(this.f70112l);
        sbW.append(", gradientOrientation=");
        sbW.append(this.f70113m);
        sbW.append(", padding=");
        sbW.append(this.n);
        sbW.append(", tabbedContent=");
        sbW.append(this.o);
        sbW.append(", v3Content=");
        sbW.append(this.p);
        sbW.append(", addonImageSizeDp=");
        com.appsflyer.internal.k.z(sbW, this.q, ", addonImageAlignTop=", this.r, ", themeColorMode=");
        sbW.append(this.s);
        sbW.append(", widthDimension=");
        sbW.append(this.t);
        sbW.append(", heightDimension=");
        sbW.append(this.u);
        sbW.append(")");
        return sbW.toString();
    }
}
