package in.swiggy.android.mxn.grid.viewmodels;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class GridMediaSectionViewModel$initData$1$gridWidgetVideoViewModel$1 extends FunctionReferenceImpl implements kotlin.jvm.functions.c {
    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj).intValue();
        Boolean bool = (Boolean) obj2;
        Boolean bool2 = (Boolean) obj3;
        q qVar = (q) this.receiver;
        if (bool2 != null) {
            qVar.R = bool2.booleanValue();
            qVar.b();
        }
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            qVar.Q = iIntValue;
            qVar.T = zBooleanValue;
            boolean[] zArr = qVar.P;
            if (zArr == null) {
                Intrinsics.l("horizontalVisibilityBoolArray");
                throw null;
            }
            zArr[iIntValue] = zBooleanValue;
        }
        qVar.c(true);
        return Unit.f87273a;
    }
}
