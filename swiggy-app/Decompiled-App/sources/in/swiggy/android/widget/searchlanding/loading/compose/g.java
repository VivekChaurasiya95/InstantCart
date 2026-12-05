package in.swiggy.android.widget.searchlanding.loading.compose;

import androidx.compose.ui.node.h0;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.r;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class g implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f78146a;
    public final /* synthetic */ float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function0 f78147c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f78148d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f78149e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f78150f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f78151g;

    public /* synthetic */ g(float f2, Function0 function0, Object obj, List list, long j2, long j3, int i2) {
        this.f78146a = i2;
        this.b = f2;
        this.f78147c = function0;
        this.f78151g = obj;
        this.f78148d = list;
        this.f78149e = j2;
        this.f78150f = j3;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f78146a;
        long j2 = this.f78150f;
        long j3 = this.f78149e;
        List list = this.f78148d;
        Object obj2 = this.f78151g;
        Function0 function0 = this.f78147c;
        float f2 = this.b;
        switch (i2) {
            case 0:
                n nVar = (n) obj2;
                h0 h0Var = (h0) obj;
                h0Var.getClass();
                h0Var.a();
                float fC = (r.c(((Number) function0.invoke()).floatValue(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f) * f2 * 2.0f) + (-f2);
                Pair pair = new Pair(nVar.b.get(0), list.get(0));
                List list2 = nVar.b;
                androidx.compose.ui.graphics.drawscope.d.A(h0Var, com.moengage.pushbase.a.G(new Pair[]{pair, new Pair(list2.get(1), list.get(1)), new Pair(list2.get(2), list.get(2)), new Pair(list2.get(3), list.get(3))}, androidx.compose.ui.geometry.b.g(j3, (((long) Float.floatToRawIntBits(fC)) << 32) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L)), androidx.compose.ui.geometry.b.g(j2, (((long) Float.floatToRawIntBits(fC)) << 32) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L)), 8), 0L, 0L, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 62);
                break;
            default:
                in.swiggy.android.widget.searchsuggestion.loading.compose.r rVar = (in.swiggy.android.widget.searchsuggestion.loading.compose.r) obj2;
                h0 h0Var2 = (h0) obj;
                h0Var2.getClass();
                h0Var2.a();
                float fC2 = (r.c(((Number) function0.invoke()).floatValue(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f) * f2 * 2.0f) + (-f2);
                Pair pair2 = new Pair(rVar.f78263a.get(0), list.get(0));
                List list3 = rVar.f78263a;
                androidx.compose.ui.graphics.drawscope.d.A(h0Var2, com.moengage.pushbase.a.G(new Pair[]{pair2, new Pair(list3.get(1), list.get(1)), new Pair(list3.get(2), list.get(2)), new Pair(list3.get(3), list.get(3))}, androidx.compose.ui.geometry.b.g(j3, (((long) Float.floatToRawIntBits(fC2)) << 32) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L)), androidx.compose.ui.geometry.b.g(j2, (((long) Float.floatToRawIntBits(fC2)) << 32) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L)), 8), 0L, 0L, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 62);
                break;
        }
        return Unit.f87273a;
    }
}
