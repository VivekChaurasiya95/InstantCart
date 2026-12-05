package in.swiggy.android.clusterwidget.datamodel;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.android.widget.rxcards.viewmodels.rig.h f31158a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f31159c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f31160d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final j f31161e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f31162f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f31163g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ClusterWidgetState f31164h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ThemeType f31165i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f31166j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f31167k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f31168l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final j f31169m;
    public final boolean n;
    public final BusinessLine o;
    public final Integer p;
    public final Integer q;
    public in.swiggy.android.rive.g r;
    public final boolean s;
    public final boolean t;
    public final Function1 u;
    public final Function1 v;

    public i(in.swiggy.android.widget.rxcards.viewmodels.rig.h hVar, boolean z, int i2, int i3, j jVar, String str, int i4, ClusterWidgetState clusterWidgetState, ThemeType themeType, boolean z2, boolean z3, String str2, j jVar2, boolean z4, BusinessLine businessLine, Integer num, Integer num2, in.swiggy.android.rive.g gVar, boolean z5, boolean z6, Function1 function1, Function1 function2) {
        clusterWidgetState.getClass();
        themeType.getClass();
        this.f31158a = hVar;
        this.b = z;
        this.f31159c = i2;
        this.f31160d = i3;
        this.f31161e = jVar;
        this.f31162f = str;
        this.f31163g = i4;
        this.f31164h = clusterWidgetState;
        this.f31165i = themeType;
        this.f31166j = z2;
        this.f31167k = z3;
        this.f31168l = str2;
        this.f31169m = jVar2;
        this.n = z4;
        this.o = businessLine;
        this.p = num;
        this.q = num2;
        this.r = gVar;
        this.s = z5;
        this.t = z6;
        this.u = function1;
        this.v = function2;
    }

    public static i a(i iVar, j jVar) {
        in.swiggy.android.widget.rxcards.viewmodels.rig.h hVar = iVar.f31158a;
        boolean z = iVar.b;
        int i2 = iVar.f31159c;
        int i3 = iVar.f31160d;
        String str = iVar.f31162f;
        int i4 = iVar.f31163g;
        ClusterWidgetState clusterWidgetState = iVar.f31164h;
        ThemeType themeType = iVar.f31165i;
        boolean z2 = iVar.f31166j;
        boolean z3 = iVar.f31167k;
        String str2 = iVar.f31168l;
        j jVar2 = iVar.f31169m;
        boolean z4 = iVar.n;
        BusinessLine businessLine = iVar.o;
        Integer num = iVar.p;
        Integer num2 = iVar.q;
        in.swiggy.android.rive.g gVar = iVar.r;
        boolean z5 = iVar.s;
        boolean z6 = iVar.t;
        Function1 function1 = iVar.u;
        Function1 function2 = iVar.v;
        iVar.getClass();
        clusterWidgetState.getClass();
        themeType.getClass();
        return new i(hVar, z, i2, i3, jVar, str, i4, clusterWidgetState, themeType, z2, z3, str2, jVar2, z4, businessLine, num, num2, gVar, z5, z6, function1, function2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Intrinsics.e(this.f31158a, iVar.f31158a) && this.b == iVar.b && this.f31159c == iVar.f31159c && this.f31160d == iVar.f31160d && Intrinsics.e(this.f31161e, iVar.f31161e) && Intrinsics.e(this.f31162f, iVar.f31162f) && this.f31163g == iVar.f31163g && this.f31164h == iVar.f31164h && this.f31165i == iVar.f31165i && this.f31166j == iVar.f31166j && this.f31167k == iVar.f31167k && Intrinsics.e(this.f31168l, iVar.f31168l) && Intrinsics.e(this.f31169m, iVar.f31169m) && this.n == iVar.n && this.o == iVar.o && Intrinsics.e(this.p, iVar.p) && Intrinsics.e(this.q, iVar.q) && Intrinsics.e(this.r, iVar.r) && this.s == iVar.s && this.t == iVar.t && Intrinsics.e(this.u, iVar.u) && Intrinsics.e(this.v, iVar.v);
    }

    public final int hashCode() {
        in.swiggy.android.widget.rxcards.viewmodels.rig.h hVar = this.f31158a;
        int iB = l.b(this.f31160d, l.b(this.f31159c, w.c((hVar == null ? 0 : hVar.hashCode()) * 31, 31, this.b), 31), 31);
        j jVar = this.f31161e;
        int iHashCode = (iB + (jVar == null ? 0 : jVar.hashCode())) * 31;
        String str = this.f31162f;
        int iC = w.c(w.c((this.f31165i.hashCode() + ((this.f31164h.hashCode() + l.b(this.f31163g, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31)) * 31)) * 31, 31, this.f31166j), 31, this.f31167k);
        String str2 = this.f31168l;
        int iHashCode2 = (iC + (str2 == null ? 0 : str2.hashCode())) * 31;
        j jVar2 = this.f31169m;
        int iHashCode3 = (this.o.hashCode() + w.c((iHashCode2 + (jVar2 == null ? 0 : jVar2.hashCode())) * 31, 31, this.n)) * 31;
        Integer num = this.p;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.q;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        in.swiggy.android.rive.g gVar = this.r;
        int iC2 = w.c(w.c((iHashCode5 + (gVar == null ? 0 : gVar.hashCode())) * 31, 31, this.s), 31, this.t);
        Function1 function1 = this.u;
        int iHashCode6 = (iC2 + (function1 == null ? 0 : function1.hashCode())) * 31;
        Function1 function2 = this.v;
        return iHashCode6 + (function2 != null ? function2.hashCode() : 0);
    }

    public final String toString() {
        in.swiggy.android.widget.rxcards.viewmodels.rig.h hVar = this.f31158a;
        String str = this.f31168l;
        in.swiggy.android.rive.g gVar = this.r;
        StringBuilder sb = new StringBuilder("ClusterWidgetDataModel(backgroundConfig=");
        sb.append(hVar);
        sb.append(", roundedBottomCorners=");
        sb.append(this.b);
        sb.append(", width=");
        l.B(this.f31159c, this.f31160d, ", height=", ", containerInfo=", sb);
        sb.append(this.f31161e);
        sb.append(", uniqueWidgetIdentifier=");
        sb.append(this.f31162f);
        sb.append(", safeAreaInPx=");
        sb.append(this.f31163g);
        sb.append(", loadState=");
        sb.append(this.f31164h);
        sb.append(", theme=");
        sb.append(this.f31165i);
        sb.append(", shouldLoadWithAnimation=");
        sb.append(this.f31166j);
        sb.append(", isThemedCluster=");
        androidx.compose.ui.unit.a.B(sb, this.f31167k, ", backgroundColor=", str, ", containerInfoToggledState=");
        sb.append(this.f31169m);
        sb.append(", showRadialGlow=");
        sb.append(this.n);
        sb.append(", businessLine=");
        sb.append(this.o);
        sb.append(", dineoutLightThemeRes=");
        sb.append(this.p);
        sb.append(", dineoutDarkThemeRes=");
        sb.append(this.q);
        sb.append(", backgroundEventDelegate=");
        sb.append(gVar);
        sb.append(", useSwiggyRiveFile=");
        com.airbnb.lottie.compose.a.A(sb, this.s, ", enableThemeInflaterCache=", this.t, ", onTiltThreshold=");
        sb.append(this.u);
        sb.append(", onMotionSensorAvailable=");
        sb.append(this.v);
        sb.append(")");
        return sb.toString();
    }
}
