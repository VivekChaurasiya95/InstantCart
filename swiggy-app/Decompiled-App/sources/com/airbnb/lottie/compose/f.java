package com.airbnb.lottie.compose;

import androidx.compose.foundation.t1;
import androidx.compose.runtime.a0;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.w2;
import androidx.compose.runtime.y2;
import com.newrelic.agent.android.util.Constants;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements y2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h1 f14238a;
    public final h1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h1 f14239c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final h1 f14240d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h1 f14241e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final h1 f14242f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final h1 f14243g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a0 f14244h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final h1 f14245i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final h1 f14246j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final h1 f14247k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final h1 f14248l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final a0 f14249m;
    public final a0 n;
    public final t1 o;

    public f() {
        Boolean bool = Boolean.FALSE;
        this.f14238a = androidx.compose.runtime.t.p(bool);
        this.b = androidx.compose.runtime.t.p(1);
        this.f14239c = androidx.compose.runtime.t.p(1);
        this.f14240d = androidx.compose.runtime.t.p(bool);
        this.f14241e = androidx.compose.runtime.t.p(null);
        this.f14242f = androidx.compose.runtime.t.p(Float.valueOf(1.0f));
        this.f14243g = androidx.compose.runtime.t.p(bool);
        this.f14244h = androidx.compose.runtime.t.h(new Function0<Float>() { // from class: com.airbnb.lottie.compose.LottieAnimatableImpl$frameSpeed$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                f fVar = this.b;
                return Float.valueOf((((Boolean) ((w2) fVar.f14240d).getValue()).booleanValue() && fVar.h() % 2 == 0) ? -fVar.j() : fVar.j());
            }
        });
        this.f14245i = androidx.compose.runtime.t.p(null);
        Float fValueOf = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        this.f14246j = androidx.compose.runtime.t.p(fValueOf);
        this.f14247k = androidx.compose.runtime.t.p(fValueOf);
        this.f14248l = androidx.compose.runtime.t.p(Long.MIN_VALUE);
        this.f14249m = androidx.compose.runtime.t.h(new Function0<Float>() { // from class: com.airbnb.lottie.compose.LottieAnimatableImpl$endProgress$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                f fVar = this.b;
                com.airbnb.lottie.j jVarF = fVar.f();
                float fA = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                if (jVarF != null) {
                    if (fVar.j() < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        k kVarD = fVar.d();
                        if (kVarD != null) {
                            fA = kVarD.b(jVarF);
                        }
                    } else {
                        k kVarD2 = fVar.d();
                        fA = kVarD2 != null ? kVarD2.a(jVarF) : 1.0f;
                    }
                }
                return Float.valueOf(fA);
            }
        });
        this.n = androidx.compose.runtime.t.h(new Function0<Boolean>() { // from class: com.airbnb.lottie.compose.LottieAnimatableImpl$isAtEnd$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                f fVar = this.b;
                return Boolean.valueOf(fVar.h() == ((Number) ((w2) fVar.f14239c).getValue()).intValue() && fVar.i() == fVar.g());
            }
        });
        this.o = new t1();
    }

    public static final boolean b(f fVar, int i2, long j2) {
        com.airbnb.lottie.j jVarF = fVar.f();
        h1 h1Var = fVar.f14246j;
        a0 a0Var = fVar.f14244h;
        h1 h1Var2 = fVar.f14248l;
        if (jVarF == null) {
            return true;
        }
        long jLongValue = ((Number) ((w2) h1Var2).getValue()).longValue() == Long.MIN_VALUE ? 0L : j2 - ((Number) ((w2) h1Var2).getValue()).longValue();
        ((w2) h1Var2).setValue(Long.valueOf(j2));
        k kVarD = fVar.d();
        float fB = kVarD != null ? kVarD.b(jVarF) : 0.0f;
        k kVarD2 = fVar.d();
        float fA = kVarD2 != null ? kVarD2.a(jVarF) : 1.0f;
        float fFloatValue = ((Number) a0Var.getValue()).floatValue() * ((jLongValue / Constants.Network.MAX_PAYLOAD_SIZE) / jVarF.b());
        float fFloatValue2 = ((Number) a0Var.getValue()).floatValue() < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? fB - (((Number) ((w2) h1Var).getValue()).floatValue() + fFloatValue) : (((Number) ((w2) h1Var).getValue()).floatValue() + fFloatValue) - fA;
        if (fB == fA) {
            fVar.m(fB);
            return false;
        }
        if (fFloatValue2 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            fVar.m(kotlin.ranges.r.c(((Number) ((w2) h1Var).getValue()).floatValue(), fB, fA) + fFloatValue);
            return true;
        }
        float f2 = fA - fB;
        int i3 = (int) (fFloatValue2 / f2);
        int i4 = i3 + 1;
        if (fVar.h() + i4 > i2) {
            fVar.m(fVar.g());
            fVar.l(i2);
            return false;
        }
        fVar.l(fVar.h() + i4);
        float f3 = fFloatValue2 - (i3 * f2);
        fVar.m(((Number) a0Var.getValue()).floatValue() < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? fA - f3 : fB + f3);
        return true;
    }

    public static final void c(f fVar, boolean z) {
        ((w2) fVar.f14238a).setValue(Boolean.valueOf(z));
    }

    public final k d() {
        return (k) ((w2) this.f14241e).getValue();
    }

    public final com.airbnb.lottie.j f() {
        return (com.airbnb.lottie.j) ((w2) this.f14245i).getValue();
    }

    public final float g() {
        return ((Number) this.f14249m.getValue()).floatValue();
    }

    @Override // androidx.compose.runtime.y2
    public final Object getValue() {
        return Float.valueOf(i());
    }

    public final int h() {
        return ((Number) ((w2) this.b).getValue()).intValue();
    }

    public final float i() {
        return ((Number) ((w2) this.f14247k).getValue()).floatValue();
    }

    public final float j() {
        return ((Number) ((w2) this.f14242f).getValue()).floatValue();
    }

    public final boolean k() {
        return ((Boolean) this.n.getValue()).booleanValue();
    }

    public final void l(int i2) {
        ((w2) this.b).setValue(Integer.valueOf(i2));
    }

    public final void m(float f2) {
        com.airbnb.lottie.j jVarF;
        ((w2) this.f14246j).setValue(Float.valueOf(f2));
        if (((Boolean) ((w2) this.f14243g).getValue()).booleanValue() && (jVarF = f()) != null) {
            f2 -= f2 % (1.0f / jVarF.n);
        }
        ((w2) this.f14247k).setValue(Float.valueOf(f2));
    }
}
