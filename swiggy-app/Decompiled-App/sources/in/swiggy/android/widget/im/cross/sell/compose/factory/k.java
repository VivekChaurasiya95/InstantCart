package in.swiggy.android.widget.im.cross.sell.compose.factory;

import androidx.compose.foundation.gestures.d0;
import androidx.compose.foundation.lazy.grid.q;
import androidx.compose.foundation.lazy.grid.y;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.y1;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f73499a;

    public k(g gVar) {
        gVar.getClass();
        this.f73499a = gVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00b2, code lost:
    
        if (r11.f(r12, -((int) (r10 * 0.42f)), r0) == r13) goto L48;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(k kVar, y yVar, int i2, ContinuationImpl continuationImpl) {
        IMCrossSellRevealUseCase$scrollToCrossSell$1 iMCrossSellRevealUseCase$scrollToCrossSell$1;
        Object next;
        int i3;
        if (continuationImpl instanceof IMCrossSellRevealUseCase$scrollToCrossSell$1) {
            iMCrossSellRevealUseCase$scrollToCrossSell$1 = (IMCrossSellRevealUseCase$scrollToCrossSell$1) continuationImpl;
            int i4 = iMCrossSellRevealUseCase$scrollToCrossSell$1.f73460c;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                iMCrossSellRevealUseCase$scrollToCrossSell$1.f73460c = i4 - Integer.MIN_VALUE;
            } else {
                iMCrossSellRevealUseCase$scrollToCrossSell$1 = new IMCrossSellRevealUseCase$scrollToCrossSell$1(kVar, continuationImpl);
            }
        } else {
            iMCrossSellRevealUseCase$scrollToCrossSell$1 = new IMCrossSellRevealUseCase$scrollToCrossSell$1(kVar, continuationImpl);
        }
        Object obj = iMCrossSellRevealUseCase$scrollToCrossSell$1.f73459a;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i5 = iMCrossSellRevealUseCase$scrollToCrossSell$1.f73460c;
        try {
            if (i5 != 0) {
                if (i5 == 1) {
                    kotlin.l.b(obj);
                    return Unit.f87273a;
                }
                if (i5 == 2) {
                    kotlin.l.b(obj);
                    return Unit.f87273a;
                }
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
            if (i2 < 0) {
                return Unit.f87273a;
            }
            Iterator it = yVar.h().f3849m.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((q) next).f3850a != i2);
            q qVar = (q) next;
            int i6 = yVar.h().o - yVar.h().n;
            if (qVar != null && (i3 = (int) (qVar.s & 4294967295L)) > 0 && i6 > 0) {
                int i7 = (i3 <= 0 || i6 <= 0) ? 0 : ((int) (qVar.t & 4294967295L)) - ((int) ((i6 * 0.42f) - (i3 / 2.0f)));
                if (i7 != 0) {
                    iMCrossSellRevealUseCase$scrollToCrossSell$1.f73460c = 1;
                    if (d0.d(yVar, i7, androidx.compose.animation.core.c.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 7), iMCrossSellRevealUseCase$scrollToCrossSell$1) == obj2) {
                    }
                }
                return Unit.f87273a;
            }
            iMCrossSellRevealUseCase$scrollToCrossSell$1.f73460c = 2;
            return obj2;
        } catch (CancellationException unused) {
            kotlinx.coroutines.n.n(iMCrossSellRevealUseCase$scrollToCrossSell$1.getContext());
        }
    }

    public void a(y yVar, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        yVar.getClass();
        function0.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(384013103);
        int i3 = (i0Var.g(yVar) ? 4 : 2) | i2 | (i0Var.i(function0) ? 32 : 16) | (i0Var.i(this) ? 256 : 128);
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            boolean zI = ((i3 & 14) == 4) | i0Var.i(this) | ((i3 & 112) == 32);
            Object objU = i0Var.U();
            if (zI || objU == androidx.compose.runtime.l.f6605a) {
                objU = new IMCrossSellRevealUseCase$RevealScroll$1$1(this, yVar, function0, null);
                i0Var.t0(objU);
            }
            androidx.compose.runtime.j.g(i0Var, yVar, (Function2) objU);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.feature.landing.service.b(this, yVar, function0, i2, 21);
        }
    }

    public k(b bVar) {
        this.f73499a = bVar;
    }
}
