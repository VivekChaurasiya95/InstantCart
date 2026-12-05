package in.swiggy.android.widget.adaptive.restaurant.chiclet.compose.kit;

import androidx.appcompat.widget.a1;
import com.swiggy.assure.v1.x0;
import com.swiggy.gandalf.widgets.v2.h;
import defpackage.w;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dagger.n0;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.widget.compose.kit.ComposeItemTheme;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.l2;
import in.swiggy.dls.componentkit.restaurantlist.enums.RatingAssetBracket;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.e0;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends c2 {
    public final TextColor A;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f68738c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f68739d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f68740e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f68741f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f68742g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f68743h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final RatingAssetBracket f68744i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f68745j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f68746k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f68747l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.a f68748m;
    public final in.swiggy.dls.componentkit.overlay.d n;
    public final boolean o;
    public final boolean p;
    public final Integer q;
    public final Integer r;
    public final boolean s;
    public final e0 t;
    public final ComposeItemTheme u;
    public final TextColor v;
    public final TextColor w;
    public final TextColor x;
    public final boolean y;
    public final IconColor z;

    public c(String str, in.swiggy.android.widget.griddishfirst.view.di.a aVar, in.swiggy.android.widget.griddishfirst.view.di.a aVar2, String str2, String str3, RatingAssetBracket ratingAssetBracket, String str4, String str5, String str6, in.swiggy.android.dls.imageloading.a aVar3, in.swiggy.dls.componentkit.overlay.d dVar, boolean z, boolean z2, Integer num, Integer num2, boolean z3, e0 e0Var, ComposeItemTheme composeItemTheme, TextColor textColor, boolean z4, IconColor iconColor) {
        TextColor textColor2 = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
        TextColor textColor3 = TextColor.TEXT_COLOR_MED_EMPHASIS;
        str2.getClass();
        ratingAssetBracket.getClass();
        str6.getClass();
        composeItemTheme.getClass();
        textColor2.getClass();
        textColor2.getClass();
        textColor.getClass();
        iconColor.getClass();
        textColor3.getClass();
        this.f68738c = str;
        this.f68739d = aVar;
        this.f68740e = l2.b;
        this.f68741f = aVar2;
        this.f68742g = str2;
        this.f68743h = str3;
        this.f68744i = ratingAssetBracket;
        this.f68745j = str4;
        this.f68746k = str5;
        this.f68747l = str6;
        this.f68748m = aVar3;
        this.n = dVar;
        this.o = z;
        this.p = z2;
        this.q = num;
        this.r = num2;
        this.s = z3;
        this.t = e0Var;
        this.u = composeItemTheme;
        this.v = textColor2;
        this.w = textColor2;
        this.x = textColor;
        this.y = z4;
        this.z = iconColor;
        this.A = textColor3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f68738c, cVar.f68738c) && Intrinsics.e(this.f68739d, cVar.f68739d) && Intrinsics.e(this.f68740e, cVar.f68740e) && Intrinsics.e(this.f68741f, cVar.f68741f) && Intrinsics.e(this.f68742g, cVar.f68742g) && Intrinsics.e(this.f68743h, cVar.f68743h) && this.f68744i == cVar.f68744i && Intrinsics.e(this.f68745j, cVar.f68745j) && Intrinsics.e(this.f68746k, cVar.f68746k) && Intrinsics.e(this.f68747l, cVar.f68747l) && Intrinsics.e(this.f68748m, cVar.f68748m) && Intrinsics.e(this.n, cVar.n) && this.o == cVar.o && this.p == cVar.p && Intrinsics.e(this.q, cVar.q) && Intrinsics.e(this.r, cVar.r) && this.s == cVar.s && Intrinsics.e(this.t, cVar.t) && this.u == cVar.u && this.v == cVar.v && this.w == cVar.w && this.x == cVar.x && this.y == cVar.y && this.z == cVar.z && this.A == cVar.A;
    }

    public final int hashCode() {
        int iB = w.b((this.f68744i.hashCode() + w.b(w.b(h.c(this.f68741f, h.c(this.f68740e, h.c(this.f68739d, this.f68738c.hashCode() * 31, 31), 31), 31), 31, this.f68742g), 31, this.f68743h)) * 31, 31, this.f68745j);
        String str = this.f68746k;
        int iB2 = x0.b(this.f68748m, w.b((iB + (str == null ? 0 : str.hashCode())) * 31, 31, this.f68747l), 31);
        in.swiggy.dls.componentkit.overlay.d dVar = this.n;
        int iC = w.c(w.c((iB2 + (dVar == null ? 0 : dVar.f81472a.hashCode())) * 31, 31, this.o), 31, this.p);
        Integer num = this.q;
        int iHashCode = (iC + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.r;
        return this.A.hashCode() + ((this.z.hashCode() + w.c(x0.c(this.x, x0.c(this.w, x0.c(this.v, (this.u.hashCode() + h.e(this.t, w.c((iHashCode + (num2 != null ? num2.hashCode() : 0)) * 31, 31, this.s), 31)) * 31, 31), 31), 31), 31, this.y)) * 31);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return this.f68740e;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f68738c;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a m() {
        return this.f68739d;
    }

    public final String toString() {
        StringBuilder sbW = n0.w("AdaptiveRestaurantChicletUiItem(id=", this.f68738c, ", widthDimension=", this.f68739d, ", heightDimension=");
        sbW.append(this.f68740e);
        sbW.append(", imageHeightDimension=");
        sbW.append(this.f68741f);
        sbW.append(", title=");
        androidx.compose.ui.unit.a.z(sbW, this.f68742g, ", rating=", this.f68743h, ", ratingAssetBracket=");
        sbW.append(this.f68744i);
        sbW.append(", slaText=");
        sbW.append(this.f68745j);
        sbW.append(", cuisine=");
        androidx.compose.ui.unit.a.z(sbW, this.f68746k, ", assetId=", this.f68747l, ", imageBuilder=");
        sbW.append(this.f68748m);
        sbW.append(", offerData=");
        sbW.append(this.n);
        sbW.append(", isPromoted=");
        com.airbnb.lottie.compose.a.A(sbW, this.o, ", showOneBadge=", this.p, ", oneBadgeDrawableRes=");
        a1.A(sbW, this.q, ", oneBadgeBackgroundRes=", this.r, ", showFavouriteIcon=");
        sbW.append(this.s);
        sbW.append(", isFavorite=");
        sbW.append(this.t);
        sbW.append(", theme=");
        sbW.append(this.u);
        sbW.append(", titleTextColor=");
        sbW.append(this.v);
        sbW.append(", metaTextColor=");
        x0.B(sbW, this.w, ", slaTextColor=", this.x, ", showExpressSlaIcon=");
        sbW.append(this.y);
        sbW.append(", slaIconTint=");
        sbW.append(this.z);
        sbW.append(", cuisineTextColor=");
        return o6.p(sbW, this.A, ")");
    }
}
