package androidx.compose.foundation.pager;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.n2;
import androidx.compose.ui.unit.LayoutDirection;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class q implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4404a = 0;
    public final /* synthetic */ float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f4405c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Serializable f4406d;

    public /* synthetic */ q(f0 f0Var, LayoutDirection layoutDirection, float f2) {
        this.f4405c = f0Var;
        this.f4406d = layoutDirection;
        this.b = f2;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0152  */
    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i2 = this.f4404a;
        char c2 = 0;
        Serializable serializable = this.f4406d;
        Object obj4 = this.f4405c;
        switch (i2) {
            case 0:
                f0 f0Var = (f0) obj4;
                LayoutDirection layoutDirection = (LayoutDirection) serializable;
                float fFloatValue = ((Float) obj).floatValue();
                float fFloatValue2 = ((Float) obj2).floatValue();
                float fFloatValue3 = ((Float) obj3).floatValue();
                boolean zH = in.swiggy.android.listingkit.e.H(f0Var, fFloatValue);
                if (f0Var.m().f4442e != Orientation.Vertical && layoutDirection != LayoutDirection.Ltr) {
                    zH = !zH;
                }
                int i3 = f0Var.m().b;
                float fW = i3 == 0 ? 0.0f : in.swiggy.android.listingkit.e.w(f0Var) / i3;
                float f2 = fW - ((int) fW);
                if (Math.abs(fFloatValue) >= f0Var.n.v0(400.0f)) {
                    c2 = fFloatValue > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? (char) 1 : (char) 2;
                }
                if (c2 == 0) {
                    if (Math.abs(f2) <= this.b) {
                        float fAbs = Math.abs(fW);
                        androidx.compose.ui.unit.d dVar = f0Var.n;
                        j0 j0Var = k0.f4397a;
                        if (fAbs < Math.abs(Math.min(dVar.v0(56.0f), f0Var.o() / 2.0f) / f0Var.o()) ? Math.abs(fFloatValue2) >= Math.abs(fFloatValue3) : !zH) {
                            fFloatValue2 = fFloatValue3;
                        }
                    } else if (zH) {
                        fFloatValue2 = fFloatValue3;
                    }
                } else if (c2 == 1) {
                    fFloatValue2 = fFloatValue3;
                } else if (c2 != 2) {
                    fFloatValue2 = 0.0f;
                }
                return Float.valueOf(fFloatValue2);
            default:
                ArrayList arrayList = (ArrayList) serializable;
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj2;
                ((Integer) obj3).getClass();
                ((androidx.compose.animation.p) obj).getClass();
                androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(n2.e((androidx.compose.ui.q) obj4, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, this.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, mVar, 0);
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                int iHashCode = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM = i0Var.m();
                androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(mVar, qVarO);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function0 = androidx.compose.ui.node.f.b;
                androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
                i0Var2.n0();
                if (i0Var2.S) {
                    i0Var2.l(function0);
                } else {
                    i0Var2.w0();
                }
                androidx.compose.runtime.j.r(mVar, a0VarA, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(mVar, kVarM, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(mVar, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(mVar, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(mVar, qVarD, androidx.compose.ui.node.f.f7794d);
                i0Var2.j0(-1705137746);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    _COROUTINE.a.a((in.swiggy.android.compose.screen.host.composable.model.a) it.next(), androidx.compose.foundation.layout.k.o(androidx.compose.ui.n.b, 22.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 22.0f, 16.0f, 2), mVar, 48);
                }
                i0Var2.s(false);
                i0Var2.s(true);
                return Unit.f87273a;
        }
    }

    public /* synthetic */ q(androidx.compose.ui.q qVar, float f2, ArrayList arrayList) {
        this.f4405c = qVar;
        this.b = f2;
        this.f4406d = arrayList;
    }
}
