package androidx.compose.foundation;

import android.text.Layout;
import androidx.compose.runtime.y2;
import com.airbnb.lottie.LottieAnimationView;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class z implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5330a;
    public final /* synthetic */ long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f5331c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f5332d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f5333e;

    public /* synthetic */ z(long j2, Object obj, Object obj2, Object obj3, int i2) {
        this.f5330a = i2;
        this.b = j2;
        this.f5331c = obj;
        this.f5332d = obj2;
        this.f5333e = obj3;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        long j2;
        boolean z;
        int i2;
        float fA;
        float fA2;
        int i3 = this.f5330a;
        long j3 = this.b;
        float f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        Object obj2 = this.f5333e;
        Object obj3 = this.f5332d;
        Object obj4 = this.f5331c;
        switch (i3) {
            case 0:
                androidx.compose.ui.geometry.c cVar = (androidx.compose.ui.geometry.c) obj4;
                Ref$ObjectRef ref$ObjectRef = (Ref$ObjectRef) obj3;
                long j4 = this.b;
                androidx.compose.ui.graphics.b0 b0Var = (androidx.compose.ui.graphics.b0) obj2;
                androidx.compose.ui.node.h0 h0Var = (androidx.compose.ui.node.h0) obj;
                h0Var.a();
                float f3 = cVar.f6993a;
                float f4 = cVar.b;
                androidx.compose.ui.graphics.drawscope.b bVar = h0Var.f7814a;
                ((androidx.appcompat.app.v) bVar.b.b).B(f3, f4);
                try {
                    androidx.compose.ui.graphics.drawscope.d.E(h0Var, (androidx.compose.ui.graphics.i) ref$ObjectRef.f87429a, j4, 0L, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, b0Var, 0, 890);
                    return Unit.f87273a;
                } finally {
                    ((androidx.appcompat.app.v) bVar.b.b).B(-f3, -f4);
                }
            case 1:
                androidx.compose.material.pullrefresh.g gVar = (androidx.compose.material.pullrefresh.g) obj4;
                y2 y2Var = (y2) obj3;
                long j5 = this.b;
                androidx.compose.ui.graphics.l lVar = (androidx.compose.ui.graphics.l) obj2;
                androidx.compose.ui.graphics.drawscope.d dVar = (androidx.compose.ui.graphics.drawscope.d) obj;
                float fA3 = gVar.a() / gVar.f5850g.i();
                float fMax = (Math.max(Math.min(1.0f, fA3) - 0.4f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) * 5.0f) / 3.0f;
                float fAbs = Math.abs(fA3) - 1.0f;
                if (fAbs >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    f2 = fAbs;
                }
                if (f2 > 2.0f) {
                    f2 = 2.0f;
                }
                float fPow = (((fMax * 0.4f) - 0.25f) + (f2 - (((float) Math.pow(f2, 2.0d)) / 4.0f))) * 0.5f;
                float f5 = fPow * 360.0f;
                float f6 = ((0.8f * fMax) + fPow) * 360.0f;
                float fMin = Math.min(1.0f, fMax);
                androidx.compose.material.pullrefresh.a aVar = new androidx.compose.material.pullrefresh.a();
                aVar.f5831a = f6;
                aVar.b = fMin;
                float fFloatValue = ((Number) y2Var.getValue()).floatValue();
                long jE0 = dVar.E0();
                androidx.work.impl.model.z zVarX0 = dVar.x0();
                long jY = zVarX0.y();
                zVarX0.k().save();
                try {
                    ((androidx.appcompat.app.v) zVarX0.b).v(jE0, fPow);
                    float fV0 = dVar.v0(androidx.compose.material.pullrefresh.d.b);
                    float f7 = androidx.compose.material.pullrefresh.d.f5838c;
                    float fV1 = (dVar.v0(f7) / 2.0f) + fV0;
                    androidx.compose.ui.geometry.c cVar2 = new androidx.compose.ui.geometry.c(Float.intBitsToFloat((int) (com.bumptech.glide.e.l(dVar.h()) >> 32)) - fV1, Float.intBitsToFloat((int) (com.bumptech.glide.e.l(dVar.h()) & 4294967295L)) - fV1, Float.intBitsToFloat((int) (com.bumptech.glide.e.l(dVar.h()) >> 32)) + fV1, Float.intBitsToFloat((int) (com.bumptech.glide.e.l(dVar.h()) & 4294967295L)) + fV1);
                    androidx.compose.ui.graphics.drawscope.d.q0(dVar, j5, f5, f6 - f5, cVar2.d(), cVar2.c(), fFloatValue, new androidx.compose.ui.graphics.drawscope.h(dVar.v0(f7), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, 0, null, 26), 768);
                    androidx.compose.material.pullrefresh.d.c(dVar, lVar, cVar2, j5, fFloatValue, aVar);
                    return Unit.f87273a;
                } finally {
                    defpackage.w.C(zVarX0, jY);
                }
            case 2:
                float[] fArr = (float[]) obj4;
                Ref$IntRef ref$IntRef = (Ref$IntRef) obj3;
                Ref$FloatRef ref$FloatRef = (Ref$FloatRef) obj2;
                androidx.compose.ui.text.z zVar = (androidx.compose.ui.text.z) obj;
                int i4 = zVar.b;
                androidx.compose.ui.text.a aVar2 = zVar.f8709a;
                int iE = zVar.f8710c;
                int iF = i4 > androidx.compose.ui.text.a1.f(j3) ? zVar.b : androidx.compose.ui.text.a1.f(j3);
                if (iE >= androidx.compose.ui.text.a1.e(j3)) {
                    iE = androidx.compose.ui.text.a1.e(j3);
                }
                long jE = com.facebook.appevents.j.e(zVar.d(iF), zVar.d(iE));
                int i5 = ref$IntRef.f87427a;
                androidx.compose.ui.text.android.n nVar = aVar2.f8303d;
                int iF2 = androidx.compose.ui.text.a1.f(jE);
                int iE2 = androidx.compose.ui.text.a1.e(jE);
                Layout layout = nVar.f8332f;
                int length = layout.getText().length();
                if (iF2 < 0) {
                    androidx.compose.ui.text.internal.a.a("startOffset must be > 0");
                }
                if (iF2 >= length) {
                    androidx.compose.ui.text.internal.a.a("startOffset must be less than text length");
                }
                if (iE2 <= iF2) {
                    androidx.compose.ui.text.internal.a.a("endOffset must be greater than startOffset");
                }
                if (iE2 > length) {
                    androidx.compose.ui.text.internal.a.a("endOffset must be smaller or equal to text length");
                }
                if (fArr.length - i5 < (iE2 - iF2) * 4) {
                    androidx.compose.ui.text.internal.a.a("array.size - arrayStart must be greater or equal than (endOffset - startOffset) * 4");
                }
                int lineForOffset = layout.getLineForOffset(iF2);
                int lineForOffset2 = layout.getLineForOffset(iE2 - 1);
                androidx.compose.ui.text.android.d dVar2 = new androidx.compose.ui.text.android.d(nVar);
                if (lineForOffset <= lineForOffset2) {
                    while (true) {
                        int lineStart = layout.getLineStart(lineForOffset);
                        int iF3 = nVar.f(lineForOffset);
                        int iMax = Math.max(iF2, lineStart);
                        float fG = nVar.g(lineForOffset);
                        float fE = nVar.e(lineForOffset);
                        j2 = jE;
                        boolean z2 = layout.getParagraphDirection(lineForOffset) == 1;
                        for (int iMin = Math.min(iE2, iF3); iMax < iMin; iMin = i2) {
                            boolean zIsRtlCharAt = layout.isRtlCharAt(iMax);
                            if (!z2 || zIsRtlCharAt) {
                                z = z2;
                                if (z && zIsRtlCharAt) {
                                    float fA4 = dVar2.a(iMax, false, false, false);
                                    i2 = iMin;
                                    fA = dVar2.a(iMax + 1, true, true, false);
                                    fA2 = fA4;
                                } else {
                                    i2 = iMin;
                                    if (z || !zIsRtlCharAt) {
                                        fA = dVar2.a(iMax, false, false, false);
                                        fA2 = dVar2.a(iMax + 1, true, true, false);
                                    } else {
                                        fA2 = dVar2.a(iMax, false, false, true);
                                        fA = dVar2.a(iMax + 1, true, true, true);
                                    }
                                }
                                fArr[i5] = fA;
                                fArr[i5 + 1] = fG;
                                fArr[i5 + 2] = fA2;
                                fArr[i5 + 3] = fE;
                                i5 += 4;
                                iMax++;
                                z2 = z;
                            } else {
                                z = z2;
                                fA = dVar2.a(iMax, false, false, true);
                                i2 = iMin;
                                fA2 = dVar2.a(iMax + 1, true, true, true);
                            }
                            fArr[i5] = fA;
                            fArr[i5 + 1] = fG;
                            fArr[i5 + 2] = fA2;
                            fArr[i5 + 3] = fE;
                            i5 += 4;
                            iMax++;
                            z2 = z;
                        }
                        if (lineForOffset != lineForOffset2) {
                            lineForOffset++;
                            jE = j2;
                        }
                    }
                } else {
                    j2 = jE;
                }
                int iD = (androidx.compose.ui.text.a1.d(j2) * 4) + ref$IntRef.f87427a;
                for (int i6 = ref$IntRef.f87427a; i6 < iD; i6 += 4) {
                    int i7 = i6 + 1;
                    float f8 = fArr[i7];
                    float f9 = ref$FloatRef.f87426a;
                    fArr[i7] = f8 + f9;
                    int i8 = i6 + 3;
                    fArr[i8] = fArr[i8] + f9;
                }
                ref$IntRef.f87427a = iD;
                ref$FloatRef.f87426a = aVar2.b() + ref$FloatRef.f87426a;
                return Unit.f87273a;
            case 3:
                in.swiggy.android.widget.instamart.item.component.u0 u0Var = (in.swiggy.android.widget.instamart.item.component.u0) obj4;
                Function0 function0 = (Function0) obj3;
                String str = (String) obj2;
                com.airbnb.lottie.j jVar = (com.airbnb.lottie.j) obj;
                jVar.getClass();
                long j6 = u0Var.f74112j;
                LottieAnimationView lottieAnimationView = u0Var.f74104a;
                if (j3 == j6) {
                    lottieAnimationView.setFontAssetDelegate(new in.swiggy.android.dls.utils.a(u0Var));
                    com.airbnb.lottie.j0 j0Var = new com.airbnb.lottie.j0(lottieAnimationView);
                    j0Var.a("Great Choice!", str);
                    lottieAnimationView.setTextDelegate(j0Var);
                    lottieAnimationView.setComposition(jVar);
                    lottieAnimationView.setAlpha(1.0f);
                    lottieAnimationView.setVisibility(0);
                    lottieAnimationView.setProgress(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    if (!u0Var.f74108f) {
                        u0Var.f74108f = true;
                        u0Var.b.invoke(Boolean.TRUE);
                    }
                    function0.invoke();
                    if (j3 == u0Var.f74112j) {
                        lottieAnimationView.j();
                    }
                }
                return Unit.f87273a;
            default:
                in.swiggy.android.widget.presearchquery.compose.f0 f0Var = (in.swiggy.android.widget.presearchquery.compose.f0) obj4;
                androidx.compose.ui.node.h0 h0Var2 = (androidx.compose.ui.node.h0) obj;
                h0Var2.getClass();
                androidx.compose.ui.graphics.drawscope.d.j(h0Var2, this.b, 0L, 0L, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 126);
                androidx.compose.ui.layout.c0 c0Var = (androidx.compose.ui.layout.c0) ((androidx.compose.runtime.h1) obj2).getValue();
                float fFloatValue2 = ((Number) ((Function0) obj3).invoke()).floatValue();
                f0Var.getClass();
                androidx.compose.ui.layout.c0 c0Var2 = f0Var.f76175a;
                if (c0Var2 != null && c0Var != null && c0Var.f()) {
                    float fG2 = (int) (c0Var2.g() >> 32);
                    if (fG2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        float fG3 = (int) (c0Var2.g() & 4294967295L);
                        long jD = c0Var2.d(c0Var, 0L);
                        float fMax2 = Math.max(fG2, fG3);
                        float fSin = (((((fMax2 / ((float) Math.sin(Math.toRadians(70.0d)))) * 3.0f) - fMax2) / 2.0f) * 2.0f) + fG2;
                        float fTan = (((float) Math.tan(Math.toRadians(20.0d))) * fG3) + fG2;
                        float f10 = (((fFloatValue2 + 1.0f) / 2.0f) * 2.0f * fTan) + (-fTan);
                        float f11 = fSin / 2.0f;
                        float fCos = ((float) Math.cos(Math.toRadians(20.0d))) * f11;
                        float fSin2 = f11 * ((float) Math.sin(Math.toRadians(20.0d)));
                        float f12 = (fG2 / 2.0f) + f10;
                        float f13 = fG3 / 2.0f;
                        Float fValueOf = Float.valueOf(0.25f);
                        long j7 = in.swiggy.android.widget.presearchquery.compose.f0.b;
                        Pair pair = new Pair(fValueOf, new androidx.compose.ui.graphics.a0(j7));
                        Pair pair2 = new Pair(Float.valueOf(0.4995f), new androidx.compose.ui.graphics.a0(j7));
                        Float fValueOf2 = Float.valueOf(0.5005f);
                        long j8 = in.swiggy.android.widget.presearchquery.compose.f0.f76174c;
                        Pair[] pairArr = {pair, pair2, new Pair(fValueOf2, new androidx.compose.ui.graphics.a0(j8)), new Pair(Float.valueOf(0.75f), new androidx.compose.ui.graphics.a0(j8))};
                        int i9 = (int) (jD >> 32);
                        int i10 = (int) (jD & 4294967295L);
                        androidx.compose.ui.graphics.drawscope.d.A(h0Var2, com.moengage.pushbase.a.G(pairArr, (((long) Float.floatToRawIntBits((f12 - fCos) - Float.intBitsToFloat(i9))) << 32) | (((long) Float.floatToRawIntBits((f13 - fSin2) - Float.intBitsToFloat(i10))) & 4294967295L), (((long) Float.floatToRawIntBits((f12 + fCos) - Float.intBitsToFloat(i9))) << 32) | (((long) Float.floatToRawIntBits((f13 + fSin2) - Float.intBitsToFloat(i10))) & 4294967295L), 8), 0L, 0L, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 62);
                    }
                }
                return Unit.f87273a;
        }
    }

    public /* synthetic */ z(Object obj, Object obj2, long j2, Object obj3, int i2) {
        this.f5330a = i2;
        this.f5331c = obj;
        this.f5332d = obj2;
        this.b = j2;
        this.f5333e = obj3;
    }
}
