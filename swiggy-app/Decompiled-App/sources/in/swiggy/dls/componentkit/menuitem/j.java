package in.swiggy.dls.componentkit.menuitem;

import androidx.appcompat.widget.a1;
import in.swiggy.android.dls.theme.ThemeType;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f81075a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.d f81076c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f81077d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f81078e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Integer f81079f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final z f81080g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final o f81081h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Function0 f81082i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.widget.rxcards.viewmodels.rig.h f81083j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.dls.a f81084k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Function0 f81085l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Boolean f81086m;
    public final in.swiggy.android.widget_item_large_dinersone_restaurant.di.a n;
    public final Integer o;
    public final String p;
    public final in.swiggy.dls.componentkit.menuitem.dishtagitem.d q;
    public final n r;
    public final boolean s;
    public final in.swiggy.android.dls.imageloading.d t;
    public final Boolean u;
    public final Boolean v;
    public final Function1 w;
    public final ThemeType x;
    public in.swiggy.dls.componentkit.srp.d y;
    public final Function1 z;

    public j(q qVar, String str, in.swiggy.android.dls.imageloading.d dVar, String str2, List list, Integer num, z zVar, o oVar, Function0 function0, in.swiggy.android.widget.rxcards.viewmodels.rig.h hVar, in.swiggy.android.dls.a aVar, Function0 function1, Boolean bool, in.swiggy.android.widget_item_large_dinersone_restaurant.di.a aVar2, Integer num2, String str3, in.swiggy.dls.componentkit.menuitem.dishtagitem.d dVar2, n nVar, boolean z, in.swiggy.android.dls.imageloading.d dVar3, Boolean bool2, Boolean bool3, Function1 function2, ThemeType themeType, Function1 function3, int i2) {
        Boolean bool4 = (i2 & 2097152) != 0 ? null : bool2;
        Boolean bool5 = (i2 & 4194304) != 0 ? null : bool3;
        Function1 eVar = (i2 & 8388608) != 0 ? new in.swiggy.android.widget.searchsuggestion.nudge.compose.e(21) : function2;
        ThemeType themeType2 = (i2 & 16777216) != 0 ? ThemeType.DEFAULT : themeType;
        Function1 function4 = (i2 & 67108864) != 0 ? null : function3;
        themeType2.getClass();
        this.f81075a = qVar;
        this.b = str;
        this.f81076c = dVar;
        this.f81077d = str2;
        this.f81078e = list;
        this.f81079f = num;
        this.f81080g = zVar;
        this.f81081h = oVar;
        this.f81082i = function0;
        this.f81083j = hVar;
        this.f81084k = aVar;
        this.f81085l = function1;
        this.f81086m = bool;
        this.n = aVar2;
        this.o = num2;
        this.p = str3;
        this.q = dVar2;
        this.r = nVar;
        this.s = z;
        this.t = dVar3;
        this.u = bool4;
        this.v = bool5;
        this.w = eVar;
        this.x = themeType2;
        this.y = null;
        this.z = function4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Intrinsics.e(this.f81075a, jVar.f81075a) && Intrinsics.e(this.b, jVar.b) && Intrinsics.e(this.f81076c, jVar.f81076c) && Intrinsics.e(this.f81077d, jVar.f81077d) && Intrinsics.e(this.f81078e, jVar.f81078e) && Intrinsics.e(this.f81079f, jVar.f81079f) && Intrinsics.e(this.f81080g, jVar.f81080g) && Intrinsics.e(this.f81081h, jVar.f81081h) && Intrinsics.e(this.f81082i, jVar.f81082i) && Intrinsics.e(this.f81083j, jVar.f81083j) && Intrinsics.e(this.f81084k, jVar.f81084k) && Intrinsics.e(this.f81085l, jVar.f81085l) && Intrinsics.e(this.f81086m, jVar.f81086m) && Intrinsics.e(this.n, jVar.n) && Intrinsics.e(this.o, jVar.o) && Intrinsics.e(this.p, jVar.p) && Intrinsics.e(this.q, jVar.q) && Intrinsics.e(this.r, jVar.r) && this.s == jVar.s && Intrinsics.e(this.t, jVar.t) && Intrinsics.e(this.u, jVar.u) && Intrinsics.e(this.v, jVar.v) && Intrinsics.e(this.w, jVar.w) && this.x == jVar.x && Intrinsics.e(this.y, jVar.y) && Intrinsics.e(this.z, jVar.z);
    }

    public final int hashCode() {
        int iHashCode = this.f81075a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        in.swiggy.android.dls.imageloading.d dVar = this.f81076c;
        int iHashCode3 = (iHashCode2 + (dVar == null ? 0 : dVar.hashCode())) * 31;
        String str2 = this.f81077d;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List list = this.f81078e;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        Integer num = this.f81079f;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        z zVar = this.f81080g;
        int iHashCode7 = (iHashCode6 + (zVar == null ? 0 : zVar.hashCode())) * 961;
        o oVar = this.f81081h;
        int iHashCode8 = (iHashCode7 + (oVar == null ? 0 : oVar.f81105a.hashCode())) * 31;
        Function0 function0 = this.f81082i;
        int iHashCode9 = (this.f81084k.hashCode() + ((this.f81083j.hashCode() + ((iHashCode8 + (function0 == null ? 0 : function0.hashCode())) * 31)) * 31)) * 31;
        Function0 function1 = this.f81085l;
        int iHashCode10 = (iHashCode9 + (function1 == null ? 0 : function1.hashCode())) * 31;
        Boolean bool = this.f81086m;
        int iHashCode11 = (this.n.hashCode() + ((iHashCode10 + (bool == null ? 0 : bool.hashCode())) * 31)) * 31;
        Integer num2 = this.o;
        int iHashCode12 = (iHashCode11 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str3 = this.p;
        int iHashCode13 = (iHashCode12 + (str3 == null ? 0 : str3.hashCode())) * 31;
        in.swiggy.dls.componentkit.menuitem.dishtagitem.d dVar2 = this.q;
        int iHashCode14 = (iHashCode13 + (dVar2 == null ? 0 : dVar2.f81047a.hashCode())) * 31;
        n nVar = this.r;
        int iHashCode15 = (this.t.hashCode() + defpackage.w.c((iHashCode14 + (nVar == null ? 0 : nVar.hashCode())) * 31, 31, this.s)) * 31;
        Boolean bool2 = this.u;
        int iHashCode16 = (iHashCode15 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.v;
        int iHashCode17 = (this.x.hashCode() + androidx.activity.a.b((iHashCode16 + (bool3 == null ? 0 : bool3.hashCode())) * 31, 31, this.w)) * 31;
        in.swiggy.dls.componentkit.srp.d dVar3 = this.y;
        int iHashCode18 = (iHashCode17 + (dVar3 == null ? 0 : dVar3.hashCode())) * 31;
        Function1 function2 = this.z;
        return iHashCode18 + (function2 != null ? function2.hashCode() : 0);
    }

    public final String toString() {
        in.swiggy.dls.componentkit.srp.d dVar = this.y;
        StringBuilder sb = new StringBuilder("HorizontalMenuItemDataModel(menuItem=");
        sb.append(this.f81075a);
        sb.append(", imageId=");
        sb.append(this.b);
        sb.append(", imageBuilder=");
        sb.append(this.f81076c);
        sb.append(", struckthroughPrice=");
        sb.append(this.f81077d);
        sb.append(", menuTags=");
        sb.append(this.f81078e);
        sb.append(", quantity=");
        sb.append(this.f81079f);
        sb.append(", rating=");
        sb.append(this.f81080g);
        sb.append(", description=null, hasInfo=");
        sb.append(this.f81081h);
        sb.append(", onClickInfoButton=");
        sb.append(this.f81082i);
        sb.append(", actionButton=");
        sb.append(this.f81083j);
        sb.append(", componentAccessibilityInfo=");
        sb.append(this.f81084k);
        sb.append(", onImageClickListener=");
        sb.append(this.f81085l);
        sb.append(", isUnavailable=");
        sb.append(this.f81086m);
        sb.append(", strokeType=");
        sb.append(this.n);
        sb.append(", width=");
        a1.y(this.o, ", userRating=", this.p, ", dishTagItemDataModel=", sb);
        sb.append(this.q);
        sb.append(", imageBadge=");
        sb.append(this.r);
        sb.append(", considerTagsForHeight=");
        sb.append(this.s);
        sb.append(", badgeImageBuilder=");
        sb.append(this.t);
        sb.append(", hasB1G1OrB2G1Tag=");
        a1.z(sb, this.u, ", itemLevelOfferTagEnabled=", this.v, ", validateOffersVisibilityMismatch=");
        sb.append(this.w);
        sb.append(", themeType=");
        sb.append(this.x);
        sb.append(", dishOfferValueData=");
        sb.append(dVar);
        sb.append(", onToolTipTargetsLocked=");
        sb.append(this.z);
        sb.append(")");
        return sb.toString();
    }
}
