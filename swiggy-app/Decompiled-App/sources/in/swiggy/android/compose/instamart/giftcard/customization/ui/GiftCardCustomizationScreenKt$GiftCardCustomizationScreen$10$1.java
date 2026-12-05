package in.swiggy.android.compose.instamart.giftcard.customization.ui;

import in.swiggy.android.compose.screen.host.ThemeMessage;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class GiftCardCustomizationScreenKt$GiftCardCustomizationScreen$10$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.j jVar = (in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.j) this.receiver;
        Object value = jVar.f33373m.getValue();
        in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.b bVar = value instanceof in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.b ? (in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.b) value : null;
        if (bVar != null) {
            String str = bVar.b;
            in.swiggy.android.compose.instamart.giftcard.customization.a aVar = jVar.f33372l;
            aVar.getClass();
            in.swiggy.android.analytics.interfaces.a aVar2 = aVar.f33179a;
            aVar2.d(aVar2.s("store-egift-customization-instamart", "click-shuffle", str, 9999, aVar.a(), aVar.c(bVar, str)));
            List listI = in.swiggy.android.widget.instamart.item.kit.marker.c.I(bVar.f33346a, str);
            if (!listI.isEmpty()) {
                Iterator it = listI.iterator();
                int i2 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i2 = -1;
                        break;
                    }
                    if (Intrinsics.e(((ThemeMessage) it.next()).f34609a, bVar.o)) {
                        break;
                    }
                    i2++;
                }
                ThemeMessage themeMessage = (ThemeMessage) listI.get((i2 + 1) % listI.size());
                themeMessage.getClass();
                jVar.t = true;
                jVar.X3(new in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.g(themeMessage, 2));
            }
        }
        return Unit.f87273a;
    }
}
