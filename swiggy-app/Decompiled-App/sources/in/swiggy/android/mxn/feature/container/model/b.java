package in.swiggy.android.mxn.feature.container.model;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import androidx.databinding.ObservableArrayList;
import com.swiggy.gandalf.widgets.v2.h;
import defpackage.w;
import in.swiggy.android.dls.imageloading.e;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f58458a;
    public final c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f58459c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f58460d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e f58461e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final e f58462f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f58463g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f58464h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableArrayList f58465i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f58466j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Integer f58467k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final float f58468l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f58469m;
    public final String n;
    public final boolean o;
    public final boolean p;
    public final boolean q;
    public final Integer r;
    public final in.swiggy.android.mxn.feature.container.e s;
    public final boolean t;
    public final HashMap u;
    public AnimationStatus v;
    public AnimationStatus w;

    public b(c cVar, c cVar2, String str, a aVar, e eVar, e eVar2, int i2, int i3, ObservableArrayList observableArrayList, boolean z, Integer num, float f2, float f3, String str2, boolean z2, boolean z3, boolean z4, Integer num2, in.swiggy.android.mxn.feature.container.e eVar3, boolean z5, HashMap map) {
        observableArrayList.getClass();
        map.getClass();
        this.f58458a = cVar;
        this.b = cVar2;
        this.f58459c = str;
        this.f58460d = aVar;
        this.f58461e = eVar;
        this.f58462f = eVar2;
        this.f58463g = i2;
        this.f58464h = i3;
        this.f58465i = observableArrayList;
        this.f58466j = z;
        this.f58467k = num;
        this.f58468l = f2;
        this.f58469m = f3;
        this.n = str2;
        this.o = z2;
        this.p = z3;
        this.q = z4;
        this.r = num2;
        this.s = eVar3;
        this.t = z5;
        this.u = map;
        AnimationStatus animationStatus = AnimationStatus.IDLE;
        this.v = animationStatus;
        this.w = animationStatus;
    }

    public final void a(AnimationStatus animationStatus) {
        animationStatus.getClass();
        this.v = animationStatus;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (this.f58458a.equals(bVar.f58458a) && this.b.equals(bVar.b) && this.f58459c.equals(bVar.f58459c) && this.f58460d.equals(bVar.f58460d) && Intrinsics.e(this.f58461e, bVar.f58461e) && Intrinsics.e(this.f58462f, bVar.f58462f) && this.f58463g == bVar.f58463g && this.f58464h == bVar.f58464h && Intrinsics.e(this.f58465i, bVar.f58465i) && this.f58466j == bVar.f58466j && this.f58467k.equals(bVar.f58467k) && Float.compare(this.f58468l, bVar.f58468l) == 0 && Float.compare(this.f58469m, bVar.f58469m) == 0 && Intrinsics.e(this.n, bVar.n) && this.o == bVar.o && this.p == bVar.p && this.q == bVar.q && this.r.equals(bVar.r) && this.s == bVar.s && this.t == bVar.t && Intrinsics.e(this.u, bVar.u)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f58460d.hashCode() + w.b((this.b.hashCode() + (this.f58458a.hashCode() * 31)) * 31, 31, this.f58459c)) * 31;
        e eVar = this.f58461e;
        int iHashCode2 = (iHashCode + (eVar == null ? 0 : eVar.hashCode())) * 31;
        e eVar2 = this.f58462f;
        int iC = a1.c(this.f58469m, a1.c(this.f58468l, h.d(this.f58467k, w.c((this.f58465i.hashCode() + l.b(this.f58464h, l.b(this.f58463g, (iHashCode2 + (eVar2 == null ? 0 : eVar2.hashCode())) * 31, 31), 31)) * 31, 31, this.f58466j), 31), 31), 31);
        String str = this.n;
        return this.u.hashCode() + w.c((this.s.hashCode() + h.d(this.r, l.c(w.c(w.c(l.c(w.c((iC + (str != null ? str.hashCode() : 0)) * 31, 31, this.o), 31, 600L), 31, this.p), 31, this.q), 31, 200L), 31)) * 31, 31, this.t);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ContainerCardDataModel(title=");
        sb.append(this.f58458a);
        sb.append(", secondaryTitle=");
        sb.append(this.b);
        sb.append(", lottieURL=");
        sb.append(this.f58459c);
        sb.append(", animationConfig=");
        sb.append(this.f58460d);
        sb.append(", lottieFallbackImage=");
        sb.append(this.f58461e);
        sb.append(", tooltipImage=");
        sb.append(this.f58462f);
        sb.append(", tooltipWidthPx=");
        l.B(this.f58463g, this.f58464h, ", tooltipHeightPx=", ", viewModelItems=", sb);
        sb.append(this.f58465i);
        sb.append(", collapseAfterLottie=");
        sb.append(this.f58466j);
        sb.append(", containerHeight=");
        sb.append(this.f58467k);
        sb.append(", containerMarginTop=");
        sb.append(this.f58468l);
        sb.append(", containerMarginBottom=");
        sb.append(this.f58469m);
        sb.append(", containerColor=");
        sb.append(this.n);
        sb.append(", animateHeaderTitle=");
        com.airbnb.lottie.compose.a.A(sb, this.o, ", recyclerAnimationDuration=600, enableRecyclerSlideIn=", this.p, ", shouldAnimateContainerExpansion=");
        sb.append(this.q);
        sb.append(", headerTextAnimationDuration=200, containerCollapseHeightForSingleNearbyRx=");
        sb.append(this.r);
        sb.append(", scrollToTop=");
        sb.append(this.s);
        sb.append(", isContainerOnSRPPage=");
        sb.append(this.t);
        sb.append(", themeItems=");
        sb.append(this.u);
        sb.append(")");
        return sb.toString();
    }
}
