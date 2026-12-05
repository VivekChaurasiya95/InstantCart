package in.swiggy.dls.componentkit.menuitem;

import android.text.Spanned;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f81113a;
    public final Spanned b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final DietaryClassification f81114c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Spanned f81115d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f81116e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Float f81117f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f81118g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f81119h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.dls.componentkit.menuitem.rating.e f81120i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final z f81121j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final MenuItemOfferCategory f81122k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f81123l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f81124m;
    public final v n;
    public final int o;

    public /* synthetic */ q(String str, Spanned spanned, DietaryClassification dietaryClassification, Spanned spanned2, ArrayList arrayList, Float f2, String str2, String str3, in.swiggy.dls.componentkit.menuitem.rating.e eVar, z zVar, MenuItemOfferCategory menuItemOfferCategory, String str4, String str5, v vVar, int i2, int i3) {
        this(str, spanned, dietaryClassification, (i3 & 8) != 0 ? null : spanned2, (i3 & 16) != 0 ? null : arrayList, (i3 & 32) != 0 ? null : f2, (i3 & 64) != 0 ? null : str2, (i3 & 128) != 0 ? null : str3, (i3 & 512) != 0 ? null : eVar, (i3 & Barcode.FORMAT_PDF417) != 0 ? null : zVar, menuItemOfferCategory, str4, str5, (32768 & i3) != 0 ? null : vVar, (i3 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? 0 : i2);
    }

    public static q a(q qVar, Spanned spanned) {
        String str = qVar.f81113a;
        DietaryClassification dietaryClassification = qVar.f81114c;
        Spanned spanned2 = qVar.f81115d;
        List list = qVar.f81116e;
        Float f2 = qVar.f81117f;
        String str2 = qVar.f81118g;
        String str3 = qVar.f81119h;
        qVar.getClass();
        in.swiggy.dls.componentkit.menuitem.rating.e eVar = qVar.f81120i;
        qVar.getClass();
        z zVar = qVar.f81121j;
        MenuItemOfferCategory menuItemOfferCategory = qVar.f81122k;
        String str4 = qVar.f81123l;
        String str5 = qVar.f81124m;
        v vVar = qVar.n;
        int i2 = qVar.o;
        qVar.getClass();
        str.getClass();
        dietaryClassification.getClass();
        return new q(str, spanned, dietaryClassification, spanned2, list, f2, str2, str3, eVar, zVar, menuItemOfferCategory, str4, str5, vVar, i2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return Intrinsics.e(this.f81113a, qVar.f81113a) && Intrinsics.e(this.b, qVar.b) && this.f81114c == qVar.f81114c && Intrinsics.e(this.f81115d, qVar.f81115d) && Intrinsics.e(this.f81116e, qVar.f81116e) && Intrinsics.e(this.f81117f, qVar.f81117f) && Intrinsics.e(this.f81118g, qVar.f81118g) && Intrinsics.e(this.f81119h, qVar.f81119h) && Intrinsics.e(this.f81120i, qVar.f81120i) && Intrinsics.e(this.f81121j, qVar.f81121j) && this.f81122k == qVar.f81122k && Intrinsics.e(this.f81123l, qVar.f81123l) && Intrinsics.e(this.f81124m, qVar.f81124m) && Intrinsics.e(this.n, qVar.n) && this.o == qVar.o;
    }

    public final int hashCode() {
        int iHashCode = this.f81113a.hashCode() * 31;
        Spanned spanned = this.b;
        int iHashCode2 = (this.f81114c.hashCode() + ((iHashCode + (spanned == null ? 0 : spanned.hashCode())) * 31)) * 31;
        Spanned spanned2 = this.f81115d;
        int iHashCode3 = (iHashCode2 + (spanned2 == null ? 0 : spanned2.hashCode())) * 31;
        List list = this.f81116e;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        Float f2 = this.f81117f;
        int iHashCode5 = (iHashCode4 + (f2 == null ? 0 : f2.hashCode())) * 31;
        String str = this.f81118g;
        int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f81119h;
        int iC = defpackage.w.c((iHashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31, 31, false);
        in.swiggy.dls.componentkit.menuitem.rating.e eVar = this.f81120i;
        int iHashCode7 = (iC + (eVar == null ? 0 : eVar.hashCode())) * 961;
        z zVar = this.f81121j;
        int iHashCode8 = (iHashCode7 + (zVar == null ? 0 : zVar.hashCode())) * 31;
        MenuItemOfferCategory menuItemOfferCategory = this.f81122k;
        int iHashCode9 = (iHashCode8 + (menuItemOfferCategory == null ? 0 : menuItemOfferCategory.hashCode())) * 31;
        String str3 = this.f81123l;
        int iHashCode10 = (iHashCode9 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f81124m;
        int iHashCode11 = (iHashCode10 + (str4 == null ? 0 : str4.hashCode())) * 31;
        v vVar = this.n;
        return Integer.hashCode(this.o) + ((iHashCode11 + (vVar != null ? vVar.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MenuItem(title=");
        sb.append(this.f81113a);
        sb.append(", price=");
        sb.append((Object) this.b);
        sb.append(", dietaryClassification=");
        sb.append(this.f81114c);
        sb.append(", priceWithSuperscript=");
        sb.append((Object) this.f81115d);
        sb.append(", offerTags=");
        sb.append(this.f81116e);
        sb.append(", rating=");
        sb.append(this.f81117f);
        sb.append(", ratingCount=");
        androidx.compose.ui.unit.a.z(sb, this.f81118g, ", description=", this.f81119h, ", hideDescription=false, menuItemRatingDataModel=");
        sb.append(this.f81120i);
        sb.append(", serveSizeWidgetDataModel=null, ratingInfo=");
        sb.append(this.f81121j);
        sb.append(", offerCategory=");
        sb.append(this.f81122k);
        sb.append(", offerHeader=");
        sb.append(this.f81123l);
        sb.append(", offerSubHeader=");
        sb.append(this.f81124m);
        sb.append(", priceComparisonComms=");
        sb.append(this.n);
        sb.append(", priceComparisonFlipMaxCount=");
        return androidx.camera.camera2.internal.l.r(sb, this.o, ")");
    }

    public q(String str, Spanned spanned, DietaryClassification dietaryClassification, Spanned spanned2, List list, Float f2, String str2, String str3, in.swiggy.dls.componentkit.menuitem.rating.e eVar, z zVar, MenuItemOfferCategory menuItemOfferCategory, String str4, String str5, v vVar, int i2) {
        str.getClass();
        dietaryClassification.getClass();
        this.f81113a = str;
        this.b = spanned;
        this.f81114c = dietaryClassification;
        this.f81115d = spanned2;
        this.f81116e = list;
        this.f81117f = f2;
        this.f81118g = str2;
        this.f81119h = str3;
        this.f81120i = eVar;
        this.f81121j = zVar;
        this.f81122k = menuItemOfferCategory;
        this.f81123l = str4;
        this.f81124m = str5;
        this.n = vVar;
        this.o = i2;
    }
}
