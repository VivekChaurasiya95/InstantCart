package in.swiggy.android.compose.instamart.giftcard.orders.ui;

import in.swiggy.android.compose.instamart.giftcard.orders.viewmodel.PaginationState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.flow.q0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class GiftCardOrdersScreenKt$GiftCardOrdersScreen$2$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String str;
        Object value;
        Object objA;
        in.swiggy.android.compose.instamart.giftcard.orders.viewmodel.h hVar = (in.swiggy.android.compose.instamart.giftcard.orders.viewmodel.h) this.receiver;
        q0 q0Var = hVar.f33479l;
        Object value2 = q0Var.getValue();
        in.swiggy.android.compose.instamart.giftcard.orders.viewmodel.a aVar = value2 instanceof in.swiggy.android.compose.instamart.giftcard.orders.viewmodel.a ? (in.swiggy.android.compose.instamart.giftcard.orders.viewmodel.a) value2 : null;
        if (aVar != null && aVar.f33465c == PaginationState.Idle && (str = hVar.p) != null) {
            do {
                value = q0Var.getValue();
                objA = (in.swiggy.android.compose.instamart.giftcard.orders.viewmodel.e) value;
                in.swiggy.android.compose.instamart.giftcard.orders.viewmodel.a aVar2 = objA instanceof in.swiggy.android.compose.instamart.giftcard.orders.viewmodel.a ? (in.swiggy.android.compose.instamart.giftcard.orders.viewmodel.a) objA : null;
                if (aVar2 != null) {
                    objA = in.swiggy.android.compose.instamart.giftcard.orders.viewmodel.a.a(aVar2, PaginationState.LoadingMore);
                }
            } while (!q0Var.j(value, objA));
            hVar.S3(str);
        }
        return Unit.f87273a;
    }
}
