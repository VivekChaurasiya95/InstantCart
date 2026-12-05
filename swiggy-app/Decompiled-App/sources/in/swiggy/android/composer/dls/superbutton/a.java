package in.swiggy.android.composer.dls.superbutton;

import in.swiggy.android.dish.dishviewmodels.s;
import in.swiggy.android.dls.compose.superbutton.ButtonElevationConfig;
import in.swiggy.android.dls.compose.superbutton.e;
import in.swiggy.android.dls.compose.superbutton.f;
import in.swiggy.android.dls.compose.superbutton.o;
import in.swiggy.android.dls.compose.superbutton.w;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.foodcartcommons.services.c;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f37780a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f37781c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final w f37782d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final _COROUTINE.a f37783e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c f37784f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final s f37785g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final f f37786h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ButtonElevationConfig f37787i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.instamart_widgets.di.a f37788j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ThemeColorMode f37789k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Function0 f37790l;

    public a(String str, String str2, o oVar, c cVar, in.swiggy.android.dls.compose.superbutton.s sVar, ThemeColorMode themeColorMode, Function0 function0, int i2) {
        ButtonElevationConfig buttonElevationConfig = ButtonElevationConfig.OFF;
        themeColorMode = (i2 & 1024) != 0 ? ThemeColorMode.Light : themeColorMode;
        buttonElevationConfig.getClass();
        themeColorMode.getClass();
        this.f37780a = str;
        this.b = str2;
        this.f37781c = "";
        this.f37782d = w.f44519a;
        this.f37783e = oVar;
        this.f37784f = cVar;
        this.f37785g = in.swiggy.android.dls.compose.superbutton.a.f44472c;
        this.f37786h = e.f44492a;
        this.f37787i = buttonElevationConfig;
        this.f37788j = sVar;
        this.f37789k = themeColorMode;
        this.f37790l = function0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f37780a, aVar.f37780a) && Intrinsics.e(this.b, aVar.b) && Intrinsics.e(this.f37781c, aVar.f37781c) && Intrinsics.e(this.f37782d, aVar.f37782d) && Intrinsics.e(this.f37783e, aVar.f37783e) && Intrinsics.e(this.f37784f, aVar.f37784f) && Intrinsics.e(this.f37785g, aVar.f37785g) && Intrinsics.e(this.f37786h, aVar.f37786h) && this.f37787i == aVar.f37787i && Intrinsics.e(this.f37788j, aVar.f37788j) && this.f37789k == aVar.f37789k && Intrinsics.e(this.f37790l, aVar.f37790l);
    }

    public final int hashCode() {
        int iHashCode = (this.f37789k.hashCode() + ((this.f37788j.hashCode() + ((this.f37787i.hashCode() + ((this.f37786h.hashCode() + ((this.f37785g.hashCode() + ((this.f37784f.hashCode() + ((this.f37783e.hashCode() + ((this.f37782d.hashCode() + defpackage.w.b(defpackage.w.b(this.f37780a.hashCode() * 31, 31, this.b), 31, this.f37781c)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31;
        Function0 function0 = this.f37790l;
        return iHashCode + (function0 == null ? 0 : function0.hashCode());
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("SuperButtonState(label=", this.f37780a, ", actionText=", this.b, ", testTagText=");
        sbW.append(this.f37781c);
        sbW.append(", loaderState=");
        sbW.append(this.f37782d);
        sbW.append(", variant=");
        sbW.append(this.f37783e);
        sbW.append(", buttonType=");
        sbW.append(this.f37784f);
        sbW.append(", buttonHeight=");
        sbW.append(this.f37785g);
        sbW.append(", buttonState=");
        sbW.append(this.f37786h);
        sbW.append(", elevationConfig=");
        sbW.append(this.f37787i);
        sbW.append(", iconConfig=");
        sbW.append(this.f37788j);
        sbW.append(", themeColorMode=");
        sbW.append(this.f37789k);
        sbW.append(", clickState=");
        sbW.append(this.f37790l);
        sbW.append(")");
        return sbW.toString();
    }
}
