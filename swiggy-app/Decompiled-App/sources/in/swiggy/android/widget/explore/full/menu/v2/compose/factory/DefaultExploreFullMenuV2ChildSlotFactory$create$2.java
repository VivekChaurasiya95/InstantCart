package in.swiggy.android.widget.explore.full.menu.v2.compose.factory;

import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class DefaultExploreFullMenuV2ChildSlotFactory$create$2 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        b bVar = (b) this.receiver;
        in.swiggy.android.widget.explore.full.menu.v2.compose.kit.b bVar2 = bVar.f71387a;
        Map mapC = (Map) bVar2.f71400g.invoke();
        bVar.f71389d = mapC;
        if (bVar2.f71399f != null && !bVar.f71390e && !StringsKt.T("impression-favorite-restaurant-item-see-all")) {
            in.swiggy.android.analytics.interfaces.a aVar = bVar.b;
            if (mapC == null) {
                mapC = p0.c();
            }
            bVar.b.a(aVar.s("explore", "impression-favorite-restaurant-item-see-all", "", 10000, "explore", mapC));
            bVar.f71390e = true;
        }
        return Unit.f87273a;
    }
}
