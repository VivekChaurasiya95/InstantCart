package androidx.compose.material.pullrefresh;

import androidx.compose.runtime.q2;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class PullRefreshKt$pullRefresh$1 extends FunctionReferenceImpl implements Function1<Float, Float> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        float fI;
        float fFloatValue = ((Number) obj).floatValue();
        g gVar = (g) this.receiver;
        q2 q2Var = gVar.f5849f;
        q2 q2Var2 = gVar.f5850g;
        boolean zB = gVar.b();
        float f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (!zB) {
            float fI2 = q2Var.i() + fFloatValue;
            if (fI2 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                fI2 = 0.0f;
            }
            float fI3 = fI2 - q2Var.i();
            gVar.f5849f.j(fI2);
            if (gVar.a() <= q2Var2.i()) {
                fI = gVar.a();
            } else {
                float fAbs = Math.abs(gVar.a() / q2Var2.i()) - 1.0f;
                if (fAbs >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    f2 = fAbs;
                }
                if (f2 > 2.0f) {
                    f2 = 2.0f;
                }
                fI = (q2Var2.i() * (f2 - (((float) Math.pow(f2, 2.0d)) / 4.0f))) + q2Var2.i();
            }
            gVar.f5848e.j(fI);
            f2 = fI3;
        }
        return Float.valueOf(f2);
    }
}
