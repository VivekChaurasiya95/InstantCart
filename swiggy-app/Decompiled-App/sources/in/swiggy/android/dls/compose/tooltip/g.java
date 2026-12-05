package in.swiggy.android.dls.compose.tooltip;

import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.m0;
import androidx.compose.ui.node.h0;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.r;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class g implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44919a;
    public final /* synthetic */ long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f44920c;

    public /* synthetic */ g(float f2, long j2, int i2) {
        this.f44919a = i2;
        this.f44920c = f2;
        this.b = j2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f44919a;
        long j2 = this.b;
        float f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        long j3 = 4294967295L;
        float f3 = this.f44920c;
        switch (i2) {
            case 0:
                androidx.compose.ui.draw.d dVar = (androidx.compose.ui.draw.d) obj;
                dVar.getClass();
                return dVar.a(new g(j2, f3, 1));
            case 1:
                androidx.compose.ui.graphics.drawscope.d dVar2 = (androidx.compose.ui.graphics.drawscope.d) obj;
                dVar2.getClass();
                androidx.compose.ui.graphics.drawscope.d.T(dVar2, this.b, 0L, 0L, (((long) Float.floatToRawIntBits(dVar2.v0(f3))) << 32) | (((long) Float.floatToRawIntBits(dVar2.v0(f3))) & 4294967295L), null, 246);
                return Unit.f87273a;
            case 2:
                androidx.compose.ui.graphics.drawscope.d dVar3 = (androidx.compose.ui.graphics.drawscope.d) obj;
                dVar3.getClass();
                float fV0 = dVar3.v0(64.0f) / 2.0f;
                androidx.compose.ui.graphics.drawscope.d.I(dVar3, a0.c(r.c(f3 < 0.6f ? 1.0f - ((f3 / 0.6f) * 0.14999998f) : 0.85f * (1.0f - ((f3 - 0.6f) / 0.39999998f)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f) * 0.45f, j2, 14), ((dVar3.v0(47.0f) - fV0) * f3) + fV0, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar3.h() >> 32)) / 2.0f)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar3.h() & 4294967295L)) / 2.0f)) & 4294967295L), null, 120);
                return Unit.f87273a;
            case 3:
                androidx.compose.ui.draw.d dVar4 = (androidx.compose.ui.draw.d) obj;
                dVar4.getClass();
                double radians = Math.toRadians(20.0d);
                float fCos = (float) Math.cos(radians);
                float fSin = (float) Math.sin(radians);
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar4.f6924a.h() >> 32)) / 2.0f)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar4.f6924a.h() & 4294967295L)) / 2.0f)) & 4294967295L);
                float fIntBitsToFloat = (Float.intBitsToFloat((int) (dVar4.f6924a.h() & 4294967295L)) * ((float) Math.tan(radians))) + Float.intBitsToFloat((int) (dVar4.f6924a.h() >> 32));
                float f4 = (fIntBitsToFloat * 2.0f * f3) + (-fIntBitsToFloat);
                Pair[] pairArr = {new Pair(Float.valueOf(0.25f), new a0(j2)), new Pair(Float.valueOf(0.4995f), new a0(a0.c(0.6f, j2, 14))), new Pair(Float.valueOf(0.5005f), new a0(a0.c(0.6f, j2, 14))), new Pair(Float.valueOf(0.75f), new a0(j2))};
                long jT = com.payu.crashlogger.e.T(jFloatToRawIntBits, fCos, fSin, f4, 0L);
                long jT2 = com.payu.crashlogger.e.T(jFloatToRawIntBits, fCos, fSin, f4, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar4.f6924a.h() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L));
                ArrayList arrayList = new ArrayList(4);
                for (int i3 = 0; i3 < 4; i3++) {
                    arrayList.add(new a0(((a0) pairArr[i3].b).f7017a));
                }
                ArrayList arrayList2 = new ArrayList(4);
                for (int i4 = 0; i4 < 4; i4++) {
                    arrayList2.add(Float.valueOf(((Number) pairArr[i4].f87263a).floatValue()));
                }
                return dVar4.b(new in.swiggy.address.formV2.ui.r(new m0(0, jT, jT2, arrayList2, arrayList), 4));
            default:
                h0 h0Var = (h0) obj;
                h0Var.getClass();
                h0Var.a();
                float fV1 = h0Var.v0(f3);
                float fV2 = h0Var.v0(2.0f);
                androidx.compose.ui.graphics.drawscope.b bVar = h0Var.f7814a;
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (bVar.h() & 4294967295L)) - h0Var.v0(1.0f);
                while (f2 < Float.intBitsToFloat((int) (bVar.h() >> 32))) {
                    long j4 = j3;
                    long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(f2)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & j4);
                    float f5 = f2 + fV1;
                    float fIntBitsToFloat3 = Float.intBitsToFloat((int) (bVar.h() >> 32));
                    if (f5 > fIntBitsToFloat3) {
                        f5 = fIntBitsToFloat3;
                    }
                    h0Var.w(this.b, jFloatToRawIntBits2, (((long) Float.floatToRawIntBits(f5)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & j4), (496 & 8) != 0 ? 0.0f : h0Var.v0(1.0f), (496 & 16) != 0 ? 0 : 0, (496 & 32) != 0 ? null : null);
                    f2 += fV1 + fV2;
                    j3 = j4;
                }
                return Unit.f87273a;
        }
    }

    public /* synthetic */ g(long j2, float f2, int i2) {
        this.f44919a = i2;
        this.b = j2;
        this.f44920c = f2;
    }
}
