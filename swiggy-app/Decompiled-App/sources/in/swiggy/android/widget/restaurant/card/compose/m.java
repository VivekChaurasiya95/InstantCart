package in.swiggy.android.widget.restaurant.card.compose;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.widget.compose.kit.c2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class m extends c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f77000c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f77001d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f77002e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f77003f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HiddenRestaurantCardState f77004g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f77005h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f77006i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f77007j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f77008k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f77009l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f77010m;
    public final boolean n;
    public final in.swiggy.android.widget.griddishfirst.view.di.a o;
    public final in.swiggy.android.widget.griddishfirst.view.di.a p;

    public m(String str, String str2, String str3, String str4, HiddenRestaurantCardState hiddenRestaurantCardState, String str5, String str6, String str7, String str8, String str9, String str10, boolean z, in.swiggy.android.widget.griddishfirst.view.di.a aVar, in.swiggy.android.widget.griddishfirst.view.di.a aVar2) {
        str2.getClass();
        hiddenRestaurantCardState.getClass();
        str5.getClass();
        str6.getClass();
        str7.getClass();
        str8.getClass();
        str9.getClass();
        str10.getClass();
        aVar2.getClass();
        this.f77000c = str;
        this.f77001d = str2;
        this.f77002e = str3;
        this.f77003f = str4;
        this.f77004g = hiddenRestaurantCardState;
        this.f77005h = str5;
        this.f77006i = str6;
        this.f77007j = str7;
        this.f77008k = str8;
        this.f77009l = str9;
        this.f77010m = str10;
        this.n = z;
        this.o = aVar;
        this.p = aVar2;
        BusinessLine businessLine = BusinessLine.HOME;
    }

    public static m n(m mVar, boolean z) {
        String str = mVar.f77000c;
        String str2 = mVar.f77001d;
        String str3 = mVar.f77002e;
        String str4 = mVar.f77003f;
        HiddenRestaurantCardState hiddenRestaurantCardState = mVar.f77004g;
        String str5 = mVar.f77005h;
        String str6 = mVar.f77006i;
        String str7 = mVar.f77007j;
        String str8 = mVar.f77008k;
        String str9 = mVar.f77009l;
        String str10 = mVar.f77010m;
        in.swiggy.android.widget.griddishfirst.view.di.a aVar = mVar.o;
        in.swiggy.android.widget.griddishfirst.view.di.a aVar2 = mVar.p;
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        hiddenRestaurantCardState.getClass();
        androidx.compose.ui.unit.a.w(str5, str6, str7, str8, str9);
        str10.getClass();
        aVar.getClass();
        aVar2.getClass();
        return new m(str, str2, str3, str4, hiddenRestaurantCardState, str5, str6, str7, str8, str9, str10, z, aVar, aVar2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return Intrinsics.e(this.f77000c, mVar.f77000c) && Intrinsics.e(this.f77001d, mVar.f77001d) && Intrinsics.e(this.f77002e, mVar.f77002e) && Intrinsics.e(this.f77003f, mVar.f77003f) && this.f77004g == mVar.f77004g && Intrinsics.e(this.f77005h, mVar.f77005h) && Intrinsics.e(this.f77006i, mVar.f77006i) && Intrinsics.e(this.f77007j, mVar.f77007j) && Intrinsics.e(this.f77008k, mVar.f77008k) && Intrinsics.e(this.f77009l, mVar.f77009l) && Intrinsics.e(this.f77010m, mVar.f77010m) && this.n == mVar.n && Intrinsics.e(this.o, mVar.o) && Intrinsics.e(this.p, mVar.p);
    }

    public final int hashCode() {
        return this.p.hashCode() + com.swiggy.gandalf.widgets.v2.h.c(this.o, defpackage.w.c(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b((this.f77004g.hashCode() + defpackage.w.b(defpackage.w.b(defpackage.w.b(this.f77000c.hashCode() * 31, 31, this.f77001d), 31, this.f77002e), 31, this.f77003f)) * 31, 31, this.f77005h), 31, this.f77006i), 31, this.f77007j), 31, this.f77008k), 31, this.f77009l), 31, this.f77010m), 31, this.n), 31);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return this.p;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f77000c;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a m() {
        return this.o;
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("HiddenRestaurantCardUiItem(id=", this.f77000c, ", restaurantId=", this.f77001d, ", title=");
        androidx.compose.ui.unit.a.z(sbW, this.f77002e, ", subtitle=", this.f77003f, ", state=");
        sbW.append(this.f77004g);
        sbW.append(", undoLabel=");
        sbW.append(this.f77005h);
        sbW.append(", feedbackLabel=");
        androidx.compose.ui.unit.a.z(sbW, this.f77006i, ", cardContentDescription=", this.f77007j, ", closeContentDescription=");
        androidx.compose.ui.unit.a.z(sbW, this.f77008k, ", undoContentDescription=", this.f77009l, ", feedbackContentDescription=");
        androidx.compose.ui.unit.a.A(sbW, this.f77010m, ", isLoading=", this.n, ", widthDimension=");
        sbW.append(this.o);
        sbW.append(", heightDimension=");
        sbW.append(this.p);
        sbW.append(")");
        return sbW.toString();
    }
}
