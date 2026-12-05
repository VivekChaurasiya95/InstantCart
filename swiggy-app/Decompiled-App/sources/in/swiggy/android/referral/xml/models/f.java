package in.swiggy.android.referral.xml.models;

import androidx.camera.camera2.internal.l;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.composer.feature.referral.data.n0;
import in.swiggy.android.composer.feature.referral.data.u0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class f implements in.swiggy.android.mvvm.base.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u0 f62693a;
    public final Function0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function0 f62694c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function0 f62695d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f62696e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final n0 f62697f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f62698g;

    public f(u0 u0Var, Function0 function0, Function0 function1, Function0 function2, int i2, n0 n0Var, boolean z) {
        function0.getClass();
        function1.getClass();
        function2.getClass();
        this.f62693a = u0Var;
        this.b = function0;
        this.f62694c = function1;
        this.f62695d = function2;
        this.f62696e = i2;
        this.f62697f = n0Var;
        this.f62698g = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.f62693a, fVar.f62693a) && Intrinsics.e(this.b, fVar.b) && Intrinsics.e(this.f62694c, fVar.f62694c) && Intrinsics.e(this.f62695d, fVar.f62695d) && this.f62696e == fVar.f62696e && Intrinsics.e(this.f62697f, fVar.f62697f) && this.f62698g == fVar.f62698g;
    }

    public final int hashCode() {
        int iB = l.b(this.f62696e, androidx.activity.a.e(this.f62695d, androidx.activity.a.e(this.f62694c, androidx.activity.a.e(this.b, this.f62693a.f38284a.hashCode() * 31, 31), 31), 31), 31);
        n0 n0Var = this.f62697f;
        return Boolean.hashCode(this.f62698g) + ((iB + (n0Var == null ? 0 : n0Var.hashCode())) * 31);
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void onRelease() {
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ReferralTopBarDataModel(state=");
        sb.append(this.f62693a);
        sb.append(", onBackClicked=");
        sb.append(this.b);
        sb.append(", onInfoIconClicked=");
        x0.C(sb, this.f62694c, ", logInfoIconImpressionEvent=", this.f62695d, ", statusBarHeight=");
        sb.append(this.f62696e);
        sb.append(", pageConfig=");
        sb.append(this.f62697f);
        sb.append(", isSticky=");
        return w.q(sb, this.f62698g, ")");
    }
}
