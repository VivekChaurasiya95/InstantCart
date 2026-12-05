package coil.compose;

import androidx.compose.runtime.i0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: coil.compose.ComposableSingletons$SubcomposeAsyncImageKt$lambda-1$1, reason: invalid class name */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcoil/compose/r;", "", "invoke", "(Lcoil/compose/r;Landroidx/compose/runtime/m;I)V", "<anonymous>"}, k = 3, mv = {1, 6, 0})
final class ComposableSingletons$SubcomposeAsyncImageKt$lambda1$1 extends Lambda implements kotlin.jvm.functions.c {
    public static final ComposableSingletons$SubcomposeAsyncImageKt$lambda1$1 b = new ComposableSingletons$SubcomposeAsyncImageKt$lambda1$1(3);

    /* JADX WARN: Code duplicated, block: B:15:0x0031  */
    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        r rVar = (r) obj;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj2;
        int iIntValue = ((Number) obj3).intValue();
        if ((iIntValue & 14) == 0) {
            iIntValue |= ((i0) mVar).g(rVar) ? 4 : 2;
        }
        if (((iIntValue & 91) ^ 18) == 0) {
            i0 i0Var = (i0) mVar;
            if (i0Var.I()) {
                i0Var.c0();
            } else {
                b.f(rVar, null, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, mVar, iIntValue & 14);
            }
        } else {
            b.f(rVar, null, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, mVar, iIntValue & 14);
        }
        return Unit.f87273a;
    }
}
