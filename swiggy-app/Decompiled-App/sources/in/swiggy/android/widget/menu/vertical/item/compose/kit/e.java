package in.swiggy.android.widget.menu.vertical.item.compose.kit;

import com.appsflyer.internal.k;
import defpackage.w;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.k2;
import in.swiggy.android.widget.compose.kit.l2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class e extends c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f75854c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f75855d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f75856e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f75857f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f75858g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f75859h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final MenuVerticalItemDietaryType f75860i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f75861j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f75862k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f75863l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f75864m;
    public final String n;
    public final boolean o;
    public final boolean p;
    public final k2 q;
    public final l2 r;
    public final String s;

    public e(String str, String str2, String str3, String str4, String str5, String str6, MenuVerticalItemDietaryType menuVerticalItemDietaryType, String str7, String str8, String str9, boolean z, String str10, boolean z2, boolean z3) {
        menuVerticalItemDietaryType.getClass();
        this.f75854c = str;
        this.f75855d = str2;
        this.f75856e = str3;
        this.f75857f = str4;
        this.f75858g = str5;
        this.f75859h = str6;
        this.f75860i = menuVerticalItemDietaryType;
        this.f75861j = str7;
        this.f75862k = str8;
        this.f75863l = str9;
        this.f75864m = z;
        this.n = str10;
        this.o = z2;
        this.p = z3;
        this.q = new k2(1.0f);
        this.r = l2.b;
        this.s = "MenuVerticalItemUiItem";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.f75854c, eVar.f75854c) && Intrinsics.e(this.f75855d, eVar.f75855d) && Intrinsics.e(this.f75856e, eVar.f75856e) && Intrinsics.e(this.f75857f, eVar.f75857f) && Intrinsics.e(this.f75858g, eVar.f75858g) && Intrinsics.e(this.f75859h, eVar.f75859h) && this.f75860i == eVar.f75860i && Intrinsics.e(this.f75861j, eVar.f75861j) && Intrinsics.e(this.f75862k, eVar.f75862k) && Intrinsics.e(this.f75863l, eVar.f75863l) && this.f75864m == eVar.f75864m && Intrinsics.e(this.n, eVar.n) && this.o == eVar.o && this.p == eVar.p;
    }

    public final int hashCode() {
        int iHashCode = this.f75854c.hashCode() * 31;
        String str = this.f75855d;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f75856e;
        int iB = w.b(w.b((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.f75857f), 31, this.f75858g);
        String str3 = this.f75859h;
        int iHashCode3 = (this.f75860i.hashCode() + ((iB + (str3 == null ? 0 : str3.hashCode())) * 31)) * 31;
        String str4 = this.f75861j;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f75862k;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f75863l;
        int iC = w.c((iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31, 31, this.f75864m);
        String str7 = this.n;
        return Boolean.hashCode(this.p) + w.c((iC + (str7 != null ? str7.hashCode() : 0)) * 31, 31, this.o);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final Object i() {
        return this.s;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return this.r;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f75854c;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a m() {
        return this.q;
    }

    public final String toString() {
        StringBuilder sbW = w.w("MenuVerticalItemUiItem(id=", this.f75854c, ", sectionTitle=", this.f75855d, ", sectionSubtitle=");
        androidx.compose.ui.unit.a.z(sbW, this.f75856e, ", title=", this.f75857f, ", price=");
        androidx.compose.ui.unit.a.z(sbW, this.f75858g, ", struckThroughPrice=", this.f75859h, ", dietaryType=");
        sbW.append(this.f75860i);
        sbW.append(", imageId=");
        sbW.append(this.f75861j);
        sbW.append(", offerText=");
        androidx.compose.ui.unit.a.z(sbW, this.f75862k, ", proofingMarker=", this.f75863l, ", isAvailable=");
        androidx.compose.ui.unit.a.B(sbW, this.f75864m, ", outOfStockText=", this.n, ", isCustomisable=");
        return k.k(sbW, this.o, ", showDivider=", this.p, ")");
    }
}
