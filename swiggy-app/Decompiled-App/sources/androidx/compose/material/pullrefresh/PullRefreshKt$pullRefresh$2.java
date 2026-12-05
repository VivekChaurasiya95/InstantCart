package androidx.compose.material.pullrefresh;

import androidx.compose.runtime.q2;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlinx.coroutines.n;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class PullRefreshKt$pullRefresh$2 extends AdaptedFunctionReference implements Function2<Float, kotlin.coroutines.d<? super Float>, Object> {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        float fFloatValue = ((Number) obj).floatValue();
        g gVar = (g) this.f87417a;
        boolean zB = gVar.b();
        q2 q2Var = gVar.f5849f;
        float f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (!zB) {
            if (gVar.a() > gVar.f5850g.i()) {
                ((Function0) gVar.b.getValue()).invoke();
            }
            n.w(gVar.f5845a, null, null, new PullRefreshState$animateIndicatorTo$1(gVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null), 3);
            if (q2Var.i() == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || fFloatValue < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                fFloatValue = 0.0f;
            }
            q2Var.j(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            f2 = fFloatValue;
        }
        return new Float(f2);
    }
}
