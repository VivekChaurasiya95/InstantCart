package in.swiggy.android.compose.instamart.giftcard.customization.ui;

import in.swiggy.android.compose.screen.host.ThemeMessage;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class GiftCardCustomizationScreenKt$GiftCardCustomizationScreen$8$1 extends FunctionReferenceImpl implements Function1<ThemeMessage, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ThemeMessage themeMessage = (ThemeMessage) obj;
        themeMessage.getClass();
        in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.j jVar = (in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.j) this.receiver;
        jVar.getClass();
        jVar.t = true;
        jVar.X3(new in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.g(themeMessage, 2));
        return Unit.f87273a;
    }
}
