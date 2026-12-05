package in.swiggy.android.widget.menu.reorder.compose.factory;

import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class MenuReorderComposeWidgetFactory$toItemSlotList$4 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String str;
        d dVar = (d) this.receiver;
        in.swiggy.android.analytics.interfaces.a aVar = dVar.f75761a;
        Restaurant restaurantA = dVar.f75769j.a();
        if (restaurantA == null || (str = restaurantA.mId) == null) {
            str = "-";
        }
        aVar.a(aVar.g("menu", "impression-reorder-footer", str, "-"));
        return Unit.f87273a;
    }
}
