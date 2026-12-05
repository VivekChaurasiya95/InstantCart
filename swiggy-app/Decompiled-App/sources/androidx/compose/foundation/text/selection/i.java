package androidx.compose.foundation.text.selection;

import com.newrelic.agent.android.util.SafeJsonPrimitive;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class i implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5163a = 1;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f5164c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f5165d;

    public /* synthetic */ i(long j2, List list, boolean z) {
        this.b = z;
        this.f5164c = j2;
        this.f5165d = list;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        float f2;
        int i2;
        int i3;
        Pair[] pairArr;
        int i4 = this.f5163a;
        char c2 = SafeJsonPrimitive.NULL_CHAR;
        Object obj2 = this.f5165d;
        boolean z = this.b;
        switch (i4) {
            case 0:
                androidx.compose.ui.draw.d dVar = (androidx.compose.ui.draw.d) obj;
                return dVar.b(new a((Function0) obj2, z, k.a.t(dVar, Float.intBitsToFloat((int) (dVar.f6924a.h() >> 32)) / 2.0f), new androidx.compose.ui.graphics.q(this.f5164c, 5)));
            default:
                List list = (List) obj2;
                androidx.compose.ui.graphics.drawscope.d dVar2 = (androidx.compose.ui.graphics.drawscope.d) obj;
                dVar2.getClass();
                float f3 = 6.0f;
                float fC = (androidx.compose.ui.geometry.e.c(dVar2.h()) / 2.0f) - 6.0f;
                float f4 = 0.2f;
                float f5 = fC * 0.2f;
                float fIntBitsToFloat = Float.intBitsToFloat((int) (dVar2.h() >> 32)) / 2.0f;
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (dVar2.h() & 4294967295L)) / 2.0f;
                int i5 = 6;
                androidx.compose.ui.geometry.b[] bVarArr = new androidx.compose.ui.geometry.b[6];
                int i6 = 0;
                while (i6 < i5) {
                    float f6 = f4;
                    char c3 = c2;
                    double radians = Math.toRadians((((double) i6) * 60.0d) - 90.0d);
                    int i7 = i6;
                    double d2 = fC;
                    bVarArr[i7] = new androidx.compose.ui.geometry.b((((long) Float.floatToRawIntBits((float) ((Math.sin(radians) * d2) + ((double) fIntBitsToFloat2)))) & 4294967295L) | (Float.floatToRawIntBits((float) ((Math.cos(radians) * d2) + ((double) fIntBitsToFloat))) << c3));
                    fC = fC;
                    c2 = c3;
                    f3 = f3;
                    i5 = 6;
                    i6 = i7 + 1;
                    f4 = f6;
                }
                float f7 = f4;
                char c4 = c2;
                float f8 = fC;
                float f9 = f3;
                androidx.compose.ui.graphics.l lVarS = in.swiggy.android.widget.entity.masthead.compose.m.s(bVarArr, f5);
                long j2 = this.f5164c;
                if (z) {
                    i2 = 0;
                    i3 = 6;
                    androidx.compose.ui.graphics.drawscope.d.I(dVar2, j2, f8, (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << c4) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L), null, 120);
                    f2 = f8;
                } else {
                    f2 = f8;
                    i2 = 0;
                    i3 = 6;
                    androidx.compose.ui.graphics.drawscope.d.j0(dVar2, lVarS, j2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 60);
                }
                if (list.size() >= 2) {
                    if (list.size() == 2) {
                        pairArr = new Pair[2];
                        pairArr[i2] = new Pair(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), list.get(i2));
                        pairArr[1] = new Pair(Float.valueOf(0.5f), list.get(1));
                    } else {
                        int size = list.size();
                        Pair[] pairArr2 = new Pair[size];
                        for (int i8 = i2; i8 < size; i8++) {
                            float f10 = i8;
                            int size2 = list.size() - 1;
                            if (size2 < 1) {
                                size2 = 1;
                            }
                            pairArr2[i8] = new Pair(Float.valueOf(f10 / size2), list.get(i8));
                        }
                        pairArr = pairArr2;
                    }
                    Pair[] pairArr3 = (Pair[]) Arrays.copyOf(pairArr, pairArr.length);
                    long j3 = bVarArr[i2].f6991a;
                    long j4 = bVarArr[4].f6991a;
                    int length = pairArr3.length;
                    ArrayList arrayList = new ArrayList(length);
                    int i9 = i2;
                    while (i9 < length) {
                        arrayList.add(new androidx.compose.ui.graphics.a0(((androidx.compose.ui.graphics.a0) pairArr3[i9].b).f7017a));
                        i9++;
                        length = length;
                    }
                    ArrayList arrayList2 = new ArrayList(pairArr3.length);
                    for (Pair pair : pairArr3) {
                        arrayList2.add(Float.valueOf(((Number) pair.f87263a).floatValue()));
                    }
                    androidx.compose.ui.graphics.m0 m0Var = new androidx.compose.ui.graphics.m0(0, j3, j4, arrayList2, arrayList);
                    float f11 = f2 - f9;
                    if (z) {
                        androidx.compose.ui.graphics.drawscope.d.r(dVar2, m0Var, f11, (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << c4) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.drawscope.h(12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0, 0, null, 30), PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                    } else {
                        androidx.compose.ui.geometry.b[] bVarArr2 = new androidx.compose.ui.geometry.b[i3];
                        for (int i10 = 0; i10 < i3; i10++) {
                            double radians2 = Math.toRadians((((double) i10) * 60.0d) - 90.0d);
                            double d3 = f11;
                            bVarArr2[i10] = new androidx.compose.ui.geometry.b((((long) Float.floatToRawIntBits((float) ((Math.sin(radians2) * d3) + ((double) fIntBitsToFloat2)))) & 4294967295L) | (Float.floatToRawIntBits((float) ((Math.cos(radians2) * d3) + ((double) fIntBitsToFloat))) << c4));
                        }
                        androidx.compose.ui.graphics.drawscope.d.i0(dVar2, in.swiggy.android.widget.entity.masthead.compose.m.s(bVarArr2, f11 * f7), m0Var, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.drawscope.h(12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0, 0, null, 30), 52);
                    }
                }
                return Unit.f87273a;
        }
    }

    public /* synthetic */ i(long j2, Function0 function0, boolean z) {
        this.f5164c = j2;
        this.f5165d = function0;
        this.b = z;
    }
}
