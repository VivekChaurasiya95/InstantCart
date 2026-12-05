package androidx.compose.animation;

import androidx.compose.animation.core.k2;
import androidx.compose.runtime.w2;
import androidx.compose.runtime.y2;
import com.google.mlkit.common.MlKitException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g1 f2826a;
    public final androidx.compose.animation.core.q1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function0 f2827c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.compose.runtime.h1 f2828d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.compose.runtime.h1 f2829e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public androidx.compose.animation.core.b0 f2830f = s.f2834a;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.compose.runtime.h1 f2831g = androidx.compose.runtime.t.p(null);

    public r(g1 g1Var, androidx.compose.animation.core.q1 q1Var, androidx.compose.animation.core.k1 k1Var, t0 t0Var, Function0 function0) {
        this.f2826a = g1Var;
        this.b = q1Var;
        this.f2827c = function0;
        this.f2828d = androidx.compose.runtime.t.p(k1Var);
        this.f2829e = androidx.compose.runtime.t.p(t0Var);
    }

    public final void a(final androidx.compose.ui.geometry.c cVar, final androidx.compose.ui.geometry.c cVar2, t0 t0Var) {
        androidx.compose.animation.core.b0 b0VarH;
        if (this.f2826a.c()) {
            androidx.compose.runtime.h1 h1Var = this.f2831g;
            if (((y2) ((w2) h1Var).getValue()) == null) {
                if (t0Var == null) {
                    t0Var = (t0) ((w2) this.f2829e).getValue();
                }
                switch (t0Var.f2838a) {
                    case 0:
                        b0VarH = androidx.compose.animation.core.c.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, k2.f2589a, 3);
                        break;
                    case 1:
                        b0VarH = androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, null, 6);
                        break;
                    default:
                        b0VarH = androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, null, 6);
                        break;
                }
                this.f2830f = b0VarH;
            }
            ((w2) h1Var).setValue(((androidx.compose.animation.core.k1) ((w2) this.f2828d).getValue()).a(new Function1<androidx.compose.animation.core.l1, androidx.compose.animation.core.b0>() { // from class: androidx.compose.animation.BoundsAnimation$animate$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return this.b.f2830f;
                }
            }, new Function1<Boolean, androidx.compose.ui.geometry.c>() { // from class: androidx.compose.animation.BoundsAnimation$animate$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ((Boolean) obj).booleanValue() == ((Boolean) ((w2) this.b.b.f2632d).getValue()).booleanValue() ? cVar2 : cVar;
                }
            }));
        }
    }

    public final boolean b() {
        return ((Boolean) ((w2) this.b.f2632d).getValue()).booleanValue();
    }

    public final androidx.compose.ui.geometry.c c() {
        y2 y2Var;
        androidx.compose.ui.geometry.c cVar;
        if (!this.f2826a.c() || (y2Var = (y2) ((w2) this.f2831g).getValue()) == null || (cVar = (androidx.compose.ui.geometry.c) y2Var.getValue()) == null) {
            return null;
        }
        long j2 = ((androidx.compose.ui.geometry.b) this.f2827c.invoke()).f6991a;
        return !androidx.compose.ui.geometry.b.b(j2, 0L) ? cVar.i(j2) : cVar;
    }
}
