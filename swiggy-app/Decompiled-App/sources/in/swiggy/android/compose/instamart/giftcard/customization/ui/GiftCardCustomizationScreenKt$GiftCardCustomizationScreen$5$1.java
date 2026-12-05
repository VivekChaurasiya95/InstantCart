package in.swiggy.android.compose.instamart.giftcard.customization.ui;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.flow.q0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class GiftCardCustomizationScreenKt$GiftCardCustomizationScreen$5$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object value;
        Object objA;
        in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.j jVar = (in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.j) this.receiver;
        jVar.getClass();
        q0 q0Var = jVar.f33373m;
        do {
            value = q0Var.getValue();
            objA = (in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.e) value;
            if (objA instanceof in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.b) {
                in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.b bVar = (in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.b) objA;
                String strT3 = in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.j.T3(bVar.f33349e);
                objA = in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.b.a(bVar, null, null, null, strT3, strT3 != null, null, null, false, null, null, false, null, null, false, false, null, 262047);
            }
        } while (!q0Var.j(value, objA));
        return Unit.f87273a;
    }
}
