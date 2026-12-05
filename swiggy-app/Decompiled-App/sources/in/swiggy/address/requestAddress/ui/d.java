package in.swiggy.address.requestAddress.ui;

import androidx.compose.runtime.y2;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.i0;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.ranges.r;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class d implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28419a;
    public final /* synthetic */ y2 b;

    public /* synthetic */ d(y2 y2Var, int i2) {
        this.f28419a = i2;
        this.b = y2Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f28419a;
        float fFloatValue = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        y2 y2Var = this.b;
        switch (i2) {
            case 0:
                float fFloatValue2 = ((Number) y2Var.getValue()).floatValue();
                if (fFloatValue2 >= 1.0f) {
                    return com.moengage.pushbase.a.X(new Pair[]{new Pair(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), new a0(i0.c(4293980405L))), new Pair(Float.valueOf(1.0f), new a0(i0.c(4293980405L)))});
                }
                float f2 = fFloatValue2 * 0.5f;
                float f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO - f2;
                if (f3 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    f3 = 0.0f;
                }
                Pair pair = new Pair(Float.valueOf(f3), new a0(i0.c(4294967295L)));
                float f4 = 0.35f - f2;
                if (f4 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    f4 = 0.0f;
                }
                Pair pair2 = new Pair(Float.valueOf(f4), new a0(i0.c(4294967295L)));
                float f5 = 0.45f - f2;
                if (f5 >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    fFloatValue = f5;
                }
                return com.moengage.pushbase.a.X(new Pair[]{pair, pair2, new Pair(Float.valueOf(fFloatValue), new a0(i0.c(4293980405L))), new Pair(Float.valueOf(1.0f - f2), new a0(i0.c(4293980405L)))});
            case 1:
                if (((Number) y2Var.getValue()).floatValue() == 1.0f) {
                    fFloatValue = 4.0f;
                }
                return Float.valueOf(fFloatValue);
            case 2:
                return Float.valueOf(r.c((((Number) y2Var.getValue()).floatValue() - 0.16f) / 0.84000003f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f));
            case 3:
                return Float.valueOf(r.c((((Number) y2Var.getValue()).floatValue() - 0.36f) / 0.64f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f));
            case 4:
                if (y2Var != null) {
                    fFloatValue = ((Number) y2Var.getValue()).floatValue();
                }
                return Float.valueOf(fFloatValue);
            case 5:
                if (y2Var != null) {
                    fFloatValue = ((Number) y2Var.getValue()).floatValue();
                }
                return Float.valueOf(fFloatValue);
            case 6:
                return (List) y2Var.getValue();
            case 7:
                return Float.valueOf(((Number) y2Var.getValue()).floatValue());
            case 8:
                return Float.valueOf(((Number) y2Var.getValue()).floatValue());
            case 9:
                return Float.valueOf(((Number) y2Var.getValue()).floatValue());
            case 10:
                return Float.valueOf(((Number) y2Var.getValue()).floatValue());
            case 11:
                return Float.valueOf(((Number) y2Var.getValue()).floatValue());
            case 12:
                return Float.valueOf(((Number) y2Var.getValue()).floatValue());
            case 13:
                return Float.valueOf(((Number) y2Var.getValue()).floatValue());
            case 14:
                if (y2Var != null) {
                    fFloatValue = ((Number) y2Var.getValue()).floatValue();
                }
                return Float.valueOf(fFloatValue);
            default:
                return Float.valueOf(((Number) y2Var.getValue()).floatValue());
        }
    }
}
