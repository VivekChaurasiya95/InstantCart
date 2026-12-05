package in.swiggy.android.dls.compose.tooltip;

import android.graphics.CornerPathEffect;
import androidx.compose.ui.graphics.l;
import androidx.compose.ui.graphics.m;
import androidx.compose.ui.graphics.o0;
import androidx.compose.ui.graphics.y;
import androidx.work.impl.model.p;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class f implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44913a;
    public final /* synthetic */ long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f44914c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrowPosition f44915d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrowDirection f44916e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f44917f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ float f44918g;

    public /* synthetic */ f(long j2, float f2, ArrowPosition arrowPosition, ArrowDirection arrowDirection, long j3, float f3, int i2) {
        this.f44913a = i2;
        this.b = j2;
        this.f44914c = f2;
        this.f44915d = arrowPosition;
        this.f44916e = arrowDirection;
        this.f44917f = j3;
        this.f44918g = f3;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Float[] fArr;
        switch (this.f44913a) {
            case 0:
                androidx.compose.ui.draw.d dVar = (androidx.compose.ui.draw.d) obj;
                dVar.getClass();
                return dVar.a(new f(this.b, this.f44914c, this.f44915d, this.f44916e, this.f44917f, this.f44918g, 1));
            default:
                androidx.compose.ui.graphics.drawscope.d dVar2 = (androidx.compose.ui.graphics.drawscope.d) obj;
                dVar2.getClass();
                float fIntBitsToFloat = Float.intBitsToFloat((int) (dVar2.h() >> 32));
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (dVar2.h() & 4294967295L));
                androidx.compose.ui.geometry.c cVar = new androidx.compose.ui.geometry.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fIntBitsToFloat, fIntBitsToFloat2);
                float f2 = this.f44914c;
                float fV0 = dVar2.v0(f2);
                float fV1 = dVar2.v0(f2);
                long jFloatToRawIntBits = Float.floatToRawIntBits(fV0);
                long jFloatToRawIntBits2 = Float.floatToRawIntBits(fV1);
                long j2 = this.b;
                androidx.compose.ui.graphics.drawscope.d.T(dVar2, j2, 0L, 0L, (jFloatToRawIntBits << 32) | (jFloatToRawIntBits2 & 4294967295L), null, 246);
                long j3 = this.f44917f;
                float fV2 = dVar2.v0(androidx.compose.ui.unit.i.a(j3));
                float fV3 = dVar2.v0(androidx.compose.ui.unit.i.b(j3));
                float fV4 = dVar2.v0(androidx.compose.ui.unit.i.b(j3)) + dVar2.v0(this.f44918g);
                int i2 = h.b[this.f44916e.ordinal()];
                if (i2 == 1) {
                    float f3 = -fV2;
                    fArr = new Float[]{Float.valueOf(fIntBitsToFloat + fV2), Float.valueOf(Float.intBitsToFloat((int) (cVar.b() & 4294967295L))), Float.valueOf(f3), Float.valueOf(fV3), Float.valueOf(f3), Float.valueOf(-fV3)};
                } else if (i2 != 2) {
                    ArrowPosition arrowPosition = this.f44915d;
                    if (i2 == 3) {
                        int i3 = h.f44921a[arrowPosition.ordinal()];
                        if (i3 == 1) {
                            fArr = new Float[]{Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO + fV4), Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO - fV2), Float.valueOf(fV3), Float.valueOf(fV2), Float.valueOf(-fV3), Float.valueOf(fV2)};
                        } else if (i3 == 2) {
                            fArr = new Float[]{Float.valueOf(fIntBitsToFloat - fV4), Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO - fV2), Float.valueOf(fV3), Float.valueOf(fV2), Float.valueOf(-fV3), Float.valueOf(fV2)};
                        } else {
                            if (i3 != 3) {
                                p.j();
                                return null;
                            }
                            fArr = new Float[]{Float.valueOf(Float.intBitsToFloat((int) (cVar.b() >> 32))), Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO - fV2), Float.valueOf(fV3), Float.valueOf(fV2), Float.valueOf(-fV3), Float.valueOf(fV2)};
                        }
                    } else {
                        if (i2 != 4) {
                            p.j();
                            return null;
                        }
                        int i4 = h.f44921a[arrowPosition.ordinal()];
                        if (i4 == 1) {
                            float f4 = -fV2;
                            fArr = new Float[]{Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO + fV4), Float.valueOf(fIntBitsToFloat2 + fV2), Float.valueOf(fV3), Float.valueOf(f4), Float.valueOf(-fV3), Float.valueOf(f4)};
                        } else if (i4 == 2) {
                            float f5 = -fV2;
                            fArr = new Float[]{Float.valueOf(fIntBitsToFloat - fV4), Float.valueOf(fIntBitsToFloat2 + fV2), Float.valueOf(-fV3), Float.valueOf(f5), Float.valueOf(fV3), Float.valueOf(f5)};
                        } else {
                            if (i4 != 3) {
                                p.j();
                                return null;
                            }
                            float f6 = -fV2;
                            fArr = new Float[]{Float.valueOf(Float.intBitsToFloat((int) (cVar.b() >> 32))), Float.valueOf(fIntBitsToFloat2 + fV2), Float.valueOf(fV3), Float.valueOf(f6), Float.valueOf(-fV3), Float.valueOf(f6)};
                        }
                    }
                } else {
                    fArr = new Float[]{Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO - fV2), Float.valueOf(Float.intBitsToFloat((int) (cVar.b() & 4294967295L))), Float.valueOf(fV2), Float.valueOf(-fV3), Float.valueOf(fV2), Float.valueOf(fV3)};
                }
                float fFloatValue = fArr[0].floatValue();
                float fFloatValue2 = fArr[1].floatValue();
                float fFloatValue3 = fArr[2].floatValue();
                float fFloatValue4 = fArr[3].floatValue();
                float fFloatValue5 = fArr[4].floatValue();
                float fFloatValue6 = fArr[5].floatValue();
                l lVarA = androidx.compose.ui.graphics.p.a();
                lVarA.i(fFloatValue, fFloatValue2);
                float f7 = fFloatValue3 + fFloatValue;
                float f8 = fFloatValue4 + fFloatValue2;
                float f9 = fFloatValue5 + fFloatValue;
                float f10 = fFloatValue6 + fFloatValue2;
                lVarA.h(f7, f8);
                lVarA.h(f9, f10);
                lVarA.e();
                l lVarA2 = androidx.compose.ui.graphics.p.a();
                float fL = com.payu.crashlogger.e.L(f9, fFloatValue, 0.4f);
                float fL2 = com.payu.crashlogger.e.L(f10, fFloatValue2, 0.4f);
                float fL3 = com.payu.crashlogger.e.L(f7, fFloatValue, 0.4f);
                float fL4 = com.payu.crashlogger.e.L(f8, fFloatValue2, 0.4f);
                lVarA2.i(fL, fL2);
                lVarA2.h(fL3, fL4);
                lVarA2.h(f7, f8);
                lVarA2.h(f9, f10);
                lVarA2.e();
                y yVarK = dVar2.x0().k();
                o0 o0Var = new o0(lVarA);
                androidx.compose.ui.graphics.j jVarB = com.facebook.appevents.c.b();
                jVarB.e(j2);
                jVarB.h(new m(new CornerPathEffect((fV3 + fV2) / 4.0f)));
                com.bumptech.glide.d.F(yVarK, o0Var, jVarB);
                o0 o0Var2 = new o0(lVarA2);
                androidx.compose.ui.graphics.j jVarB2 = com.facebook.appevents.c.b();
                jVarB2.e(j2);
                com.bumptech.glide.d.F(yVarK, o0Var2, jVarB2);
                return Unit.f87273a;
        }
    }
}
