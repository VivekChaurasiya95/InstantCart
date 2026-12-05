package androidx.compose.foundation.gestures;

import android.animation.AnimatorSet;
import android.view.View;
import androidx.compose.runtime.q2;
import androidx.compose.runtime.w2;
import androidx.compose.runtime.y2;
import androidx.viewpager2.widget.ViewPager2;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import in.swiggy.android.compose.screen.host.hc;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$FloatRef;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class q1 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3414a;
    public final /* synthetic */ float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f3415c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f3416d;

    public /* synthetic */ q1(ViewPager2 viewPager2, in.swiggy.android.instamartcommons.imReels.sneakpeek.f fVar, float f2) {
        this.f3414a = 7;
        this.f3415c = viewPager2;
        this.f3416d = fVar;
        this.b = f2;
    }

    /* JADX WARN: Code duplicated, block: B:130:0x030f  */
    /* JADX WARN: Code duplicated, block: B:131:0x0311 A[PHI: r2
  0x0311: PHI (r2v8 float) = (r2v7 float), (r2v15 float) binds: [B:135:0x0327, B:129:0x030d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:61:0x00dd  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        float fFloatValue;
        float f2;
        float f3;
        float f4;
        View view;
        int i2 = this.f3414a;
        char c2 = SafeJsonPrimitive.NULL_CHAR;
        float f5 = 2.0f;
        int i3 = 0;
        float f6 = 1.0f;
        float fC = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        float f7 = this.b;
        Object obj2 = this.f3416d;
        Object obj3 = this.f3415c;
        switch (i2) {
            case 0:
                r1 r1Var = (r1) obj3;
                Function1 function1 = (Function1) obj2;
                long jLongValue = ((Long) obj).longValue();
                if (r1Var.b == Long.MIN_VALUE) {
                    r1Var.b = jLongValue;
                }
                float f8 = r1Var.f3425e;
                androidx.compose.animation.core.k kVar = new androidx.compose.animation.core.k(f8);
                androidx.compose.animation.core.k kVar2 = r1.f3421f;
                long jB = f7 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? r1Var.f3422a.b(new androidx.compose.animation.core.k(f8), kVar2, r1Var.f3423c) : kotlin.math.c.c((jLongValue - r1Var.b) / f7);
                float f9 = ((androidx.compose.animation.core.k) r1Var.f3422a.g(jB, kVar, kVar2, r1Var.f3423c)).f2585a;
                r1Var.f3423c = (androidx.compose.animation.core.k) r1Var.f3422a.f(jB, kVar, kVar2, r1Var.f3423c);
                r1Var.b = jLongValue;
                float f10 = r1Var.f3425e - f9;
                r1Var.f3425e = f9;
                function1.invoke(Float.valueOf(f10));
                return Unit.f87273a;
            case 1:
                Ref$FloatRef ref$FloatRef = (Ref$FloatRef) obj3;
                androidx.compose.foundation.lazy.a0 a0Var = (androidx.compose.foundation.lazy.a0) obj2;
                androidx.compose.animation.core.h hVar = (androidx.compose.animation.core.h) obj;
                if (f7 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    fFloatValue = ((Number) ((w2) hVar.f2547e).getValue()).floatValue();
                    if (fFloatValue > f7) {
                        fC = f7;
                    } else {
                        fC = fFloatValue;
                    }
                } else if (f7 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    fFloatValue = ((Number) ((w2) hVar.f2547e).getValue()).floatValue();
                    if (fFloatValue < f7) {
                        fC = f7;
                    } else {
                        fC = fFloatValue;
                    }
                }
                float f11 = fC - ref$FloatRef.f87426a;
                if (f11 != a0Var.a(f11) || fC != ((Number) ((w2) hVar.f2547e).getValue()).floatValue()) {
                    hVar.a();
                }
                ref$FloatRef.f87426a += f11;
                return Unit.f87273a;
            case 2:
                androidx.compose.ui.graphics.i iVar = (androidx.compose.ui.graphics.i) obj3;
                androidx.compose.ui.graphics.q qVar = (androidx.compose.ui.graphics.q) obj2;
                androidx.compose.ui.node.h0 h0Var = (androidx.compose.ui.node.h0) obj;
                h0Var.a();
                androidx.compose.ui.graphics.drawscope.b bVar = h0Var.f7814a;
                androidx.work.impl.model.z zVar = bVar.b;
                long jY = zVar.y();
                zVar.k().save();
                try {
                    androidx.appcompat.app.v vVar = (androidx.appcompat.app.v) zVar.b;
                    androidx.appcompat.app.v.C(vVar, f7, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2);
                    vVar.v(0L, 45.0f);
                    bVar.c(iVar, qVar);
                    return Unit.f87273a;
                } finally {
                    defpackage.w.C(zVar, jY);
                }
            case 3:
                y2 y2Var = (y2) obj2;
                androidx.compose.ui.graphics.drawscope.d dVar = (androidx.compose.ui.graphics.drawscope.d) obj;
                dVar.getClass();
                androidx.compose.foundation.lazy.u uVarI = ((androidx.compose.foundation.lazy.d0) obj3).i();
                List list = uVarI.f4270k;
                int i4 = uVarI.n;
                if (list.isEmpty() || i4 <= list.size()) {
                    return Unit.f87273a;
                }
                float f12 = uVarI.f4272m - uVarI.f4271l;
                List list2 = list;
                ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(list2, 10));
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(Integer.valueOf(((androidx.compose.foundation.lazy.v) it.next()).p));
                }
                Iterator it2 = arrayList.iterator();
                double dIntValue = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
                while (it2.hasNext()) {
                    char c3 = c2;
                    float f13 = f5;
                    dIntValue += (double) ((Number) it2.next()).intValue();
                    i3++;
                    if (i3 < 0) {
                        kotlin.collections.a0.o();
                        throw null;
                    }
                    f5 = f13;
                    c2 = c3;
                }
                char c4 = c2;
                float f14 = f5;
                float f15 = (float) (i3 == 0 ? Double.NaN : dIntValue / ((double) i3));
                if (f12 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || f15 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    return Unit.f87273a;
                }
                float f16 = i4 * f15;
                float fC2 = kotlin.ranges.r.c((f12 * f12) / f16, f7, f12);
                float f17 = f16 - f12;
                float f18 = f12 - fC2;
                float fC3 = kotlin.ranges.r.c((((((androidx.compose.foundation.lazy.v) CollectionsKt.U(list)).f4273a * f15) - ((androidx.compose.foundation.lazy.v) CollectionsKt.U(list)).o) / (f17 >= 1.0f ? f17 : 1.0f)) * f18, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f18);
                float fV0 = dVar.v0(4.0f);
                long jC = androidx.compose.ui.graphics.a0.c(((Number) y2Var.getValue()).floatValue(), hc.f35015a, 14);
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar.h() >> c4)) - fV0)) << c4) | (((long) Float.floatToRawIntBits(fC3)) & 4294967295L);
                long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(fV0)) << c4) | (((long) Float.floatToRawIntBits(fC2)) & 4294967295L);
                float f19 = fV0 / f14;
                androidx.compose.ui.graphics.drawscope.d.T(dVar, jC, jFloatToRawIntBits, jFloatToRawIntBits2, (((long) Float.floatToRawIntBits(f19)) << c4) | (((long) Float.floatToRawIntBits(f19)) & 4294967295L), null, 240);
                return Unit.f87273a;
            case 4:
                androidx.compose.ui.graphics.w0 w0Var = (androidx.compose.ui.graphics.w0) obj;
                w0Var.getClass();
                w0Var.b(((Number) ((y2) obj3).getValue()).floatValue());
                w0Var.G(((Number) ((y2) obj2).getValue()).floatValue() * f7);
                return Unit.f87273a;
            case 5:
                androidx.compose.ui.graphics.e1 e1Var = (androidx.compose.ui.graphics.e1) obj3;
                androidx.compose.animation.core.b bVar2 = (androidx.compose.animation.core.b) obj2;
                androidx.compose.ui.node.h0 h0Var2 = (androidx.compose.ui.node.h0) obj;
                h0Var2.getClass();
                androidx.compose.ui.graphics.drawscope.b bVar3 = h0Var2.f7814a;
                long jE0 = bVar3.E0();
                androidx.work.impl.model.z zVar2 = bVar3.b;
                long jY2 = zVar2.y();
                zVar2.k().save();
                try {
                    ((androidx.appcompat.app.v) zVar2.b).v(jE0, f7);
                    androidx.compose.ui.graphics.drawscope.d.r(h0Var2, e1Var, Float.intBitsToFloat((int) (bVar3.h() >> 32)), 0L, ((Number) bVar2.d()).floatValue(), null, 52);
                    zVar2.k().a();
                    zVar2.T(jY2);
                    h0Var2.a();
                    return Unit.f87273a;
                } catch (Throwable th) {
                    defpackage.w.C(zVar2, jY2);
                    throw th;
                }
            case 6:
                in.swiggy.android.dodigitalmenu.model.l lVar = (in.swiggy.android.dodigitalmenu.model.l) obj3;
                q2 q2Var = (q2) obj2;
                androidx.compose.ui.graphics.w0 w0Var2 = (androidx.compose.ui.graphics.w0) obj;
                w0Var2.getClass();
                boolean z = lVar instanceof in.swiggy.android.dodigitalmenu.model.k;
                w0Var2.b((z || (lVar instanceof in.swiggy.android.dodigitalmenu.model.j) || f7 >= 0.5f) ? 1.0f : kotlin.ranges.r.c(f7 / 0.5f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f));
                if (z || (lVar instanceof in.swiggy.android.dodigitalmenu.model.j)) {
                    f2 = 0.0f;
                } else {
                    if (f7 < 1.0f) {
                        f3 = 65.0f * f7;
                        f4 = -80.0f;
                    } else {
                        float fC4 = kotlin.ranges.r.c(q2Var.i(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                        if (fC4 < 0.5f) {
                            f3 = fC4 * 2.0f * 15.0f;
                            f4 = -15.0f;
                        } else {
                            f2 = 0.0f;
                        }
                    }
                    f2 = f3 + f4;
                }
                w0Var2.m(f2);
                if (!z && !(lVar instanceof in.swiggy.android.dodigitalmenu.model.j)) {
                    if (f7 < 1.0f) {
                        f6 = (f7 * 0.7f) + 0.3f;
                    } else {
                        float fC5 = kotlin.ranges.r.c(q2Var.i(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                        f6 = fC5 < 0.5f ? 1.0f + (fC5 * 2.0f * 0.3f) : 1.3f - (((fC5 - 0.5f) * 2.0f) * 0.3f);
                    }
                }
                w0Var2.o(f6);
                w0Var2.t(f6);
                return Unit.f87273a;
            default:
                ViewPager2 viewPager2 = (ViewPager2) obj3;
                in.swiggy.android.instamartcommons.imReels.sneakpeek.f fVar = (in.swiggy.android.instamartcommons.imReels.sneakpeek.f) obj2;
                float fFloatValue2 = ((Float) obj).floatValue();
                if (viewPager2.e()) {
                    try {
                        float fRound = Math.round(fFloatValue2);
                        float f20 = fRound - fVar.f55231h;
                        if (f20 != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                            viewPager2.c(-f20);
                            fVar.f55231h = fRound;
                        }
                        if (fVar.f55234k && (view = fVar.f55225a) != null) {
                            try {
                                if (view.getVisibility() != 0) {
                                    view.setVisibility(0);
                                }
                                view.setTranslationY(f7 - fRound);
                                if (f7 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                                    fC = kotlin.ranges.r.c(fRound / f7, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                                }
                                view.setAlpha(fC);
                            } catch (Exception e2) {
                                in.swiggy.android.commons.utils.w.p("ImReelSneakPeekAnimationEngine", "updatePeekContainer failed", e2);
                            }
                        }
                    } catch (Exception e3) {
                        in.swiggy.android.commons.utils.w.p("ImReelSneakPeekAnimationEngine", "fakeDragBy failed during sneak peek; aborting", e3);
                        AnimatorSet animatorSet = fVar.f55229f;
                        if (animatorSet != null) {
                            fVar.f55229f = null;
                            fVar.l();
                            try {
                                animatorSet.removeAllListeners();
                                animatorSet.cancel();
                            } catch (Exception e4) {
                                in.swiggy.android.commons.utils.w.p("ImReelSneakPeekAnimationEngine", "abort animator cancel failed", e4);
                            }
                            fVar.e(viewPager2);
                            fVar.i();
                        }
                    }
                    break;
                }
                return Unit.f87273a;
        }
    }

    public /* synthetic */ q1(float f2, Object obj, Object obj2, int i2) {
        this.f3414a = i2;
        this.b = f2;
        this.f3415c = obj;
        this.f3416d = obj2;
    }

    public /* synthetic */ q1(Object obj, float f2, Object obj2, int i2) {
        this.f3414a = i2;
        this.f3415c = obj;
        this.b = f2;
        this.f3416d = obj2;
    }
}
