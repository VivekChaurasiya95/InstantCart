package in.swiggy.android.dls.compose.superbutton;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final _COROUTINE.a f44520a;
    public final in.swiggy.android.foodcartcommons.services.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.dish.dishviewmodels.s f44521c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f f44522d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final x f44523e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.instamart_widgets.di.a f44524f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ButtonElevationConfig f44525g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f44526h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f44527i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final i f44528j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final com.bumptech.glide.d f44529k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Function0 f44530l;

    public y(_COROUTINE.a aVar, in.swiggy.android.foodcartcommons.services.c cVar, in.swiggy.android.dish.dishviewmodels.s sVar, f fVar, x xVar, in.swiggy.android.instamart_widgets.di.a aVar2, ButtonElevationConfig buttonElevationConfig, String str, String str2, i iVar, com.bumptech.glide.d dVar, Function0 function0) {
        aVar.getClass();
        cVar.getClass();
        sVar.getClass();
        fVar.getClass();
        xVar.getClass();
        aVar2.getClass();
        buttonElevationConfig.getClass();
        str.getClass();
        iVar.getClass();
        this.f44520a = aVar;
        this.b = cVar;
        this.f44521c = sVar;
        this.f44522d = fVar;
        this.f44523e = xVar;
        this.f44524f = aVar2;
        this.f44525g = buttonElevationConfig;
        this.f44526h = str;
        this.f44527i = str2;
        this.f44528j = iVar;
        this.f44529k = dVar;
        this.f44530l = function0;
    }

    public static y a(y yVar, o oVar, f fVar, x xVar, String str, String str2, int i2) {
        _COROUTINE.a aVar = (i2 & 1) != 0 ? yVar.f44520a : oVar;
        in.swiggy.android.foodcartcommons.services.c cVar = yVar.b;
        in.swiggy.android.dish.dishviewmodels.s sVar = yVar.f44521c;
        f fVar2 = (i2 & 8) != 0 ? yVar.f44522d : fVar;
        x xVar2 = (i2 & 16) != 0 ? yVar.f44523e : xVar;
        in.swiggy.android.instamart_widgets.di.a aVar2 = yVar.f44524f;
        ButtonElevationConfig buttonElevationConfig = yVar.f44525g;
        String str3 = (i2 & 128) != 0 ? yVar.f44526h : str;
        String str4 = (i2 & 256) != 0 ? yVar.f44527i : str2;
        i iVar = yVar.f44528j;
        com.bumptech.glide.d dVar = yVar.f44529k;
        Function0 function0 = yVar.f44530l;
        yVar.getClass();
        aVar.getClass();
        cVar.getClass();
        sVar.getClass();
        fVar2.getClass();
        xVar2.getClass();
        aVar2.getClass();
        buttonElevationConfig.getClass();
        str3.getClass();
        iVar.getClass();
        return new y(aVar, cVar, sVar, fVar2, xVar2, aVar2, buttonElevationConfig, str3, str4, iVar, dVar, function0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return Intrinsics.e(this.f44520a, yVar.f44520a) && Intrinsics.e(this.b, yVar.b) && Intrinsics.e(this.f44521c, yVar.f44521c) && Intrinsics.e(this.f44522d, yVar.f44522d) && Intrinsics.e(this.f44523e, yVar.f44523e) && Intrinsics.e(this.f44524f, yVar.f44524f) && this.f44525g == yVar.f44525g && Intrinsics.e(this.f44526h, yVar.f44526h) && Intrinsics.e(this.f44527i, yVar.f44527i) && Intrinsics.e(this.f44528j, yVar.f44528j) && Intrinsics.e(this.f44529k, yVar.f44529k) && Intrinsics.e(this.f44530l, yVar.f44530l);
    }

    public final int hashCode() {
        int iB = defpackage.w.b((this.f44525g.hashCode() + ((this.f44524f.hashCode() + ((this.f44523e.hashCode() + ((this.f44522d.hashCode() + ((this.f44521c.hashCode() + ((this.b.hashCode() + (this.f44520a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31, 31, this.f44526h);
        String str = this.f44527i;
        int iHashCode = (this.f44528j.hashCode() + ((iB + (str == null ? 0 : str.hashCode())) * 31)) * 31;
        com.bumptech.glide.d dVar = this.f44529k;
        int iHashCode2 = (iHashCode + (dVar == null ? 0 : dVar.hashCode())) * 31;
        Function0 function0 = this.f44530l;
        return iHashCode2 + (function0 != null ? function0.hashCode() : 0);
    }

    public final String toString() {
        return "SuperButtonDataModel(variant=" + this.f44520a + ", buttonType=" + this.b + ", buttonHeight=" + this.f44521c + ", buttonState=" + this.f44522d + ", loaderType=" + this.f44523e + ", iconConfig=" + this.f44524f + ", elevationConfig=" + this.f44525g + ", label=" + this.f44526h + ", actionText=" + this.f44527i + ", buttonStroke=" + this.f44528j + ", cornerRadiusConfig=" + this.f44529k + ", onClick=" + this.f44530l + ")";
    }

    public /* synthetic */ y(_COROUTINE.a aVar, in.swiggy.android.foodcartcommons.services.c cVar, in.swiggy.android.dish.dishviewmodels.s sVar, f fVar, x xVar, in.swiggy.android.instamart_widgets.di.a aVar2, ButtonElevationConfig buttonElevationConfig, String str, String str2, i iVar, Function0 function0, int i2) {
        this(aVar, cVar, sVar, fVar, xVar, aVar2, buttonElevationConfig, str, (i2 & 256) != 0 ? null : str2, (i2 & 512) != 0 ? h.f44504c : iVar, (com.bumptech.glide.d) null, function0);
    }
}
