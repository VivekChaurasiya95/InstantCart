package androidx.compose.animation;

import androidx.compose.runtime.w2;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class u1 extends androidx.compose.ui.p implements androidx.compose.ui.node.w {
    public final androidx.compose.runtime.h1 o;
    public final androidx.compose.runtime.h1 p;
    public androidx.compose.ui.unit.b q;
    public long r = -9223372034707292160L;

    public u1(s0 s0Var, Function0 function0) {
        this.o = androidx.compose.runtime.t.p(s0Var);
        this.p = androidx.compose.runtime.t.p(function0);
    }

    @Override // androidx.compose.ui.node.w
    public final int b(androidx.compose.ui.node.n0 n0Var, androidx.compose.ui.layout.y0 y0Var, int i2) {
        return (n0Var.M() || !o.k(this.r)) ? y0Var.H(i2) : (int) (this.r >> 32);
    }

    @Override // androidx.compose.ui.node.w
    public final int d(androidx.compose.ui.node.n0 n0Var, androidx.compose.ui.layout.y0 y0Var, int i2) {
        return (n0Var.M() || !o.k(this.r)) ? y0Var.y(i2) : (int) (this.r & 4294967295L);
    }

    @Override // androidx.compose.ui.node.w
    public final int e(androidx.compose.ui.node.n0 n0Var, androidx.compose.ui.layout.y0 y0Var, int i2) {
        return (n0Var.M() || !o.k(this.r)) ? y0Var.b(i2) : (int) (this.r & 4294967295L);
    }

    @Override // androidx.compose.ui.node.w
    public final int f(androidx.compose.ui.node.n0 n0Var, androidx.compose.ui.layout.y0 y0Var, int i2) {
        return (n0Var.M() || !o.k(this.r)) ? y0Var.O(i2) : (int) (this.r >> 32);
    }

    @Override // androidx.compose.ui.node.w
    public final androidx.compose.ui.layout.a1 i(final androidx.compose.ui.layout.b1 b1Var, androidx.compose.ui.layout.y0 y0Var, long j2) {
        androidx.compose.ui.layout.t1 t1VarR;
        if (b1Var.M()) {
            this.q = new androidx.compose.ui.unit.b(j2);
        }
        if (!((Boolean) ((Function0) ((w2) this.p).getValue()).invoke()).booleanValue()) {
            final androidx.compose.ui.layout.t1 t1VarR2 = y0Var.R(j2);
            return b1Var.c0(t1VarR2.f7711a, t1VarR2.b, kotlin.collections.p0.c(), new Function1<androidx.compose.ui.layout.s1, Unit>() { // from class: androidx.compose.animation.SkipToLookaheadSizeNode$measure$1$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    ((androidx.compose.ui.layout.s1) obj).f(t1VarR2, 0, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    return Unit.f87273a;
                }
            });
        }
        if (b1Var.M()) {
            t1VarR = y0Var.R(j2);
            this.r = (((long) t1VarR.f7711a) << 32) | (((long) t1VarR.b) & 4294967295L);
        } else {
            androidx.compose.ui.unit.b bVar = this.q;
            bVar.getClass();
            t1VarR = y0Var.R(bVar.f8722a);
        }
        final androidx.compose.ui.layout.t1 t1Var = t1VarR;
        final long jD = androidx.compose.ui.unit.c.d(j2, this.r);
        return b1Var.c0((int) (jD >> 32), (int) (jD & 4294967295L), kotlin.collections.p0.c(), new Function1<androidx.compose.ui.layout.s1, Unit>() { // from class: androidx.compose.animation.SkipToLookaheadSizeNode$measure$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                final long jFloatToRawIntBits;
                androidx.compose.ui.layout.s1 s1Var = (androidx.compose.ui.layout.s1) obj;
                u1 u1Var = this.b;
                if (((s0) ((w2) u1Var.o).getValue()) == null) {
                    s1Var.f(t1Var, 0, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                } else {
                    long j3 = u1Var.r;
                    int i2 = (int) (j3 >> 32);
                    long j4 = jD;
                    if (i2 == 0 || ((int) (j3 & 4294967295L)) == 0) {
                        jFloatToRawIntBits = (((long) Float.floatToRawIntBits(1.0f)) << 32) | (((long) Float.floatToRawIntBits(1.0f)) & 4294967295L);
                        int i3 = androidx.compose.ui.layout.x1.f7733a;
                    } else {
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (com.facebook.appevents.cloudbridge.c.g0(j4) >> 32)) / Float.intBitsToFloat((int) (com.facebook.appevents.cloudbridge.c.g0(j3) >> 32));
                        jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L);
                        int i4 = androidx.compose.ui.layout.x1.f7733a;
                    }
                    long jB = (((long) kotlin.math.c.b(Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)) * ((int) (u1Var.r >> 32)))) << 32) | (((long) kotlin.math.c.b(Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L)) * ((int) (u1Var.r & 4294967295L)))) & 4294967295L);
                    float f2 = (((int) (j4 >> 32)) - ((int) (jB >> 32))) / 2.0f;
                    float f3 = (((int) (j4 & 4294967295L)) - ((int) (jB & 4294967295L))) / 2.0f;
                    long jRound = (((long) Math.round(((b1Var.getLayoutDirection() == LayoutDirection.Ltr ? 0.0f : (-1.0f) * in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) + 1.0f) * f2)) << 32) | (((long) Math.round((1.0f + in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) * f3)) & 4294967295L);
                    androidx.compose.ui.layout.s1.y(s1Var, t1Var, (int) (jRound >> 32), (int) (jRound & 4294967295L), new Function1<androidx.compose.ui.graphics.w0, Unit>() { // from class: androidx.compose.animation.SkipToLookaheadSizeNode$measure$2.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            androidx.compose.ui.graphics.w0 w0Var = (androidx.compose.ui.graphics.w0) obj2;
                            long j5 = jFloatToRawIntBits;
                            w0Var.o(Float.intBitsToFloat((int) (j5 >> 32)));
                            w0Var.t(Float.intBitsToFloat((int) (j5 & 4294967295L)));
                            w0Var.D(com.facebook.appevents.cloudbridge.c.e(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
                            return Unit.f87273a;
                        }
                    }, 4);
                }
                return Unit.f87273a;
            }
        });
    }
}
