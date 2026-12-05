package in.swiggy.android.track.v4.data.immersiveads.model;

import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.track.v4.data.mapwidget.model.TrackDisplayState;
import in.swiggy.android.track.v4.navigation.a0;
import in.swiggy.android.track.v4.navigation.l;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f66475a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f66476c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a0 f66477d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public l f66478e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public TrackDisplayState f66479f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f66480g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f66481h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f66482i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f66483j;

    public final boolean a() {
        return this.f66475a;
    }

    public final boolean b() {
        return this.f66480g;
    }

    public final boolean c() {
        return this.f66480g && this.f66481h;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f66475a == aVar.f66475a && this.b == aVar.b && this.f66476c == aVar.f66476c && Intrinsics.e(this.f66477d, aVar.f66477d) && Intrinsics.e(this.f66478e, aVar.f66478e) && this.f66479f == aVar.f66479f && this.f66480g == aVar.f66480g && this.f66481h == aVar.f66481h && this.f66482i == aVar.f66482i && this.f66483j.equals(aVar.f66483j);
    }

    public final int hashCode() {
        int iC = w.c(w.c(Boolean.hashCode(this.f66475a) * 31, 31, this.b), 31, this.f66476c);
        a0 a0Var = this.f66477d;
        int iHashCode = (iC + (a0Var == null ? 0 : a0Var.hashCode())) * 31;
        l lVar = this.f66478e;
        int iHashCode2 = (iHashCode + (lVar == null ? 0 : lVar.hashCode())) * 31;
        TrackDisplayState trackDisplayState = this.f66479f;
        return this.f66483j.hashCode() + w.c(w.c(w.c((iHashCode2 + (trackDisplayState != null ? trackDisplayState.hashCode() : 0)) * 31, 31, this.f66480g), 31, this.f66481h), 31, this.f66482i);
    }

    public final String toString() {
        boolean z = this.f66475a;
        boolean z2 = this.b;
        boolean z3 = this.f66476c;
        a0 a0Var = this.f66477d;
        l lVar = this.f66478e;
        TrackDisplayState trackDisplayState = this.f66479f;
        boolean z4 = this.f66480g;
        boolean z5 = this.f66481h;
        boolean z6 = this.f66482i;
        String str = this.f66483j;
        StringBuilder sbQ = x0.q("ImmersiveAdConfig(hasImmersiveAds=", ", wasImmersiveAdsAlreadySet=", ", shouldNotUpdateToolbarAndStatusBar=", z, z2);
        sbQ.append(z3);
        sbQ.append(", serverStatusBarEvent=");
        sbQ.append(a0Var);
        sbQ.append(", serverToolbarGradientEvent=");
        sbQ.append(lVar);
        sbQ.append(", prevTrackDisplayStateResponse=");
        sbQ.append(trackDisplayState);
        sbQ.append(", isImmersiveRevamp=");
        com.airbnb.lottie.compose.a.A(sbQ, z4, ", isImmersiveRevampTransitionFixWpEnabled=", z5, ", isExpandedOverlaySet=");
        sbQ.append(z6);
        sbQ.append(", lastSwitchReason=");
        sbQ.append(str);
        sbQ.append(")");
        return sbQ.toString();
    }
}
