package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.c2;
import androidx.compose.foundation.lazy.layout.l0;
import androidx.compose.foundation.lazy.layout.s0;
import androidx.compose.foundation.lazy.layout.t0;
import androidx.compose.foundation.lazy.layout.w0;
import androidx.compose.runtime.g1;
import androidx.compose.runtime.s2;
import androidx.compose.runtime.w2;
import androidx.compose.ui.graphics.g0;
import androidx.compose.ui.layout.a1;
import androidx.compose.ui.layout.b2;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes3.dex */
public final class p implements s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f4201a;
    public final /* synthetic */ Orientation b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ v f4202c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function0 f4203d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c2 f4204e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f4205f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ d0 f4206g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ g0 f4207h;

    public p(w wVar, Orientation orientation, v vVar, kotlin.reflect.h hVar, c2 c2Var, float f2, d0 d0Var, g0 g0Var) {
        this.f4201a = wVar;
        this.b = orientation;
        this.f4202c = vVar;
        this.f4203d = hVar;
        this.f4204e = c2Var;
        this.f4205f = f2;
        this.f4206g = d0Var;
        this.f4207h = g0Var;
    }

    @Override // androidx.compose.foundation.lazy.layout.s0
    public final a1 a(t0 t0Var, long j2) {
        com.google.net.cronet.okhttptransport.b bVar;
        float fH;
        float fG;
        float fH2;
        int iE;
        b2 b2Var = t0Var.b;
        c2 c2Var = this.f4204e;
        float f2 = c2Var.f3553d;
        float f3 = c2Var.b;
        w wVar = this.f4201a;
        wVar.v.getValue();
        boolean z = wVar.f4244a || b2Var.M();
        Orientation orientation = this.b;
        androidx.compose.foundation.t.c(j2, orientation);
        v vVar = this.f4202c;
        if (vVar.f4243d != null && androidx.compose.ui.unit.b.c(vVar.b, j2) && vVar.f4242c == b2Var.l0()) {
            com.google.net.cronet.okhttptransport.b bVar2 = vVar.f4243d;
            bVar2.getClass();
            bVar = bVar2;
        } else {
            vVar.b = j2;
            vVar.f4242c = b2Var.l0();
            bVar = (com.google.net.cronet.okhttptransport.b) vVar.f4241a.invoke(t0Var, new androidx.compose.ui.unit.b(j2));
            vVar.f4243d = bVar;
        }
        boolean z2 = orientation == Orientation.Vertical;
        e eVar = (e) this.f4203d.invoke();
        LayoutDirection layoutDirection = b2Var.getLayoutDirection();
        int[] iArr = o.f4200a;
        int i2 = iArr[orientation.ordinal()];
        if (i2 == 1) {
            fH = f3;
        } else {
            if (i2 != 2) {
                androidx.work.impl.model.p.j();
                return null;
            }
            fH = androidx.compose.foundation.layout.k.h(c2Var, layoutDirection);
        }
        int iS = b2Var.S(fH);
        LayoutDirection layoutDirection2 = b2Var.getLayoutDirection();
        int i3 = iArr[orientation.ordinal()];
        if (i3 == 1) {
            fG = f2;
        } else {
            if (i3 != 2) {
                androidx.work.impl.model.p.j();
                return null;
            }
            fG = androidx.compose.foundation.layout.k.g(c2Var, layoutDirection2);
        }
        int iS2 = b2Var.S(fG);
        LayoutDirection layoutDirection3 = b2Var.getLayoutDirection();
        int i4 = iArr[orientation.ordinal()];
        if (i4 == 1) {
            fH2 = androidx.compose.foundation.layout.k.h(c2Var, layoutDirection3);
        } else {
            if (i4 != 2) {
                androidx.work.impl.model.p.j();
                return null;
            }
            fH2 = f3;
        }
        int iS3 = b2Var.S(fH2);
        int iH = ((z2 ? androidx.compose.ui.unit.b.h(j2) : androidx.compose.ui.unit.b.i(j2)) - iS) - iS2;
        long j3 = z2 ? (((long) iS3) << 32) | (((long) iS) & 4294967295L) : (((long) iS) << 32) | (((long) iS3) & 4294967295L);
        int iS4 = b2Var.S(androidx.compose.foundation.layout.k.g(c2Var, b2Var.getLayoutDirection()) + androidx.compose.foundation.layout.k.h(c2Var, b2Var.getLayoutDirection()));
        int iS5 = b2Var.S(f2 + f3);
        List listD = l0.d(eVar, wVar.s, wVar.f4253k);
        long jB = androidx.compose.ui.unit.b.b(j2, androidx.compose.ui.unit.c.g(iS4, j2), 0, androidx.compose.ui.unit.c.f(iS5, j2), 0, 10);
        int iS6 = b2Var.S(this.f4205f);
        boolean zM = b2Var.M();
        q qVar = wVar.b;
        l lVar = new l(wVar, listD, eVar, bVar, jB, z2, t0Var, iH, j3, iS, iS2, iS6, this.f4206g, z, qVar != null ? qVar.f4219m : null, this.f4207h);
        t tVar = wVar.f4245c;
        int[] iArr2 = (int[]) tVar.f4234c;
        Object obj = tVar.f4238g;
        Integer numB = kotlin.collections.x.B(0, iArr2);
        int iE2 = l0.e(numB != null ? numB.intValue() : 0, eVar, obj);
        if (!kotlin.collections.x.s(iE2, iArr2)) {
            ((w0) tVar.f4239h).b(iE2);
            androidx.compose.runtime.snapshots.f fVarD = androidx.compose.runtime.snapshots.q.d();
            Function1 function1E = fVarD != null ? fVarD.e() : null;
            androidx.compose.runtime.snapshots.f fVarG = androidx.compose.runtime.snapshots.q.g(fVarD);
            try {
                iArr2 = (int[]) ((LazyStaggeredGridState$scrollPosition$1) ((Function2) tVar.b)).invoke(Integer.valueOf(iE2), Integer.valueOf(iArr2.length));
                androidx.compose.runtime.snapshots.q.j(fVarD, fVarG, function1E);
                tVar.f4234c = iArr2;
                ((s2) ((g1) tVar.f4236e)).j(t.b(iArr2));
            } catch (Throwable th) {
                androidx.compose.runtime.snapshots.q.j(fVarD, fVarG, function1E);
                throw th;
            }
        }
        int[] iArr3 = (int[]) tVar.f4235d;
        int length = iArr2.length;
        int i5 = lVar.s;
        if (length != i5) {
            j jVar = lVar.r;
            jVar.H();
            int[] iArr4 = new int[i5];
            for (int i6 = 0; i6 < i5; i6++) {
                if (i6 >= iArr2.length || (iE = iArr2[i6]) == -1) {
                    if (i6 == 0) {
                        iE = 0;
                    } else {
                        iE = in.swiggy.android.widget.list.unserviceable.restaurant.di.b.E(iArr4, ((long) i6) & 4294967295L) + 1;
                    }
                }
                iArr4[i6] = iE;
                jVar.O(iE, i6);
            }
            iArr2 = iArr4;
        }
        if (iArr3.length != i5) {
            int[] iArr5 = new int[i5];
            int i7 = 0;
            while (i7 < i5) {
                iArr5[i7] = i7 < iArr3.length ? iArr3[i7] : i7 == 0 ? 0 : iArr5[i7 - 1];
                i7++;
            }
            iArr3 = iArr5;
        }
        q qVarF = in.swiggy.android.widget.list.unserviceable.restaurant.di.b.F(lVar, Math.round((zM || !wVar.f4244a) ? wVar.o : ((Number) ((w2) ((androidx.compose.animation.core.j) wVar.w.b).b).getValue()).floatValue()), iArr2, iArr3, true);
        wVar.f(qVarF, b2Var.M(), false);
        return qVarF;
    }
}
