package androidx.compose.material;

import com.newrelic.agent.android.analytics.AnalyticsEvent;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public abstract class t4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.animation.core.w1 f5992a = androidx.compose.animation.core.c.i(AnalyticsEvent.EVENT_TYPE_LIMIT, 0, androidx.compose.animation.core.a0.f2462a, 2);

    public static final void a(final int i2, final androidx.compose.ui.q qVar, final long j2, long j3, final float f2, final androidx.compose.runtime.internal.f fVar, final androidx.compose.runtime.internal.f fVar2, final androidx.compose.runtime.internal.f fVar3, androidx.compose.runtime.m mVar, final int i3) {
        final long j4;
        long j5;
        long jB;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1291546575);
        int i4 = i3 | (i0Var.e(i2) ? 4 : 2) | 1024;
        if (i0Var.Z(i4 & 1, (4793491 & i4) != 4793490)) {
            i0Var.e0();
            if ((i3 & 1) == 0 || i0Var.F()) {
                j5 = j2;
                jB = d0.b(j5, i0Var);
            } else {
                i0Var.c0();
                j5 = j2;
                jB = j3;
            }
            i0Var.t();
            long j6 = jB;
            kotlin.jvm.internal.u.b(qVar, null, j5, j6, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, androidx.compose.runtime.internal.g.d(-1575164555, new l4(f2, fVar3, fVar2, fVar, i2), i0Var), i0Var, 1573254, 50);
            j4 = j6;
        } else {
            i0Var.c0();
            j4 = j3;
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2(i2, qVar, j2, j4, f2, fVar, fVar2, fVar3, i3) { // from class: androidx.compose.material.m4

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f5748a;
                public final /* synthetic */ androidx.compose.ui.q b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ long f5749c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ long f5750d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ float f5751e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ androidx.compose.runtime.internal.f f5752f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ androidx.compose.runtime.internal.f f5753g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ androidx.compose.runtime.internal.f f5754h;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(14377393);
                    t4.a(this.f5748a, this.b, this.f5749c, this.f5750d, this.f5751e, this.f5752f, this.f5753g, this.f5754h, (androidx.compose.runtime.m) obj, iT);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void b(final int i2, androidx.compose.ui.q qVar, final long j2, long j3, final androidx.compose.runtime.internal.f fVar, final androidx.compose.runtime.internal.f fVar2, final androidx.compose.runtime.internal.f fVar3, androidx.compose.runtime.m mVar, final int i3) {
        androidx.compose.ui.q qVar2;
        long j4;
        long j5;
        long jB;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(113221600);
        int i4 = i3 | (i0Var.e(i2) ? 4 : 2) | 1024;
        int i5 = 1;
        if (i0Var.Z(i4 & 1, (599187 & i4) != 599186)) {
            i0Var.e0();
            if ((i3 & 1) == 0 || i0Var.F()) {
                j5 = j2;
                jB = d0.b(j5, i0Var);
            } else {
                i0Var.c0();
                j5 = j2;
                jB = j3;
            }
            i0Var.t();
            qVar2 = qVar;
            androidx.compose.ui.q qVarB = androidx.compose.ui.semantics.r.b(qVar2, false, new androidx.compose.foundation.lazy.grid.o(8));
            androidx.compose.runtime.internal.f fVarD = androidx.compose.runtime.internal.g.d(-638448612, new o4(fVar3, fVar2, fVar, i5), i0Var);
            j4 = jB;
            kotlin.jvm.internal.u.b(qVarB, null, j5, j4, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fVarD, i0Var, 1573248, 50);
        } else {
            qVar2 = qVar;
            i0Var.c0();
            j4 = j3;
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            final androidx.compose.ui.q qVar3 = qVar2;
            final long j6 = j4;
            y1VarW.f6839d = new Function2(i2, qVar3, j2, j6, fVar, fVar2, fVar3, i3) { // from class: androidx.compose.material.n4

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f5785a;
                public final /* synthetic */ androidx.compose.ui.q b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ long f5786c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ long f5787d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ androidx.compose.runtime.internal.f f5788e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ androidx.compose.runtime.internal.f f5789f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ androidx.compose.runtime.internal.f f5790g;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(1794481);
                    t4.b(this.f5785a, this.b, this.f5786c, this.f5787d, this.f5788e, this.f5789f, this.f5790g, (androidx.compose.runtime.m) obj, iT);
                    return Unit.f87273a;
                }
            };
        }
    }
}
