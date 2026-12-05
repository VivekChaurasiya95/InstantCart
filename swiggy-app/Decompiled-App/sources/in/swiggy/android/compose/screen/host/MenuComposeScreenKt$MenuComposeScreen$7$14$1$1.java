package in.swiggy.android.compose.screen.host;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class MenuComposeScreenKt$MenuComposeScreen$7$14$1$1 extends FunctionReferenceImpl implements Function2<Integer, Long, Unit> {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        long jLongValue;
        int iIntValue = ((Number) obj).intValue();
        Long l2 = (Long) obj2;
        pb pbVar = (pb) this.receiver;
        kotlinx.coroutines.flow.q0 q0Var = pbVar.r2;
        m8 m8Var = (m8) q0Var.getValue();
        c8 c8Var = (c8) CollectionsKt.W(iIntValue, m8Var.f35242a);
        if (c8Var != null) {
            int i2 = nb.f35309c[c8Var.b.ordinal()];
            if (i2 == 1) {
                jLongValue = c8Var.f34742g;
            } else {
                if (i2 != 2) {
                    androidx.work.impl.model.p.j();
                    return null;
                }
                if (l2 != null) {
                    jLongValue = l2.longValue();
                    if (jLongValue < 1) {
                        jLongValue = 1;
                    }
                    long j2 = c8Var.f34741f;
                    if (j2 > 0) {
                        jLongValue = Math.min(jLongValue, j2);
                    }
                }
            }
            q0Var.l(null, m8.a(m8Var, s0.G(m8Var.f35242a, iIntValue, c8.a(c8Var, jLongValue, 0L, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 447)), 0, false, false, 0, 0, 62));
            pbVar.A4();
        }
        return Unit.f87273a;
    }
}
