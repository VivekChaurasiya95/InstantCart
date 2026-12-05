package in.swiggy.android.bottombar;

import android.graphics.drawable.Drawable;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import defpackage.w;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.tejas.commons.feature.home.transformers.discovery.configs.CreativeType;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f30787a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f30788c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ObservableField f30789d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableField f30790e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.h f30791f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.g f30792g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Drawable f30793h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableInt f30794i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final CreativeType f30795j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f30796k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f30797l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableField f30798m;
    public final boolean n;
    public final ObservableField o;
    public final List p;
    public final String q;
    public final ObservableField r;
    public final ObservableBoolean s;
    public final ObservableInt t;

    public d(String str, String str2, String str3, ObservableField observableField, ObservableField observableField2, in.swiggy.android.dls.imageloading.h hVar, in.swiggy.android.dls.imageloading.g gVar, Drawable drawable, ObservableInt observableInt, CreativeType creativeType, boolean z, boolean z2, ObservableField observableField3, boolean z3, ObservableField observableField4, List list) {
        str.getClass();
        str2.getClass();
        hVar.getClass();
        gVar.getClass();
        creativeType.getClass();
        this.f30787a = str;
        this.b = str2;
        this.f30788c = str3;
        this.f30789d = observableField;
        this.f30790e = observableField2;
        this.f30791f = hVar;
        this.f30792g = gVar;
        this.f30793h = drawable;
        this.f30794i = observableInt;
        this.f30795j = creativeType;
        this.f30796k = z;
        this.f30797l = z2;
        this.f30798m = observableField3;
        this.n = z3;
        this.o = observableField4;
        this.p = list;
        this.q = kotlin.jvm.internal.q.a(d.class).f();
        this.r = new ObservableField(ThemeType.LIGHT);
        this.s = new ObservableBoolean(false);
        this.t = new ObservableInt(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (Intrinsics.e(this.f30787a, dVar.f30787a) && Intrinsics.e(this.b, dVar.b) && Intrinsics.e(this.f30788c, dVar.f30788c) && this.f30789d == dVar.f30789d && this.f30790e == dVar.f30790e && Intrinsics.e(this.f30791f, dVar.f30791f) && Intrinsics.e(this.f30792g, dVar.f30792g) && Intrinsics.e(this.f30793h, dVar.f30793h) && this.f30794i.equals(dVar.f30794i) && this.f30795j == dVar.f30795j && this.f30796k == dVar.f30796k && this.f30797l == dVar.f30797l && this.f30798m == dVar.f30798m && this.n == dVar.n && this.o == dVar.o && Intrinsics.e(this.p, dVar.p)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iB = w.b(this.f30787a.hashCode() * 31, 31, this.b);
        String str = this.f30788c;
        int iHashCode = (this.f30792g.hashCode() + ((this.f30791f.hashCode() + ((this.f30790e.hashCode() + ((this.f30789d.hashCode() + ((iB + (str == null ? 0 : str.hashCode())) * 31)) * 31)) * 31)) * 31)) * 31;
        Drawable drawable = this.f30793h;
        int iHashCode2 = (this.o.hashCode() + w.c((this.f30798m.hashCode() + w.c(w.c((this.f30795j.hashCode() + ((this.f30794i.hashCode() + ((iHashCode + (drawable == null ? 0 : drawable.hashCode())) * 31)) * 31)) * 31, 31, this.f30796k), 31, this.f30797l)) * 31, 31, this.n)) * 31;
        List list = this.p;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = w.w("BottomBarData(title=", this.f30787a, ", contentDescription=", this.b, ", actionContentDescription=");
        sbW.append(this.f30788c);
        sbW.append(", textColor=");
        sbW.append(this.f30789d);
        sbW.append(", assetID=");
        sbW.append(this.f30790e);
        sbW.append(", imageUrlBuilder=");
        sbW.append(this.f30791f);
        sbW.append(", imageLoader=");
        sbW.append(this.f30792g);
        sbW.append(", placeHolder=");
        sbW.append(this.f30793h);
        sbW.append(", showNewBadge=");
        sbW.append(this.f30794i);
        sbW.append(", assetType=");
        sbW.append(this.f30795j);
        sbW.append(", defaultL1Tab=");
        com.airbnb.lottie.compose.a.A(sbW, this.f30796k, ", preSelectedTab=", this.f30797l, ", placeholderAssetId=");
        sbW.append(this.f30798m);
        sbW.append(", scaleIconOnClick=");
        sbW.append(this.n);
        sbW.append(", lottieStyle=");
        sbW.append(this.o);
        sbW.append(", dynamicInfoV2=");
        sbW.append(this.p);
        sbW.append(")");
        return sbW.toString();
    }
}
