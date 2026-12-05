package in.swiggy.android.clusterwidget;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.g1;

/* JADX INFO: loaded from: classes3.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g1 f31174a;
    public final in.swiggy.android.rive.j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.rive.q f31175c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.rive.n f31176d;

    public f(g1 g1Var, in.swiggy.android.rive.j jVar, in.swiggy.android.rive.q qVar, in.swiggy.android.rive.n nVar) {
        g1Var.getClass();
        this.f31174a = g1Var;
        this.b = jVar;
        this.f31175c = qVar;
        this.f31176d = nVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.f31174a, fVar.f31174a) && Intrinsics.e(this.b, fVar.b) && Intrinsics.e(this.f31175c, fVar.f31175c) && Intrinsics.e(this.f31176d, fVar.f31176d);
    }

    public final int hashCode() {
        int iHashCode = this.f31174a.hashCode() * 31;
        in.swiggy.android.rive.j jVar = this.b;
        int iHashCode2 = (iHashCode + (jVar == null ? 0 : jVar.hashCode())) * 31;
        in.swiggy.android.rive.q qVar = this.f31175c;
        int iHashCode3 = (iHashCode2 + (qVar == null ? 0 : qVar.hashCode())) * 31;
        in.swiggy.android.rive.n nVar = this.f31176d;
        return iHashCode3 + (nVar != null ? nVar.hashCode() : 0);
    }

    public final String toString() {
        return "ClusterWidgetRiveBackgroundState(loadJob=" + this.f31174a + ", eventHandler=" + this.b + ", assetLoader=" + this.f31175c + ", gyroscopeHelper=" + this.f31176d + ")";
    }
}
