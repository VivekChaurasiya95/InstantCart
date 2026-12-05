package in.swiggy.android.compose.instamart.giftcard.customization.ui.widgets;

import androidx.appcompat.app.v;
import androidx.compose.ui.graphics.l;
import androidx.compose.ui.graphics.p;
import androidx.work.impl.model.z;
import defpackage.w;
import in.swiggy.android.dodigitalmenu.ui.compose.DMArrowDirection;
import in.swiggy.android.dodigitalmenu.ui.compose.k;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.r;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class c implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33320a = 1;
    public final /* synthetic */ float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f33321c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f33322d;

    public /* synthetic */ c(float f2, DMArrowDirection dMArrowDirection, long j2) {
        this.b = f2;
        this.f33322d = dMArrowDirection;
        this.f33321c = j2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        l lVarA;
        int i2 = this.f33320a;
        Object obj2 = this.f33322d;
        float f2 = this.b;
        switch (i2) {
            case 0:
                String str = (String) obj2;
                long j2 = this.f33321c;
                androidx.compose.ui.graphics.drawscope.d dVar = (androidx.compose.ui.graphics.drawscope.d) obj;
                dVar.getClass();
                if (str != null) {
                    float fIntBitsToFloat = Float.intBitsToFloat((int) (dVar.h() & 4294967295L)) - dVar.v0(f2);
                    float fIntBitsToFloat2 = Float.intBitsToFloat((int) (dVar.h() >> 32));
                    float fIntBitsToFloat3 = Float.intBitsToFloat((int) (dVar.h() & 4294967295L));
                    z zVarX0 = dVar.x0();
                    long jY = zVarX0.y();
                    zVarX0.k().save();
                    try {
                        ((v) zVarX0.b).g(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat3, 1);
                        androidx.compose.ui.graphics.drawscope.d.j(dVar, j2, 0L, 0L, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 126);
                    } finally {
                        w.C(zVarX0, jY);
                    }
                }
                return Unit.f87273a;
            default:
                androidx.compose.ui.graphics.drawscope.d dVar2 = (androidx.compose.ui.graphics.drawscope.d) obj;
                dVar2.getClass();
                float fV0 = dVar2.v0(8.0f);
                float fV1 = dVar2.v0(12.0f);
                float fV2 = dVar2.v0(8.0f);
                float f3 = fV1 / 2.0f;
                float fC = r.c(dVar2.v0(f2), f3, Float.intBitsToFloat((int) (dVar2.h() >> 32)) - f3);
                int i3 = k.f46183a[((DMArrowDirection) obj2).ordinal()];
                if (i3 == 1) {
                    float fIntBitsToFloat4 = Float.intBitsToFloat((int) (4294967295L & dVar2.h())) - fV2;
                    lVarA = p.a();
                    lVarA.i(fV0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    lVarA.h(Float.intBitsToFloat((int) (dVar2.h() >> 32)) - fV0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    lVarA.k(Float.intBitsToFloat((int) (dVar2.h() >> 32)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, Float.intBitsToFloat((int) (dVar2.h() >> 32)), fV0);
                    float f4 = fIntBitsToFloat4 - fV0;
                    lVarA.h(Float.intBitsToFloat((int) (dVar2.h() >> 32)), f4);
                    lVarA.k(Float.intBitsToFloat((int) (dVar2.h() >> 32)), fIntBitsToFloat4, Float.intBitsToFloat((int) (dVar2.h() >> 32)) - fV0, fIntBitsToFloat4);
                    lVarA.h(fC + f3, fIntBitsToFloat4);
                    lVarA.h(fC, fV2 + fIntBitsToFloat4);
                    lVarA.h(fC - f3, fIntBitsToFloat4);
                    lVarA.h(fV0, fIntBitsToFloat4);
                    lVarA.k(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fIntBitsToFloat4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f4);
                    lVarA.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fV0);
                    lVarA.k(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fV0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    lVarA.e();
                } else {
                    if (i3 != 2) {
                        androidx.work.impl.model.p.j();
                        return null;
                    }
                    lVarA = p.a();
                    lVarA.i(fC - f3, fV2);
                    lVarA.h(fC, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    lVarA.h(fC + f3, fV2);
                    lVarA.h(Float.intBitsToFloat((int) (dVar2.h() >> 32)) - fV0, fV2);
                    float f5 = fV2 + fV0;
                    lVarA.k(Float.intBitsToFloat((int) (dVar2.h() >> 32)), fV2, Float.intBitsToFloat((int) (dVar2.h() >> 32)), f5);
                    lVarA.h(Float.intBitsToFloat((int) (dVar2.h() >> 32)), Float.intBitsToFloat((int) (dVar2.h() & 4294967295L)) - fV0);
                    lVarA.k(Float.intBitsToFloat((int) (dVar2.h() >> 32)), Float.intBitsToFloat((int) (dVar2.h() & 4294967295L)), Float.intBitsToFloat((int) (dVar2.h() >> 32)) - fV0, Float.intBitsToFloat((int) (dVar2.h() & 4294967295L)));
                    lVarA.h(fV0, Float.intBitsToFloat((int) (dVar2.h() & 4294967295L)));
                    lVarA.k(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, Float.intBitsToFloat((int) (dVar2.h() & 4294967295L)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, Float.intBitsToFloat((int) (4294967295L & dVar2.h())) - fV0);
                    lVarA.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f5);
                    lVarA.k(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fV2, fV0, fV2);
                    lVarA.e();
                }
                androidx.compose.ui.graphics.drawscope.d.j0(dVar2, lVarA, this.f33321c, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 60);
                return Unit.f87273a;
        }
    }

    public /* synthetic */ c(long j2, String str, float f2) {
        this.f33322d = str;
        this.b = f2;
        this.f33321c = j2;
    }
}
