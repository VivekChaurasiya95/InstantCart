package in.swiggy.android.feature.collection.titleBar.controller;

import in.swiggy.android.feature.collection.titleBar.models.CollectionTitleBarUiState$Ready$Variant;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.flow.q0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class CollectionTitleBarController$scrollHandler$1 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Object value;
        Object objB;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        q0 q0Var = ((b) this.receiver).f48219g;
        do {
            value = q0Var.getValue();
            objB = (in.swiggy.android.feature.collection.titleBar.models.e) value;
            if (objB instanceof in.swiggy.android.feature.collection.titleBar.models.d) {
                objB = in.swiggy.android.feature.collection.titleBar.models.d.b((in.swiggy.android.feature.collection.titleBar.models.d) objB, null, zBooleanValue ? CollectionTitleBarUiState$Ready$Variant.SCROLLED : CollectionTitleBarUiState$Ready$Variant.MASTHEAD, false, 5);
            }
        } while (!q0Var.j(value, objB));
        return Unit.f87273a;
    }
}
