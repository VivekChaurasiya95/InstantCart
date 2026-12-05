package androidx.compose.foundation;

import android.os.Build;
import android.widget.EdgeEffect;
import androidx.compose.foundation.gestures.Orientation;

/* JADX INFO: loaded from: classes3.dex */
public abstract class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.appcompat.app.c0 f4515a = new androidx.appcompat.app.c0(24);
    public static final float b = 30.0f;

    public static float a(EdgeEffect edgeEffect, float f2, float f3, androidx.compose.ui.unit.d dVar) {
        float f4 = o0.f4307a;
        double dL0 = dVar.l0() * 386.0878f * 160.0f * 0.84f;
        double dAbs = Math.abs(f2) * 0.35f;
        double d2 = ((double) o0.f4307a) * dL0;
        float fExp = (float) (Math.exp((o0.b / o0.f4308c) * Math.log(dAbs / d2)) * d2);
        int i2 = Build.VERSION.SDK_INT;
        if (fExp > (i2 >= 31 ? n.b(edgeEffect) : 0.0f) * f3) {
            return in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        }
        int iB = kotlin.math.c.b(f2);
        if (i2 >= 31) {
            edgeEffect.onAbsorb(iB);
            return f2;
        }
        if (edgeEffect.isFinished()) {
            edgeEffect.onAbsorb(iB);
        }
        return f2;
    }

    public static androidx.compose.ui.q b(androidx.compose.ui.q qVar) {
        return qVar.then(new n1(1200, f4515a, 30.0f));
    }

    public static final void c(long j2, Orientation orientation) {
        if (orientation == Orientation.Vertical) {
            if (androidx.compose.ui.unit.b.h(j2) != Integer.MAX_VALUE) {
                return;
            }
            androidx.compose.foundation.internal.a.c("Vertically scrollable component was measured with an infinity maximum height constraints, which is disallowed. One of the common reasons is nesting layouts like LazyColumn and Column(Modifier.verticalScroll()). If you want to add a header before the list of items please add a header as a separate item() before the main items() inside the LazyColumn scope. There could be other reasons for this to happen: your ComposeView was added into a LinearLayout with some weight, you applied Modifier.wrapContentSize(unbounded = true) or wrote a custom layout. Please try to remove the source of infinite constraints in the hierarchy above the scrolling container.");
        } else {
            if (androidx.compose.ui.unit.b.i(j2) != Integer.MAX_VALUE) {
                return;
            }
            androidx.compose.foundation.internal.a.c("Horizontally scrollable component was measured with an infinity maximum width constraints, which is disallowed. One of the common reasons is nesting layouts like LazyRow and Row(Modifier.horizontalScroll()). If you want to add a header before the list of items please add a header as a separate item() before the main items() inside the LazyRow scope. There could be other reasons for this to happen: your ComposeView was added into a LinearLayout with some weight, you applied Modifier.wrapContentSize(unbounded = true) or wrote a custom layout. Please try to remove the source of infinite constraints in the hierarchy above the scrolling container.");
        }
    }

    public static androidx.compose.ui.q d(androidx.compose.ui.q qVar, androidx.compose.foundation.interaction.l lVar) {
        return qVar.then(new a1(lVar));
    }

    public static androidx.compose.ui.q e(androidx.compose.ui.q qVar, float f2) {
        return androidx.compose.ui.semantics.r.b(qVar, true, new androidx.compose.animation.core.o1(f2, new kotlin.ranges.f(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f), 1));
    }

    public static final androidx.compose.ui.q f(androidx.compose.ui.q qVar, androidx.compose.foundation.gestures.f1 f1Var, Orientation orientation, e eVar, boolean z, androidx.compose.foundation.gestures.c0 c0Var, androidx.compose.foundation.interaction.l lVar, androidx.compose.foundation.pager.n nVar) {
        Orientation orientation2 = Orientation.Vertical;
        androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
        return qVar.then(orientation == orientation2 ? androidx.compose.ui.draw.n.a(nVar2, z0.f5334c) : androidx.compose.ui.draw.n.a(nVar2, z0.b)).then(new m2(eVar, nVar, c0Var, orientation, f1Var, lVar, z, false));
    }
}
