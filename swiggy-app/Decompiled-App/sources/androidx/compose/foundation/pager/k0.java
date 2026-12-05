package androidx.compose.foundation.pager;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.runtime.w2;
import kotlin.collections.EmptyList;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public abstract class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j0 f4397a;
    public static final z b;

    static {
        j0 j0Var = new j0();
        f4397a = j0Var;
        b = new z(EmptyList.f87280a, 0, 0, 0, Orientation.Horizontal, 0, 0, 0, androidx.compose.foundation.gestures.snapping.j.f3465a, new i0(), kotlinx.coroutines.n.a(EmptyCoroutineContext.f87364a), j0Var, androidx.compose.ui.unit.c.b(0, 0, 0, 0, 15));
    }

    public static final long a(z zVar, int i2) {
        int i3 = zVar.f4440c;
        int i4 = zVar.b;
        long j2 = ((long) i2) * ((long) (i3 + i4));
        int i5 = -zVar.f4443f;
        int i6 = zVar.f4441d;
        long j3 = ((j2 + ((long) i5)) + ((long) i6)) - ((long) i3);
        int iE = (int) (zVar.f4442e == Orientation.Horizontal ? zVar.e() >> 32 : zVar.e() & 4294967295L);
        long jD = j3 - ((long) (iE - kotlin.ranges.r.d(zVar.n.a(iE, i4, i5, i6), 0, iE)));
        if (jD < 0) {
            return 0L;
        }
        return jD;
    }

    public static final c b(int i2, Function0 function0, androidx.compose.runtime.m mVar, int i3, int i4) {
        boolean z = true;
        int i5 = 0;
        if ((i4 & 1) != 0) {
            i2 = 0;
        }
        Object[] objArr = new Object[0];
        androidx.work.impl.model.e eVar = c.I;
        boolean zE = ((androidx.compose.runtime.i0) mVar).e(i2) | ((androidx.compose.runtime.i0) mVar).d(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        if ((((i3 & 896) ^ 384) <= 256 || !((androidx.compose.runtime.i0) mVar).g(function0)) && (i3 & 384) != 256) {
            z = false;
        }
        boolean z2 = zE | z;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        Object objU = i0Var.U();
        if (z2 || objU == androidx.compose.runtime.l.f6605a) {
            objU = new h0(i2, function0, i5);
            i0Var.t0(objU);
        }
        c cVar = (c) androidx.compose.runtime.saveable.k.b(objArr, eVar, (Function0) objU, i0Var, 0);
        ((w2) cVar.H).setValue(function0);
        return cVar;
    }
}
