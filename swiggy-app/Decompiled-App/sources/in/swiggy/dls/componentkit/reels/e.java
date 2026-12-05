package in.swiggy.dls.componentkit.reels;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.compose.screen.host.o6;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f81675a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.e f81676c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.e f81677d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f81678e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f81679f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f81680g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f81681h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableBoolean f81682i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableBoolean f81683j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableInt f81684k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f81685l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Function0 f81686m;
    public final Function0 n;
    public final Function0 o;
    public final Function0 p;
    public final Function1 q;
    public final Function1 r;
    public final Function0 s;
    public final Function0 t;
    public final Function0 u;
    public final Function0 v;

    public e(String str, String str2, in.swiggy.android.dls.imageloading.e eVar, in.swiggy.android.dls.imageloading.e eVar2, ArrayList arrayList, String str3, String str4, String str5, ObservableBoolean observableBoolean, ObservableBoolean observableBoolean2, ObservableInt observableInt, boolean z, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function1 function4, Function1 function5, Function0 function6, Function0 function7, Function0 function8, Function0 function9) {
        str.getClass();
        str2.getClass();
        str4.getClass();
        str5.getClass();
        observableBoolean.getClass();
        observableBoolean2.getClass();
        observableInt.getClass();
        this.f81675a = str;
        this.b = str2;
        this.f81676c = eVar;
        this.f81677d = eVar2;
        this.f81678e = arrayList;
        this.f81679f = str3;
        this.f81680g = str4;
        this.f81681h = str5;
        this.f81682i = observableBoolean;
        this.f81683j = observableBoolean2;
        this.f81684k = observableInt;
        this.f81685l = z;
        this.f81686m = function0;
        this.n = function1;
        this.o = function2;
        this.p = function3;
        this.q = function4;
        this.r = function5;
        this.s = function6;
        this.t = function7;
        this.u = function8;
        this.v = function9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.f81675a, eVar.f81675a) && Intrinsics.e(this.b, eVar.b) && this.f81676c.equals(eVar.f81676c) && this.f81677d.equals(eVar.f81677d) && this.f81678e.equals(eVar.f81678e) && this.f81679f.equals(eVar.f81679f) && Intrinsics.e(this.f81680g, eVar.f81680g) && Intrinsics.e(this.f81681h, eVar.f81681h) && Intrinsics.e(this.f81682i, eVar.f81682i) && Intrinsics.e(this.f81683j, eVar.f81683j) && Intrinsics.e(this.f81684k, eVar.f81684k) && this.f81685l == eVar.f81685l && this.f81686m.equals(eVar.f81686m) && this.n.equals(eVar.n) && this.o.equals(eVar.o) && this.p.equals(eVar.p) && this.q.equals(eVar.q) && this.r.equals(eVar.r) && this.s.equals(eVar.s) && this.t.equals(eVar.t) && this.u.equals(eVar.u) && this.v.equals(eVar.v);
    }

    public final int hashCode() {
        return this.v.hashCode() + androidx.activity.a.e(this.u, androidx.activity.a.e(this.t, androidx.activity.a.e(this.s, androidx.activity.a.b(androidx.activity.a.b(androidx.activity.a.e(this.p, androidx.activity.a.e(this.o, androidx.activity.a.e(this.n, androidx.activity.a.e(this.f81686m, w.c((this.f81684k.hashCode() + ((this.f81683j.hashCode() + ((this.f81682i.hashCode() + w.b(w.b(w.b(androidx.activity.a.c(this.f81678e, o6.a(o6.a(w.b(this.f81675a.hashCode() * 31, 31, this.b), 31, this.f81676c), 31, this.f81677d), 31), 31, this.f81679f), 31, this.f81680g), 31, this.f81681h)) * 31)) * 31)) * 31, 31, this.f81685l), 31), 31), 31), 31), 31, this.q), 31, this.r), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("ReelDataModel(title=", this.f81675a, ", rating=", this.b, ", thumbnail=");
        sbW.append(this.f81676c);
        sbW.append(", logo=");
        sbW.append(this.f81677d);
        sbW.append(", offersList=");
        sbW.append(this.f81678e);
        sbW.append(", ctaText=");
        sbW.append(this.f81679f);
        sbW.append(", subtitle=");
        androidx.compose.ui.unit.a.z(sbW, this.f81680g, ", subtitle2=", this.f81681h, ", favouriteStatus=");
        sbW.append(this.f81682i);
        sbW.append(", showThumbnail=");
        sbW.append(this.f81683j);
        sbW.append(", progress=");
        sbW.append(this.f81684k);
        sbW.append(", applyBottomInset=");
        sbW.append(this.f81685l);
        sbW.append(", onTitleClick=");
        x0.C(sbW, this.f81686m, ", onLogoClick=", this.n, ", onShareClick=");
        x0.C(sbW, this.o, ", onAudioButtonClick=", this.p, ", onOfferVisible=");
        sbW.append(this.q);
        sbW.append(", onSeek=");
        sbW.append(this.r);
        sbW.append(", onStartSeeking=");
        x0.C(sbW, this.s, ", onStopSeeking=", this.t, ", onFavouriteClick=");
        sbW.append(this.u);
        sbW.append(", onVideoPlayerClick=");
        sbW.append(this.v);
        sbW.append(")");
        return sbW.toString();
    }
}
