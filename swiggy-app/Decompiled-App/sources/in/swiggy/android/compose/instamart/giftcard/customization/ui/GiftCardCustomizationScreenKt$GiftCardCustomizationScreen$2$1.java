package in.swiggy.android.compose.instamart.giftcard.customization.ui;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class GiftCardCustomizationScreenKt$GiftCardCustomizationScreen$2$1 extends FunctionReferenceImpl implements Function1<String, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str = (String) obj;
        str.getClass();
        in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.j jVar = (in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.j) this.receiver;
        jVar.getClass();
        jVar.t = true;
        jVar.X3(new in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.g(str, 1));
        Object value = jVar.f33373m.getValue();
        in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.b bVar = value instanceof in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.b ? (in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.b) value : null;
        if (bVar != null) {
            String str2 = bVar.b;
            in.swiggy.android.compose.instamart.giftcard.customization.a aVar = jVar.f33372l;
            aVar.getClass();
            in.swiggy.android.analytics.interfaces.a aVar2 = aVar.f33179a;
            aVar2.d(aVar2.s("store-egift-customization-instamart", "click-theme", str2, 9999, aVar.a(), aVar.c(bVar, str2)));
        }
        return Unit.f87273a;
    }
}
