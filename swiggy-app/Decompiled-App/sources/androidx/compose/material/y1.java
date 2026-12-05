package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class y1 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6082a;
    public final /* synthetic */ long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.y2 f6083c;

    public /* synthetic */ y1(androidx.compose.runtime.y2 y2Var, long j2) {
        this.f6082a = 2;
        this.f6083c = y2Var;
        this.b = j2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f6082a;
        long j2 = this.b;
        androidx.compose.runtime.y2 y2Var = this.f6083c;
        switch (i2) {
            case 0:
                androidx.compose.ui.graphics.drawscope.d.j((androidx.compose.ui.graphics.drawscope.d) obj, this.b, 0L, 0L, kotlin.ranges.r.c(((Number) y2Var.getValue()).floatValue(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f), null, null, 118);
                return Unit.f87273a;
            case 1:
                androidx.compose.ui.draw.d dVar = (androidx.compose.ui.draw.d) obj;
                dVar.getClass();
                return dVar.a(new in.swiggy.address.formV2.ui.r(com.moengage.pushbase.a.z(kotlin.collections.a0.j(new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.c(((Number) y2Var.getValue()).floatValue(), j2, 14)), new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, j2, 14))), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 0));
            default:
                androidx.compose.ui.node.h0 h0Var = (androidx.compose.ui.node.h0) obj;
                h0Var.getClass();
                float fC = kotlin.ranges.r.c(1.0f - ((Number) y2Var.getValue()).floatValue(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                androidx.compose.ui.graphics.drawscope.d.A(h0Var, com.moengage.pushbase.a.W(kotlin.collections.a0.j(new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.c(0.9f * fC, j2, 14)), new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.c(0.8f * fC, j2, 14)), new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.c(fC * 0.6f, j2, 14))), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 0L, 0L, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 126);
                return Unit.f87273a;
        }
    }

    public /* synthetic */ y1(long j2, androidx.compose.runtime.y2 y2Var, int i2) {
        this.f6082a = i2;
        this.b = j2;
        this.f6083c = y2Var;
    }
}
