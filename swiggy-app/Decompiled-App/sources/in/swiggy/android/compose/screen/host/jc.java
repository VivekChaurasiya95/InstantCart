package in.swiggy.android.compose.screen.host;

import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.node.h0;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class jc implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35123a;
    public final /* synthetic */ long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function0 f35124c;

    public /* synthetic */ jc(long j2, Function0 function0) {
        this.f35123a = 0;
        this.f35124c = function0;
        this.b = j2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f35123a;
        Function0 function0 = this.f35124c;
        long j2 = this.b;
        switch (i2) {
            case 0:
                androidx.compose.ui.draw.d dVar = (androidx.compose.ui.draw.d) obj;
                dVar.getClass();
                double radians = Math.toRadians(20.0d);
                float fCos = (float) Math.cos(radians);
                float fSin = (float) Math.sin(radians);
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar.f6924a.h() >> 32)) / 2.0f)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar.f6924a.h() & 4294967295L)) / 2.0f)) & 4294967295L);
                float fIntBitsToFloat = (Float.intBitsToFloat((int) (dVar.f6924a.h() & 4294967295L)) * ((float) Math.tan(radians))) + Float.intBitsToFloat((int) (dVar.f6924a.h() >> 32));
                float fFloatValue = (((Number) function0.invoke()).floatValue() * fIntBitsToFloat * 2.0f) + (-fIntBitsToFloat);
                Pair[] pairArr = {new Pair(Float.valueOf(0.25f), new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.c(0.3f, j2, 14))), new Pair(Float.valueOf(0.4995f), new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.c(1.0f, j2, 14))), new Pair(Float.valueOf(0.5005f), new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.c(1.0f, j2, 14))), new Pair(Float.valueOf(0.75f), new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.c(0.3f, j2, 14)))};
                long jE = s0.E(jFloatToRawIntBits, fCos, fSin, fFloatValue, 0L);
                long jE2 = s0.E(jFloatToRawIntBits, fCos, fSin, fFloatValue, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar.f6924a.h() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L));
                ArrayList arrayList = new ArrayList(4);
                for (int i3 = 0; i3 < 4; i3++) {
                    arrayList.add(new androidx.compose.ui.graphics.a0(((androidx.compose.ui.graphics.a0) pairArr[i3].b).f7017a));
                }
                ArrayList arrayList2 = new ArrayList(4);
                for (int i4 = 0; i4 < 4; i4++) {
                    arrayList2.add(Float.valueOf(((Number) pairArr[i4].f87263a).floatValue()));
                }
                return dVar.b(new eg(new androidx.compose.ui.graphics.m0(0, jE, jE2, arrayList2, arrayList), 16));
            case 1:
                androidx.compose.ui.draw.d dVar2 = (androidx.compose.ui.draw.d) obj;
                dVar2.getClass();
                double radians2 = Math.toRadians(20.0d);
                float fCos2 = (float) Math.cos(radians2);
                float fSin2 = (float) Math.sin(radians2);
                long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar2.f6924a.h() >> 32)) / 2.0f)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar2.f6924a.h() & 4294967295L)) / 2.0f)) & 4294967295L);
                final long jW = in.swiggy.android.discovery.b.w(jFloatToRawIntBits2, fCos2, fSin2, 0L);
                final long jW2 = in.swiggy.android.discovery.b.w(jFloatToRawIntBits2, fCos2, fSin2, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar2.f6924a.h() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L));
                final float fIntBitsToFloat2 = (Float.intBitsToFloat((int) (dVar2.f6924a.h() & 4294967295L)) * ((float) Math.tan(radians2))) + Float.intBitsToFloat((int) (dVar2.f6924a.h() >> 32));
                final long jC = androidx.compose.ui.graphics.a0.c(0.29803923f, j2, 14);
                final long jC2 = androidx.compose.ui.graphics.a0.c(1.0f, j2, 14);
                final Function0 function1 = this.f35124c;
                return dVar2.b(new Function1() { // from class: in.swiggy.android.compose.search.result.loading.a
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        h0 h0Var = (h0) obj2;
                        h0Var.getClass();
                        h0Var.a();
                        androidx.compose.ui.graphics.drawscope.b bVar = h0Var.f7814a;
                        if (Float.intBitsToFloat((int) (bVar.h() >> 32)) > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && Float.intBitsToFloat((int) (bVar.h() & 4294967295L)) > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                            float f2 = fIntBitsToFloat2;
                            long jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits((((Number) function1.invoke()).floatValue() * (f2 * 2.0f)) + (-f2))) << 32) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L);
                            Float fValueOf = Float.valueOf(0.25f);
                            long j3 = jC;
                            Pair pair = new Pair(fValueOf, new a0(j3));
                            Float fValueOf2 = Float.valueOf(0.4995f);
                            long j4 = jC2;
                            androidx.compose.ui.graphics.drawscope.d.A(h0Var, com.moengage.pushbase.a.G(new Pair[]{pair, new Pair(fValueOf2, new a0(j4)), new Pair(Float.valueOf(0.5005f), new a0(j4)), new Pair(Float.valueOf(0.75f), new a0(j3))}, androidx.compose.ui.geometry.b.g(jW, jFloatToRawIntBits3), androidx.compose.ui.geometry.b.g(jW2, jFloatToRawIntBits3), 8), 0L, 0L, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 62);
                        }
                        return Unit.f87273a;
                    }
                });
            case 2:
                androidx.compose.ui.draw.d dVar3 = (androidx.compose.ui.draw.d) obj;
                dVar3.getClass();
                in.swiggy.android.widget.searchlanding.loading.compose.n nVar = in.swiggy.android.widget.searchlanding.loading.compose.j.f78165a;
                nVar.getClass();
                long jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar3.f6924a.h() >> 32)) / 2.0f)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar3.f6924a.h() & 4294967295L)) / 2.0f)) & 4294967295L);
                return dVar3.b(new in.swiggy.android.widget.searchlanding.loading.compose.g((Float.intBitsToFloat((int) (dVar3.f6924a.h() & 4294967295L)) * ((float) Math.tan(0.3490658700466156d))) + Float.intBitsToFloat((int) (dVar3.f6924a.h() >> 32)), this.f35124c, nVar, kotlin.collections.a0.j(new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.c(0.29803923f, j2, 14)), new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.c(1.0f, j2, 14)), new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.c(1.0f, j2, 14)), new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.c(0.29803923f, j2, 14))), in.swiggy.android.widget.searchlanding.loading.compose.j.i(0L, jFloatToRawIntBits3), in.swiggy.android.widget.searchlanding.loading.compose.j.i((((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar3.f6924a.h() >> 32)))) << 32), jFloatToRawIntBits3), 0));
            default:
                androidx.compose.ui.draw.d dVar4 = (androidx.compose.ui.draw.d) obj;
                dVar4.getClass();
                long jC3 = androidx.compose.ui.graphics.a0.c(1.0f, j2, 14);
                long jC4 = androidx.compose.ui.graphics.a0.c(0.29803923f, j2, 14);
                Pair[] pairArr2 = {new Pair(Float.valueOf(0.25f), new androidx.compose.ui.graphics.a0(jC3)), new Pair(Float.valueOf(0.4995f), new androidx.compose.ui.graphics.a0(jC4)), new Pair(Float.valueOf(0.5005f), new androidx.compose.ui.graphics.a0(jC4)), new Pair(Float.valueOf(0.75f), new androidx.compose.ui.graphics.a0(jC3))};
                float fIntBitsToFloat3 = Float.intBitsToFloat((int) (dVar4.f6924a.h() >> 32));
                return dVar4.b(new in.swiggy.android.widget.rig.compose.q0(4, function0, com.moengage.pushbase.a.G(pairArr2, 0L, (((long) Float.floatToRawIntBits(fIntBitsToFloat3 >= 1.0f ? fIntBitsToFloat3 : 1.0f)) << 32) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L), 8)));
        }
    }

    public /* synthetic */ jc(long j2, Function0 function0, int i2) {
        this.f35123a = i2;
        this.b = j2;
        this.f35124c = function0;
    }
}
