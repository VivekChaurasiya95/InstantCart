package androidx.compose.foundation.pager;

import androidx.compose.foundation.gestures.Orientation;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements androidx.compose.ui.input.nestedscroll.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f0 f4349a;
    public final Orientation b;

    public a(f0 f0Var, Orientation orientation) {
        this.f4349a = f0Var;
        this.b = orientation;
    }

    @Override // androidx.compose.ui.input.nestedscroll.a
    public final long C(int i2, long j2) {
        if (i2 != 1) {
            return 0L;
        }
        f0 f0Var = this.f4349a;
        if (Math.abs(f0Var.k()) <= 1.0E-6d) {
            return 0L;
        }
        Orientation orientation = Orientation.Horizontal;
        Orientation orientation2 = this.b;
        if (Math.abs(Float.intBitsToFloat((int) (orientation2 == orientation ? j2 >> 32 : j2 & 4294967295L))) <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            return 0L;
        }
        z zVarM = f0Var.m();
        float fK = f0Var.k() * f0Var.o();
        float f2 = ((zVarM.b + zVarM.f4440c) * (-Math.signum(f0Var.k()))) + fK;
        if (f0Var.k() > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            fK = f2;
            f2 = fK;
        }
        float fIntBitsToFloat = -f0Var.f4377k.e(-kotlin.ranges.r.c(Float.intBitsToFloat((int) (orientation2 == orientation ? j2 >> 32 : j2 & 4294967295L)), fK, f2));
        float fIntBitsToFloat2 = orientation2 == orientation ? fIntBitsToFloat : Float.intBitsToFloat((int) (j2 >> 32));
        if (orientation2 != Orientation.Vertical) {
            fIntBitsToFloat = Float.intBitsToFloat((int) (j2 & 4294967295L));
        }
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << 32);
    }

    @Override // androidx.compose.ui.input.nestedscroll.a
    public final long R(int i2, long j2, long j3) {
        if (i2 != 2) {
            return 0L;
        }
        if (Float.intBitsToFloat((int) (this.b == Orientation.Horizontal ? j3 >> 32 : 4294967295L & j3)) == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            return 0L;
        }
        throw new CancellationException("Scroll cancelled");
    }

    @Override // androidx.compose.ui.input.nestedscroll.a
    public final Object o(long j2, long j3, kotlin.coroutines.d dVar) {
        return new androidx.compose.ui.unit.q(this.b == Orientation.Vertical ? androidx.compose.ui.unit.q.b(2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, j3) : androidx.compose.ui.unit.q.b(1, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, j3));
    }
}
