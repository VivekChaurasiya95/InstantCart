package in.swiggy.android.composer.feature.referral.ui.pop;

import android.graphics.DashPathEffect;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class k implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38535a;
    public final /* synthetic */ long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f38536c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f38537d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f38538e;

    public /* synthetic */ k(float f2, float f3, long j2, float f4) {
        this.f38535a = 2;
        this.f38536c = f2;
        this.f38537d = f3;
        this.b = j2;
        this.f38538e = f4;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f38535a;
        float f2 = this.f38537d;
        float f3 = this.f38536c;
        float f4 = this.f38538e;
        switch (i2) {
            case 0:
                androidx.compose.ui.graphics.drawscope.d dVar = (androidx.compose.ui.graphics.drawscope.d) obj;
                dVar.getClass();
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << 32) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L);
                float fIntBitsToFloat = Float.intBitsToFloat((int) (dVar.h() & 4294967295L));
                dVar.w(this.b, jFloatToRawIntBits, (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L), (496 & 8) != 0 ? 0.0f : dVar.v0(f3), (496 & 16) != 0 ? 0 : 0, (496 & 32) != 0 ? null : new androidx.compose.ui.graphics.m(new DashPathEffect(new float[]{f2, f4}, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)));
                break;
            case 1:
                androidx.compose.ui.graphics.drawscope.d dVar2 = (androidx.compose.ui.graphics.drawscope.d) obj;
                dVar2.getClass();
                dVar2.w(this.b, (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << 32) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L), (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar2.h() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L), (496 & 8) != 0 ? 0.0f : dVar2.v0(f3), (496 & 16) != 0 ? 0 : 0, (496 & 32) != 0 ? null : new androidx.compose.ui.graphics.m(new DashPathEffect(new float[]{f2, f4}, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)));
                break;
            case 2:
                androidx.compose.ui.graphics.drawscope.d dVar3 = (androidx.compose.ui.graphics.drawscope.d) obj;
                dVar3.getClass();
                long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar3.h() >> 32)) / 2.0f)) << 32) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L);
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (dVar3.h() >> 32)) / 2.0f;
                dVar3.w(this.b, jFloatToRawIntBits2, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar3.h() & 4294967295L)))) & 4294967295L) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << 32), (496 & 8) != 0 ? 0.0f : this.f38538e, (496 & 16) != 0 ? 0 : 0, (496 & 32) != 0 ? null : new androidx.compose.ui.graphics.m(new DashPathEffect(new float[]{f3, f2}, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)));
                break;
            case 3:
                androidx.compose.ui.graphics.drawscope.d dVar4 = (androidx.compose.ui.graphics.drawscope.d) obj;
                dVar4.getClass();
                long jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar4.h() >> 32)) / 2.0f)) << 32) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L);
                long jFloatToRawIntBits4 = (((long) Float.floatToRawIntBits(f3)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar4.h() & 4294967295L)))) & 4294967295L);
                long jFloatToRawIntBits5 = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar4.h() >> 32)) - f3)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar4.h() & 4294967295L)))) & 4294967295L);
                long jF = androidx.compose.ui.geometry.b.f(jFloatToRawIntBits4, jFloatToRawIntBits3);
                long jG = androidx.compose.ui.geometry.b.g(jFloatToRawIntBits3, androidx.compose.ui.geometry.b.h(jF, f4 / androidx.compose.ui.geometry.b.c(jF)));
                long j2 = this.b;
                float f5 = this.f38537d;
                dVar4.w(j2, jG, jFloatToRawIntBits4, (496 & 8) != 0 ? 0.0f : f5, (496 & 16) != 0 ? 0 : 0, (496 & 32) != 0 ? null : null);
                long jF2 = androidx.compose.ui.geometry.b.f(jFloatToRawIntBits5, jFloatToRawIntBits3);
                dVar4.w(j2, androidx.compose.ui.geometry.b.g(jFloatToRawIntBits3, androidx.compose.ui.geometry.b.h(jF2, f4 / androidx.compose.ui.geometry.b.c(jF2))), jFloatToRawIntBits5, (496 & 8) != 0 ? 0.0f : f5, (496 & 16) != 0 ? 0 : 0, (496 & 32) != 0 ? null : null);
                break;
            default:
                androidx.compose.ui.graphics.drawscope.d dVar5 = (androidx.compose.ui.graphics.drawscope.d) obj;
                dVar5.getClass();
                androidx.compose.ui.graphics.drawscope.d.q0(dVar5, this.b, this.f38536c, this.f38537d, 0L, 0L, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.drawscope.h(dVar5.v0(f4), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1, 0, null, 26), 880);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ k(float f2, float f3, float f4, int i2, long j2) {
        this.f38535a = i2;
        this.b = j2;
        this.f38536c = f2;
        this.f38537d = f3;
        this.f38538e = f4;
    }

    public /* synthetic */ k(float f2, long j2, float f3, float f4) {
        this.f38535a = 3;
        this.f38536c = f2;
        this.b = j2;
        this.f38537d = f3;
        this.f38538e = f4;
    }
}
