package in.swiggy.dls.giftstore_component_kit.product_item.model;

import androidx.camera.camera2.internal.l;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dls.addbutton.g;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f83366a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f83367c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f83368d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e f83369e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f83370f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.e f83371g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f83372h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Boolean f83373i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final b f83374j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final c f83375k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.dls.componentkit.menuitem.rating.e f83376l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final g f83377m;
    public final ViewTypeConfig n;
    public final ThemeConfig o;
    public final boolean p;
    public final List q;
    public final Function1 r;
    public final Function0 s;

    public d(String str, boolean z, a aVar, int i2, e eVar, String str2, in.swiggy.android.dls.imageloading.e eVar2, String str3, Boolean bool, b bVar, c cVar, in.swiggy.dls.componentkit.menuitem.rating.e eVar3, g gVar, ViewTypeConfig viewTypeConfig, ThemeConfig themeConfig, boolean z2, List list, Function1 function1, Function0 function0) {
        str.getClass();
        aVar.getClass();
        eVar.getClass();
        str2.getClass();
        eVar2.getClass();
        str3.getClass();
        bVar.getClass();
        cVar.getClass();
        gVar.getClass();
        viewTypeConfig.getClass();
        themeConfig.getClass();
        list.getClass();
        this.f83366a = str;
        this.b = z;
        this.f83367c = aVar;
        this.f83368d = i2;
        this.f83369e = eVar;
        this.f83370f = str2;
        this.f83371g = eVar2;
        this.f83372h = str3;
        this.f83373i = bool;
        this.f83374j = bVar;
        this.f83375k = cVar;
        this.f83376l = eVar3;
        this.f83377m = gVar;
        this.n = viewTypeConfig;
        this.o = themeConfig;
        this.p = z2;
        this.q = list;
        this.r = function1;
        this.s = function0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f83366a, dVar.f83366a) && this.b == dVar.b && Intrinsics.e(this.f83367c, dVar.f83367c) && this.f83368d == dVar.f83368d && Intrinsics.e(this.f83369e, dVar.f83369e) && Intrinsics.e(this.f83370f, dVar.f83370f) && Intrinsics.e(this.f83371g, dVar.f83371g) && Intrinsics.e(this.f83372h, dVar.f83372h) && Intrinsics.e(this.f83373i, dVar.f83373i) && Intrinsics.e(this.f83374j, dVar.f83374j) && Intrinsics.e(this.f83375k, dVar.f83375k) && Intrinsics.e(this.f83376l, dVar.f83376l) && Intrinsics.e(this.f83377m, dVar.f83377m) && this.n == dVar.n && this.o == dVar.o && this.p == dVar.p && Intrinsics.e(this.q, dVar.q) && Intrinsics.e(this.r, dVar.r) && Intrinsics.e(this.s, dVar.s);
    }

    public final int hashCode() {
        int iB = w.b(o6.a(w.b((this.f83369e.hashCode() + l.b(this.f83368d, (this.f83367c.hashCode() + w.c(this.f83366a.hashCode() * 31, 31, this.b)) * 31, 31)) * 31, 31, this.f83370f), 31, this.f83371g), 31, this.f83372h);
        Boolean bool = this.f83373i;
        int iHashCode = (this.f83375k.hashCode() + ((this.f83374j.hashCode() + ((iB + (bool == null ? 0 : bool.hashCode())) * 31)) * 31)) * 31;
        in.swiggy.dls.componentkit.menuitem.rating.e eVar = this.f83376l;
        int iD = l.d(w.c((this.o.hashCode() + ((this.n.hashCode() + ((this.f83377m.hashCode() + ((iHashCode + (eVar == null ? 0 : eVar.hashCode())) * 31)) * 31)) * 31)) * 31, 31, this.p), 31, this.q);
        Function1 function1 = this.r;
        int iHashCode2 = (iD + (function1 == null ? 0 : function1.hashCode())) * 31;
        Function0 function0 = this.s;
        return iHashCode2 + (function0 != null ? function0.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbR = com.airbnb.lottie.compose.a.r("ProductCardUiDataModel(id=", this.f83366a, ", inStock=", this.b, ", tag=");
        sbR.append(this.f83367c);
        sbR.append(", dimensionWidth=");
        sbR.append(this.f83368d);
        sbR.append(", productImgBackgroundGradient=");
        sbR.append(this.f83369e);
        sbR.append(", productTitle=");
        sbR.append(this.f83370f);
        sbR.append(", productImageData=");
        sbR.append(this.f83371g);
        sbR.append(", brandName=");
        sbR.append(this.f83372h);
        sbR.append(", isVeg=");
        sbR.append(this.f83373i);
        sbR.append(", pricing=");
        sbR.append(this.f83374j);
        sbR.append(", sla=");
        sbR.append(this.f83375k);
        sbR.append(", rating=");
        sbR.append(this.f83376l);
        sbR.append(", actionButton=");
        sbR.append(this.f83377m);
        sbR.append(", viewTypeConfig=");
        sbR.append(this.n);
        sbR.append(", themeConfig=");
        sbR.append(this.o);
        sbR.append(", isServiceable=");
        sbR.append(this.p);
        sbR.append(", mediaItems=");
        sbR.append(this.q);
        sbR.append(", itemVisibilityHandle=");
        sbR.append(this.r);
        sbR.append(", onVisibilityRefresh=");
        return x0.o(sbR, this.s, ")");
    }
}
