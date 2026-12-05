package in.swiggy.android.compose.instamart.giftcard.customization.ui;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.flow.q0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class GiftCardCustomizationScreenKt$GiftCardCustomizationScreen$7$1 extends FunctionReferenceImpl implements Function1<String, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z;
        Object obj2;
        String str = (String) obj;
        str.getClass();
        in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.j jVar = (in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.j) this.receiver;
        jVar.getClass();
        boolean z2 = true;
        jVar.t = true;
        q0 q0Var = jVar.f33373m;
        while (true) {
            Object value = q0Var.getValue();
            Object objA = (in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.e) value;
            if (objA instanceof in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.b) {
                in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.b bVar = (in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.b) objA;
                String strU3 = in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.j.U3(str);
                z = z2;
                objA = in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.b.a(bVar, null, null, null, null, false, null, null, false, str, strU3, strU3 != null ? z2 : false, null, null, false, false, null, 123903);
                obj2 = value;
            } else {
                z = z2;
                obj2 = value;
            }
            if (q0Var.j(obj2, objA)) {
                return Unit.f87273a;
            }
            z2 = z;
        }
    }
}
