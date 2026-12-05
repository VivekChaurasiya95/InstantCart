package in.swiggy.android.dlsutils.state;

import androidx.camera.camera2.internal.l;
import com.bumptech.glide.d;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dish.dishviewmodels.s;
import in.swiggy.android.dls.compose.superbutton.ButtonElevationConfig;
import in.swiggy.android.dls.compose.superbutton.e;
import in.swiggy.android.dls.compose.superbutton.f;
import in.swiggy.android.dls.compose.superbutton.h;
import in.swiggy.android.dls.compose.superbutton.i;
import in.swiggy.android.dls.compose.superbutton.k;
import in.swiggy.android.dls.compose.superbutton.o;
import in.swiggy.android.dls.compose.superbutton.r;
import in.swiggy.android.dls.compose.superbutton.w;
import in.swiggy.android.dls.compose.superbutton.x;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.foodcartcommons.services.c;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f45340a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final x f45341c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function0 f45342d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final _COROUTINE.a f45343e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c f45344f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final s f45345g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final f f45346h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.instamart_widgets.di.a f45347i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ButtonElevationConfig f45348j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final i f45349k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final d f45350l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final BusinessLine f45351m;
    public final ThemeColorMode n;
    public final AppType o;
    public final ThemeType p;
    public final int q;

    public /* synthetic */ a(String str, String str2, Function0 function0, o oVar, c cVar, s sVar, f fVar, in.swiggy.android.dls.compose.superbutton.s sVar2, d dVar, BusinessLine businessLine, ThemeColorMode themeColorMode, AppType appType, ThemeType themeType, int i2) {
        this(str, str2, w.f44519a, function0, (i2 & 16) != 0 ? new o(null) : oVar, (i2 & 32) != 0 ? k.b : cVar, (i2 & 64) != 0 ? in.swiggy.android.dls.compose.superbutton.a.f44472c : sVar, (i2 & 128) != 0 ? e.f44492a : fVar, (i2 & 256) != 0 ? r.b : sVar2, ButtonElevationConfig.OFF, h.f44504c, (i2 & Barcode.FORMAT_PDF417) != 0 ? in.swiggy.android.dls.cardcontainer.f.n : dVar, (i2 & 4096) != 0 ? BusinessLine.Food : businessLine, (i2 & 8192) != 0 ? ThemeColorMode.Light : themeColorMode, appType, (i2 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? null : themeType, 0);
    }

    public static a a(a aVar, String str, String str2, x xVar, Function0 function0, f fVar, int i2) {
        String str3 = (i2 & 1) != 0 ? aVar.f45340a : str;
        String str4 = (i2 & 2) != 0 ? aVar.b : str2;
        x xVar2 = (i2 & 4) != 0 ? aVar.f45341c : xVar;
        Function0 function1 = (i2 & 8) != 0 ? aVar.f45342d : function0;
        _COROUTINE.a aVar2 = aVar.f45343e;
        c cVar = aVar.f45344f;
        s sVar = aVar.f45345g;
        f fVar2 = (i2 & 128) != 0 ? aVar.f45346h : fVar;
        in.swiggy.android.instamart_widgets.di.a aVar3 = aVar.f45347i;
        ButtonElevationConfig buttonElevationConfig = aVar.f45348j;
        i iVar = aVar.f45349k;
        d dVar = aVar.f45350l;
        BusinessLine businessLine = aVar.f45351m;
        ThemeColorMode themeColorMode = aVar.n;
        AppType appType = aVar.o;
        ThemeType themeType = aVar.p;
        int i3 = aVar.q;
        aVar.getClass();
        str3.getClass();
        str4.getClass();
        xVar2.getClass();
        aVar2.getClass();
        cVar.getClass();
        sVar.getClass();
        fVar2.getClass();
        aVar3.getClass();
        buttonElevationConfig.getClass();
        iVar.getClass();
        businessLine.getClass();
        themeColorMode.getClass();
        appType.getClass();
        return new a(str3, str4, xVar2, function1, aVar2, cVar, sVar, fVar2, aVar3, buttonElevationConfig, iVar, dVar, businessLine, themeColorMode, appType, themeType, i3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f45340a, aVar.f45340a) && Intrinsics.e(this.b, aVar.b) && Intrinsics.e(this.f45341c, aVar.f45341c) && Intrinsics.e(this.f45342d, aVar.f45342d) && Intrinsics.e(this.f45343e, aVar.f45343e) && Intrinsics.e(this.f45344f, aVar.f45344f) && Intrinsics.e(this.f45345g, aVar.f45345g) && Intrinsics.e(this.f45346h, aVar.f45346h) && Intrinsics.e(this.f45347i, aVar.f45347i) && this.f45348j == aVar.f45348j && Intrinsics.e(this.f45349k, aVar.f45349k) && Intrinsics.e(this.f45350l, aVar.f45350l) && this.f45351m == aVar.f45351m && this.n == aVar.n && this.o == aVar.o && this.p == aVar.p && this.q == aVar.q;
    }

    public final int hashCode() {
        int iHashCode = (this.f45341c.hashCode() + defpackage.w.b(this.f45340a.hashCode() * 31, 31, this.b)) * 31;
        Function0 function0 = this.f45342d;
        int iHashCode2 = (this.f45349k.hashCode() + ((this.f45348j.hashCode() + ((this.f45347i.hashCode() + ((this.f45346h.hashCode() + ((this.f45345g.hashCode() + ((this.f45344f.hashCode() + ((this.f45343e.hashCode() + ((iHashCode + (function0 == null ? 0 : function0.hashCode())) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31;
        d dVar = this.f45350l;
        int iHashCode3 = (this.o.hashCode() + ((this.n.hashCode() + ((this.f45351m.hashCode() + ((iHashCode2 + (dVar == null ? 0 : dVar.hashCode())) * 31)) * 31)) * 31)) * 31;
        ThemeType themeType = this.p;
        return Integer.hashCode(this.q) + ((iHashCode3 + (themeType != null ? themeType.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("SuperButtonStateData(label=", this.f45340a, ", actionText=", this.b, ", loaderState=");
        sbW.append(this.f45341c);
        sbW.append(", clickState=");
        sbW.append(this.f45342d);
        sbW.append(", variant=");
        sbW.append(this.f45343e);
        sbW.append(", buttonType=");
        sbW.append(this.f45344f);
        sbW.append(", buttonHeight=");
        sbW.append(this.f45345g);
        sbW.append(", buttonState=");
        sbW.append(this.f45346h);
        sbW.append(", iconConfig=");
        sbW.append(this.f45347i);
        sbW.append(", elevationConfig=");
        sbW.append(this.f45348j);
        sbW.append(", buttonStroke=");
        sbW.append(this.f45349k);
        sbW.append(", cornerRadiusConfig=");
        sbW.append(this.f45350l);
        sbW.append(", businessLine=");
        sbW.append(this.f45351m);
        sbW.append(", themeColorMode=");
        sbW.append(this.n);
        sbW.append(", appType=");
        sbW.append(this.o);
        sbW.append(", themeType=");
        sbW.append(this.p);
        sbW.append(", padding=");
        return l.r(sbW, this.q, ")");
    }

    public a(String str, String str2, x xVar, Function0 function0, _COROUTINE.a aVar, c cVar, s sVar, f fVar, in.swiggy.android.instamart_widgets.di.a aVar2, ButtonElevationConfig buttonElevationConfig, i iVar, d dVar, BusinessLine businessLine, ThemeColorMode themeColorMode, AppType appType, ThemeType themeType, int i2) {
        str.getClass();
        str2.getClass();
        aVar.getClass();
        cVar.getClass();
        sVar.getClass();
        fVar.getClass();
        aVar2.getClass();
        buttonElevationConfig.getClass();
        businessLine.getClass();
        themeColorMode.getClass();
        appType.getClass();
        this.f45340a = str;
        this.b = str2;
        this.f45341c = xVar;
        this.f45342d = function0;
        this.f45343e = aVar;
        this.f45344f = cVar;
        this.f45345g = sVar;
        this.f45346h = fVar;
        this.f45347i = aVar2;
        this.f45348j = buttonElevationConfig;
        this.f45349k = iVar;
        this.f45350l = dVar;
        this.f45351m = businessLine;
        this.n = themeColorMode;
        this.o = appType;
        this.p = themeType;
        this.q = i2;
    }
}
