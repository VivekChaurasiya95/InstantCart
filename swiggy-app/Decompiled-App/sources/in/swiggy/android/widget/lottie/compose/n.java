package in.swiggy.android.widget.lottie.compose;

import defpackage.w;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.widget.compose.kit.c2;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class n extends c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f74801c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f74802d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f74803e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f74804f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f74805g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f74806h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f74807i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f74808j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Float f74809k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Map f74810l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Map f74811m;
    public final Float n;
    public final BusinessLine o;
    public final in.swiggy.android.widget.griddishfirst.view.di.a p;
    public final in.swiggy.android.widget.griddishfirst.view.di.a q;

    public n(String str, String str2, String str3, String str4, int i2, boolean z, boolean z2, String str5, Float f2, Map map, Map map2, Float f3, BusinessLine businessLine, in.swiggy.android.widget.griddishfirst.view.di.a aVar, in.swiggy.android.widget.griddishfirst.view.di.a aVar2) {
        str.getClass();
        str2.getClass();
        str4.getClass();
        map2.getClass();
        businessLine.getClass();
        aVar.getClass();
        aVar2.getClass();
        this.f74801c = str;
        this.f74802d = str2;
        this.f74803e = str3;
        this.f74804f = str4;
        this.f74805g = i2;
        this.f74806h = z;
        this.f74807i = z2;
        this.f74808j = str5;
        this.f74809k = f2;
        this.f74810l = map;
        this.f74811m = map2;
        this.n = f3;
        this.o = businessLine;
        this.p = aVar;
        this.q = aVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return Intrinsics.e(this.f74801c, nVar.f74801c) && Intrinsics.e(this.f74802d, nVar.f74802d) && Intrinsics.e(this.f74803e, nVar.f74803e) && Intrinsics.e(this.f74804f, nVar.f74804f) && this.f74805g == nVar.f74805g && this.f74806h == nVar.f74806h && this.f74807i == nVar.f74807i && Intrinsics.e(this.f74808j, nVar.f74808j) && Intrinsics.e(this.f74809k, nVar.f74809k) && Intrinsics.e(this.f74810l, nVar.f74810l) && Intrinsics.e(this.f74811m, nVar.f74811m) && Intrinsics.e(this.n, nVar.n) && this.o == nVar.o && Intrinsics.e(this.p, nVar.p) && Intrinsics.e(this.q, nVar.q);
    }

    public final int hashCode() {
        int iB = w.b(this.f74801c.hashCode() * 31, 31, this.f74802d);
        String str = this.f74803e;
        int iC = w.c(w.c(androidx.camera.camera2.internal.l.b(this.f74805g, w.b((iB + (str == null ? 0 : str.hashCode())) * 31, 31, this.f74804f), 31), 31, this.f74806h), 31, this.f74807i);
        String str2 = this.f74808j;
        int iHashCode = (iC + (str2 == null ? 0 : str2.hashCode())) * 31;
        Float f2 = this.f74809k;
        int iD = androidx.activity.a.d(this.f74811m, androidx.activity.a.d(this.f74810l, (iHashCode + (f2 == null ? 0 : f2.hashCode())) * 31, 31), 31);
        Float f3 = this.n;
        return this.q.hashCode() + com.swiggy.gandalf.widgets.v2.h.c(this.p, (this.o.hashCode() + ((iD + (f3 != null ? f3.hashCode() : 0)) * 31)) * 31, 31);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return this.q;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f74801c;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a m() {
        return this.p;
    }

    public final String toString() {
        StringBuilder sbW = w.w("LottieItem(id=", this.f74801c, ", lottieUrl=", this.f74802d, ", thumbnailImageId=");
        androidx.compose.ui.unit.a.z(sbW, this.f74803e, ", contentDescription=", this.f74804f, ", repeatCount=");
        com.swiggy.gandalf.widgets.v2.h.B(sbW, this.f74805g, ", reverseOnRepeat=", this.f74806h, ", isLowEnd=");
        androidx.compose.ui.unit.a.B(sbW, this.f74807i, ", fallbackImageId=", this.f74808j, ", minimumVisibleFraction=");
        sbW.append(this.f74809k);
        sbW.append(", dynamicText=");
        sbW.append(this.f74810l);
        sbW.append(", dynamicImages=");
        sbW.append(this.f74811m);
        sbW.append(", progressFraction=");
        sbW.append(this.n);
        sbW.append(", businessLine=");
        sbW.append(this.o);
        sbW.append(", widthDimension=");
        sbW.append(this.p);
        sbW.append(", heightDimension=");
        sbW.append(this.q);
        sbW.append(")");
        return sbW.toString();
    }
}
